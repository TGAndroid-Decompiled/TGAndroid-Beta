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
public class fc7 {
    public static SpannableStringBuilder A3;
    public static Pattern t3;
    public static Pattern u3;
    public static Pattern v3;
    public static final String[] w3 = {" vs. ", " vs ", " versus ", " ft. ", " ft ", " featuring ", " feat. ", " feat ", " presents ", " pres. ", " pres ", " and ", " & ", " . "};
    public static Pattern x3;
    public static CharSequence[] y3;
    public static SpannableStringBuilder z3;
    public CharSequence A;
    public xv6 A0;
    public boolean A1;
    public TL_iv.RichMessage A2;
    public SpannableString B;
    public boolean B0;
    public ArrayList B1;
    public boolean B2;
    public fc7 C;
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
    public final tsb H1;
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
    public final TLRPC.TL_channelAdminLogEvent L1;
    public boolean L2;
    public boolean M;
    public boolean M0;
    public boolean M1;
    public boolean M2;
    public boolean N;
    public boolean N0;
    public bc7 N1;
    public boolean N2;
    public boolean O;
    public boolean O0;
    public boolean O1;
    public boolean O2;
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
    public ac2 U;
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
    public Boolean W2;
    public final int X;
    public String X0;
    public float X1;
    public boolean X2;
    public final String Y;
    public String Y0;
    public boolean Y1;
    public byte Y2;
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
    public byte e3;
    public final boolean f;
    public long f0;
    public long f1;
    public gu5 f2;
    public SpannableString f3;
    public final boolean g;
    public float g0;
    public TLRPC.TL_peerColorCollectible g1;
    public gu5 g2;
    public SpannableString g3;
    public Boolean h;
    public float h0;
    public boolean h1;
    public boolean h2;
    public Integer h3;
    public final boolean i;
    public int i0;
    public boolean i1;
    public TLRPC.Peer i2;
    public TLRPC.TL_webPage i3;
    public lhb j;
    public int j0;
    public TLRPC.TL_forumTopic j1;
    public final Drawable[] j2;
    public boolean j3;
    public TLRPC.Message k;
    public double k0;
    public boolean k1;
    public final boolean k2;
    public Boolean k3;
    public final TL_stories.StoryItem l;
    public boolean l0;
    public boolean l1;
    public final boolean l2;
    public ArrayList l3;
    public xhb m;
    public boolean m0;
    public int m1;
    public boolean m2;
    public TLRPC.Document m3;
    public TLRPC.Document n;
    public TLObject n0;
    public boolean n1;
    public Drawable n2;
    public btc n3;
    public Long o;
    public TLRPC.Photo o0;
    public boolean o1;
    public boolean o2;
    public btc o3;
    public boolean p;
    public ArrayList p0;
    public boolean p1;
    public boolean p2;
    public btc p3;
    public boolean q;
    public ArrayList q0;
    public boolean q1;
    public final int q2;
    public boolean q3;
    public boolean r;
    public fsc r0;
    public boolean r1;
    public qd r2;
    public Integer r3;
    public TLRPC.VideoSize s;
    public ArrayList s0;
    public boolean s1;
    public byte[] s2;
    public Float s3;
    public boolean t;
    public boolean t0;
    public boolean t1;
    public boolean t2;
    public String u;
    public boolean u0;
    public boolean u1;
    public Boolean u2;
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
    public aw9 z2;

    public fc7(int r38, org.telegram.tgnet.TLRPC.TL_channelAdminLogEvent r39, java.util.ArrayList r40, java.util.HashMap r41, org.telegram.tgnet.TLRPC.Chat r42, int[] r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc7.<init>(int, org.telegram.tgnet.TLRPC$TL_channelAdminLogEvent, java.util.ArrayList, java.util.HashMap, org.telegram.tgnet.TLRPC$Chat, int[], boolean):void");
    }

    public static boolean A(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
        if (pollResults != null && !pollResults.results.isEmpty()) {
            TLRPC.Poll poll = tL_messageMediaPoll.poll;
            if (poll.public_voters) {
                if (!poll.closed && !poll.creator) {
                    if (g5(tL_messageMediaPoll) && !tL_messageMediaPoll.poll.hide_results_until_close) {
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

    public static String B1(TLRPC.Document document) {
        if (document == null) {
            return wi6.M0(2131753885, null);
        }
        for (int i = 0; i < document.attributes.size(); i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                String str = documentAttribute.title;
                if (str != null && !str.isEmpty()) {
                    return str;
                }
                String D = uf4.D(document);
                if (TextUtils.isEmpty(D)) {
                    return wi6.M0(2131753885, null);
                }
                return D;
            }
        }
        String D2 = uf4.D(document);
        if (!TextUtils.isEmpty(D2)) {
            return D2;
        }
        return wi6.M0(2131753885, null);
    }

    public static boolean B3(vbd vbdVar) {
        if (vbdVar != null) {
            if (!vbdVar.e.equals("image/gif")) {
                if ("video/mp4".equals(vbdVar.e)) {
                    int i = 0;
                    int i2 = 0;
                    for (int i3 = 0; i3 < vbdVar.c.size(); i3++) {
                        TLRPC.DocumentAttribute documentAttribute = (TLRPC.DocumentAttribute) vbdVar.c.get(i3);
                        if (!(documentAttribute instanceof TLRPC.TL_documentAttributeAnimated) && (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                            i = documentAttribute.w;
                            i2 = documentAttribute.h;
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

    public static int C0(TLRPC.TL_messageMediaToDo tL_messageMediaToDo) {
        TLRPC.TodoList todoList = tL_messageMediaToDo.todo;
        if (todoList == null || todoList.list == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < tL_messageMediaToDo.completions.size(); i2++) {
            TLRPC.TodoCompletion todoCompletion = tL_messageMediaToDo.completions.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 >= tL_messageMediaToDo.todo.list.size()) {
                    break;
                } else if (tL_messageMediaToDo.todo.list.get(i3).id == todoCompletion.id) {
                    i++;
                    break;
                } else {
                    i3++;
                }
            }
        }
        return i;
    }

    public static boolean C3(TLRPC.Document document, boolean z) {
        String str;
        if (document != null && (str = document.mime_type) != null) {
            if ((str.equals("image/gif") && !z) || W3(document)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void C5(TLRPC.Message message) {
        TLRPC.Peer peer = message.from_id;
        if (peer == null) {
            message.flags &= -257;
        }
        if (peer == null) {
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

    public static boolean D3(TLRPC.Message message) {
        boolean z;
        if (r1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return C3(r1(message).webpage.document, false);
        }
        if (r1(message) != null) {
            TLRPC.Document document = r1(message).document;
            if (message.grouped_id != 0) {
                z = true;
            } else {
                z = false;
            }
            if (C3(document, z)) {
                return true;
            }
        }
        return false;
    }

    public static boolean D4(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                if (document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker) {
                    if (!"image/webp".equals(document.mime_type) && !"video/webm".equals(document.mime_type)) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean E(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
        if (pollResults != null && !pollResults.results.isEmpty() && !tL_messageMediaPoll.poll.revoting_disabled) {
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
        TLRPC.Peer peer;
        long j = message.dialog_id;
        if (j == 0 && (peer = message.peer_id) != null) {
            long j2 = peer.chat_id;
            if (j2 != 0) {
                long j3 = -j2;
                message.dialog_id = j3;
                return j3;
            }
            long j4 = peer.channel_id;
            if (j4 != 0) {
                long j5 = -j4;
                message.dialog_id = j5;
                return j5;
            }
            TLRPC.Peer peer2 = message.from_id;
            if (peer2 != null && !message.out && message.guestchat_via_from == null) {
                long j6 = peer2.user_id;
                message.dialog_id = j6;
                return j6;
            }
            long j7 = peer.user_id;
            message.dialog_id = j7;
            return j7;
        }
        return j;
    }

    public static boolean E2(TLRPC.Message message) {
        if (message != null && message.transcribed && !TextUtils.isEmpty(message.message)) {
            if (b5(message) || s4(message)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean E4(TLRPC.Document document) {
        TLRPC.InputStickerSet inputStickerSet;
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) && (inputStickerSet = documentAttribute.stickerset) != null && !(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharSequence E5(int i, long j) {
        CharSequence q2;
        if (j >= 0) {
            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(j));
            if (Z1 != null) {
                return bm.E2(moc.r(Z1));
            }
            return "";
        }
        TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-j));
        if (M0 != null) {
            if (bf2.V(M0)) {
                q2 = G();
            } else {
                q2 = q2();
            }
            return new SpannableStringBuilder(q2).append((CharSequence) " ").append((CharSequence) bm.E2(M0.title));
        }
        return "";
    }

    public static long F1(TLRPC.Peer peer) {
        long j;
        if (peer == null) {
            return 0L;
        }
        if (peer instanceof TLRPC.TL_peerChat) {
            j = peer.chat_id;
        } else if (peer instanceof TLRPC.TL_peerChannel) {
            j = peer.channel_id;
        } else {
            return peer.user_id;
        }
        return -j;
    }

    public static boolean F4(TLRPC.Message message) {
        if (r1(message) != null && D4(r1(message).document)) {
            return true;
        }
        return false;
    }

    public static CharSequence F5(int i, TLRPC.Peer peer, boolean z) {
        TLRPC.Chat M0;
        CharSequence q2;
        CharSequence q22;
        if (peer instanceof TLRPC.TL_peerUser) {
            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(peer.user_id));
            if (Z1 != null) {
                if (z) {
                    return new SpannableStringBuilder(t6()).append((CharSequence) " ").append((CharSequence) moc.r(Z1));
                }
                return moc.r(Z1);
            }
            return "";
        } else if (peer instanceof TLRPC.TL_peerChat) {
            TLRPC.Chat M02 = pk7.u1(i).M0(Long.valueOf(peer.chat_id));
            if (M02 != null) {
                if (z) {
                    if (bf2.V(M02)) {
                        q22 = G();
                    } else {
                        q22 = q2();
                    }
                    return new SpannableStringBuilder(q22).append((CharSequence) " ").append((CharSequence) M02.title);
                }
                return M02.title;
            }
            return "";
        } else if ((peer instanceof TLRPC.TL_peerChannel) && (M0 = pk7.u1(i).M0(Long.valueOf(peer.channel_id))) != null) {
            if (z) {
                if (bf2.V(M0)) {
                    q2 = G();
                } else {
                    q2 = q2();
                }
                return new SpannableStringBuilder(q2).append((CharSequence) " ").append((CharSequence) M0.title);
            }
            return M0.title;
        } else {
            return "";
        }
    }

    public static CharSequence G() {
        if (A3 == null) {
            A3 = new SpannableStringBuilder("c");
            gp2 gp2Var = new gp2(2131232173, 0);
            gp2Var.I = 0.7f;
            gp2Var.J = 0.7f;
            A3.setSpan(gp2Var, 0, 1, 33);
        }
        return A3;
    }

    public static TLRPC.Photo G1(TLRPC.Message message) {
        TL_iv.RichMessage richMessage;
        if (message != null && (richMessage = message.rich_message) != null) {
            return X(TL_iv.pageBlockGroup.unwrap(richMessage.blocks), richMessage);
        }
        if (r1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return r1(message).webpage.photo;
        }
        if (r1(message) != null) {
            return r1(message).photo;
        }
        return null;
    }

    public static boolean G5(TLRPC.InputPeer inputPeer, TLRPC.InputPeer inputPeer2) {
        if (inputPeer == null) {
            if (inputPeer2 == null) {
                return true;
            }
        } else if (inputPeer2 != null) {
            if ((inputPeer instanceof TLRPC.TL_inputPeerChat) && (inputPeer2 instanceof TLRPC.TL_inputPeerChat)) {
                if (inputPeer.chat_id != inputPeer2.chat_id) {
                    return false;
                }
                return true;
            } else if ((inputPeer instanceof TLRPC.TL_inputPeerChannel) && (inputPeer2 instanceof TLRPC.TL_inputPeerChannel)) {
                if (inputPeer.channel_id != inputPeer2.channel_id) {
                    return false;
                }
                return true;
            } else if ((inputPeer instanceof TLRPC.TL_inputPeerUser) && (inputPeer2 instanceof TLRPC.TL_inputPeerUser)) {
                if (inputPeer.user_id != inputPeer2.user_id) {
                    return false;
                }
                return true;
            } else if (!(inputPeer instanceof TLRPC.TL_inputPeerSelf) || !(inputPeer2 instanceof TLRPC.TL_inputPeerSelf)) {
                return false;
            } else {
                return true;
            }
        }
        return false;
    }

    public static boolean H5(TLRPC.Peer peer, TLRPC.Peer peer2) {
        if (peer == null) {
            if (peer2 == null) {
                return true;
            }
        } else if (peer2 != null) {
            if ((peer instanceof TLRPC.TL_peerChat) && (peer2 instanceof TLRPC.TL_peerChat)) {
                if (peer.chat_id == peer2.chat_id) {
                    return true;
                }
                return false;
            } else if ((peer instanceof TLRPC.TL_peerChannel) && (peer2 instanceof TLRPC.TL_peerChannel)) {
                if (peer.channel_id == peer2.channel_id) {
                    return true;
                }
                return false;
            } else if ((peer instanceof TLRPC.TL_peerUser) && (peer2 instanceof TLRPC.TL_peerUser) && peer.user_id == peer2.user_id) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public static TLRPC.PollAnswerVoters I1(TLRPC.TL_messageMediaPoll tL_messageMediaPoll, byte[] bArr) {
        TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
        if (pollResults != null && !pollResults.results.isEmpty()) {
            int size = tL_messageMediaPoll.results.results.size();
            for (int i = 0; i < size; i++) {
                TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll.results.results.get(i);
                if (Arrays.equals(pollAnswerVoters.option, bArr)) {
                    return pollAnswerVoters;
                }
            }
            return null;
        }
        return null;
    }

    public static TLRPC.Document J0(TLRPC.Message message) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        TL_iv.RichMessage richMessage;
        if (message != null && (richMessage = message.rich_message) != null) {
            return b0(TL_iv.pageBlockGroup.unwrap(richMessage.blocks), richMessage);
        }
        if (r1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return r1(message).webpage.document;
        }
        if (r1(message) instanceof TLRPC.TL_messageMediaGame) {
            return r1(message).game.document;
        }
        if (r1(message) instanceof TLRPC.TL_messageMediaStory) {
            TL_stories.StoryItem storyItem = ((TLRPC.TL_messageMediaStory) r1(message)).storyItem;
            if (storyItem != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                return document;
            }
        } else if (r1(message) instanceof TLRPC.TL_messageMediaPaidMedia) {
            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) r1(message);
            if (tL_messageMediaPaidMedia.extended_media.size() == 1 && (tL_messageMediaPaidMedia.extended_media.get(0) instanceof TLRPC.TL_messageExtendedMedia)) {
                return ((TLRPC.TL_messageExtendedMedia) tL_messageMediaPaidMedia.extended_media.get(0)).media.document;
            }
        }
        if (r1(message) != null) {
            return r1(message).document;
        }
        return null;
    }

    public static TLRPC.VideoSize J1(TLRPC.Document document) {
        if (document != null && document.thumbs != null) {
            for (int i = 0; i < document.video_thumbs.size(); i++) {
                if ("f".equals(document.video_thumbs.get(i).type)) {
                    return document.video_thumbs.get(i);
                }
            }
        }
        return null;
    }

    public static TLRPC.TL_textWithEntities J5(TLRPC.TL_textWithEntities tL_textWithEntities) {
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

    public static double K0(TLRPC.Document document) {
        if (document == null) {
            return 0.0d;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                return documentAttribute.duration;
            }
            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                return documentAttribute.duration;
            }
        }
        return 0.0d;
    }

    public static boolean K4(fc7 fc7Var) {
        if (fc7Var != null) {
            TLRPC.Message message = fc7Var.k;
            if ((message instanceof TLRPC.TL_messageService) && (((TLRPC.TL_messageService) message).action instanceof TLRPC.TL_messageActionContactSignUp)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void K5(CharSequence charSequence) {
        URLSpan[] uRLSpanArr;
        if (charSequence instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence;
            for (URLSpan uRLSpan : (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class)) {
                if (!(uRLSpan instanceof ls4)) {
                    spannable.removeSpan(uRLSpan);
                }
            }
        }
    }

    public static int L1(int i, TLRPC.Message message) {
        ac9 d;
        if (message == null) {
            return 0;
        }
        if ((message.flags & 1073741824) != 0) {
            return message.quick_reply_shortcut_id;
        }
        TLRPC.InputQuickReplyShortcut inputQuickReplyShortcut = message.quick_reply_shortcut;
        if (inputQuickReplyShortcut instanceof TLRPC.TL_inputQuickReplyShortcutId) {
            return ((TLRPC.TL_inputQuickReplyShortcutId) inputQuickReplyShortcut).shortcut_id;
        }
        String N1 = N1(message);
        if (N1 == null || (d = bc9.f(i).d(N1)) == null) {
            return 0;
        }
        return d.a;
    }

    public static boolean L4(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        m1(document);
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) {
                TLRPC.InputStickerSet inputStickerSet = documentAttribute.stickerset;
                if ((inputStickerSet instanceof TLRPC.TL_inputStickerSetID) && inputStickerSet.id == 1269403972611866647L) {
                    return true;
                }
                return ((TLRPC.TL_documentAttributeCustomEmoji) documentAttribute).text_color;
            }
        }
        return false;
    }

    public static SpannableStringBuilder M(boolean z) {
        String str;
        int i;
        if (z) {
            str = "✅";
            i = 2131231559;
        } else {
            str = "☑️";
            i = 2131231558;
        }
        return f6(i, str);
    }

    public static int M1(TLRPC.Message message) {
        if (message == null) {
            return 0;
        }
        if ((message.flags & 1073741824) != 0) {
            return message.quick_reply_shortcut_id;
        }
        TLRPC.InputQuickReplyShortcut inputQuickReplyShortcut = message.quick_reply_shortcut;
        if (!(inputQuickReplyShortcut instanceof TLRPC.TL_inputQuickReplyShortcutId)) {
            return 0;
        }
        return ((TLRPC.TL_inputQuickReplyShortcutId) inputQuickReplyShortcut).shortcut_id;
    }

    public static Spannable M5(CharSequence charSequence, ArrayList arrayList, Paint.FontMetricsInt fontMetricsInt, boolean z) {
        return N5(charSequence, arrayList, fontMetricsInt, z, 1.2f, 0);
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

    public static String N1(TLRPC.Message message) {
        if (message == null) {
            return null;
        }
        TLRPC.InputQuickReplyShortcut inputQuickReplyShortcut = message.quick_reply_shortcut;
        if (!(inputQuickReplyShortcut instanceof TLRPC.TL_inputQuickReplyShortcut)) {
            return null;
        }
        return ((TLRPC.TL_inputQuickReplyShortcut) inputQuickReplyShortcut).shortcut;
    }

    public static boolean N2(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            if (document.attributes.get(i) instanceof TLRPC.TL_documentAttributeCustomEmoji) {
                return true;
            }
        }
        return false;
    }

    public static boolean N4(fc7 fc7Var) {
        TLRPC.Message message;
        if (fc7Var == null || (message = fc7Var.k) == null) {
            return false;
        }
        TLRPC.MessageAction messageAction = message.action;
        if (!(messageAction instanceof TLRPC.TL_messageActionTopicCreate) && !(messageAction instanceof TLRPC.TL_messageActionTopicEdit)) {
            return false;
        }
        return true;
    }

    public static Spannable N5(CharSequence charSequence, ArrayList arrayList, Paint.FontMetricsInt fontMetricsInt, boolean z, float f, int i) {
        Spannable spannableString;
        int i2;
        py3 py3Var;
        bn bnVar;
        py3 py3Var2;
        py3 py3Var3 = null;
        if (charSequence == null) {
            return null;
        }
        if (charSequence instanceof Spannable) {
            spannableString = (Spannable) charSequence;
        } else {
            spannableString = new SpannableString(charSequence);
        }
        if (arrayList != null) {
            if (hqa.o() >= 2) {
                i2 = 100;
            } else {
                i2 = 50;
            }
            int i3 = i2 - i;
            py3[] py3VarArr = (py3[]) spannableString.getSpans(0, spannableString.length(), py3.class);
            int i4 = 0;
            while (i4 < arrayList.size() && i3 > 0) {
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i4);
                if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                    int i5 = 0;
                    while (i5 < py3VarArr.length) {
                        py3 py3Var4 = py3VarArr[i5];
                        if (py3Var4 != null) {
                            int spanStart = spannableString.getSpanStart(py3Var4);
                            int spanEnd = spannableString.getSpanEnd(py3Var4);
                            int i6 = tL_messageEntityCustomEmoji.offset;
                            py3Var2 = py3Var3;
                            if (bm.D1(i6, tL_messageEntityCustomEmoji.length + i6, spanStart, spanEnd)) {
                                spannableString.removeSpan(py3Var4);
                                py3VarArr[i5] = py3Var2;
                            }
                        } else {
                            py3Var2 = py3Var3;
                        }
                        i5++;
                        py3Var3 = py3Var2;
                    }
                    py3Var = py3Var3;
                    if (messageEntity.offset + messageEntity.length <= spannableString.length()) {
                        int i7 = messageEntity.offset;
                        bn[] bnVarArr = (bn[]) spannableString.getSpans(i7, messageEntity.length + i7, bn.class);
                        if (bnVarArr != null && bnVarArr.length > 0) {
                            for (bn bnVar2 : bnVarArr) {
                                spannableString.removeSpan(bnVar2);
                            }
                        }
                        if (tL_messageEntityCustomEmoji.document != null) {
                            bnVar = new bn(tL_messageEntityCustomEmoji.document, f, fontMetricsInt);
                        } else {
                            bnVar = new bn(tL_messageEntityCustomEmoji.document_id, f, fontMetricsInt);
                        }
                        bnVar.top = z;
                        int i8 = messageEntity.offset;
                        spannableString.setSpan(bnVar, i8, messageEntity.length + i8, 33);
                        i3--;
                    }
                } else {
                    py3Var = py3Var3;
                }
                i4++;
                py3Var3 = py3Var;
            }
        }
        return spannableString;
    }

    public static TLRPC.Document O0(TLRPC.WebPage webPage, long j) {
        if (webPage.cached_page != null) {
            TLRPC.Document document = webPage.document;
            if (document != null && document.id == j) {
                return document;
            }
            for (int i = 0; i < webPage.cached_page.documents.size(); i++) {
                TLRPC.Document document2 = webPage.cached_page.documents.get(i);
                if (document2.id == j) {
                    return document2;
                }
            }
            return null;
        }
        return null;
    }

    public static boolean O3(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) && documentAttribute.mask) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharSequence P5(CharSequence charSequence, String str, TLObject tLObject) {
        CharSequence charSequence2;
        String str2;
        String str3;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int indexOf = TextUtils.indexOf(charSequence, str);
        if (indexOf >= 0) {
            TLObject tLObject2 = null;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                charSequence2 = moc.r(user).replace('\n', ' ');
                str2 = String.valueOf(user.id);
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                charSequence2 = chat.title.replace('\n', ' ');
                str2 = String.valueOf(-chat.id);
            } else if (tLObject instanceof TLRPC.TL_game) {
                charSequence2 = ((TLRPC.TL_game) tLObject).title.replace('\n', ' ');
                str2 = "game";
            } else {
                if (tLObject instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) tLObject;
                    charSequence2 = tL_chatInviteExported2.link.replace('\n', ' ');
                    str3 = "invite";
                    tL_chatInviteExported = tL_chatInviteExported2;
                } else if (tLObject instanceof TLRPC.ForumTopic) {
                    charSequence2 = ps4.j((TLRPC.ForumTopic) tLObject, null, null);
                    str3 = "topic";
                    tL_chatInviteExported = tLObject;
                } else {
                    charSequence2 = "";
                    str2 = "0";
                }
                String str4 = str3;
                tLObject2 = tL_chatInviteExported;
                str2 = str4;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(TextUtils.replace(charSequence, new String[]{str}, new CharSequence[]{charSequence2}));
            dlc dlcVar = new dlc(str2);
            dlcVar.c = tLObject2;
            spannableStringBuilder.setSpan(dlcVar, indexOf, charSequence2.length() + indexOf, 33);
            return spannableStringBuilder;
        }
        return charSequence;
    }

    public static boolean Q2(TLRPC.Document document, boolean z) {
        if (document != null && (("application/x-tgsticker".equals(document.mime_type) && !document.thumbs.isEmpty()) || "application/x-tgsdice".equals(document.mime_type))) {
            if (!z) {
                int size = document.attributes.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                        return documentAttribute.stickerset instanceof TLRPC.TL_inputStickerSetShortName;
                    }
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) {
                        return true;
                    }
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static boolean Q3(TLRPC.Message message, boolean z) {
        if (message != null && r1(message) != null && !(r1(message) instanceof TLRPC.TL_messageMediaEmpty)) {
            if (!z || !(r1(message) instanceof TLRPC.TL_messageMediaWebPage)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean R2(TLRPC.Message message) {
        boolean z;
        boolean B = qi3.B(message.dialog_id);
        if ((!B || message.stickerVerified == 1) && r1(message) != null) {
            TLRPC.Document document = r1(message).document;
            if (B && !message.out) {
                z = false;
            } else {
                z = true;
            }
            if (Q2(document, z)) {
                return true;
            }
        }
        return false;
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
        Object[] objArr = (qc9[]) spanned.getSpans(0, spanned.length(), qc9.class);
        int i6 = 0;
        while (true) {
            int i7 = 1;
            if (i6 >= objArr.length) {
                break;
            }
            qc9 qc9Var = objArr[i6];
            qc9Var.a.b = false;
            int spanStart = spanned.getSpanStart(qc9Var);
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
        Object[] objArr2 = (tm2[]) spanned.getSpans(0, spanned.length(), tm2.class);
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
                arrayList.add(new ec7(i11, i14, z4, z5, z6, str2));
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
            arrayList.add(new ec7(i11, length, z, z2, z6, null));
        }
    }

    public static int[] S5(TLRPC.Message message) {
        int i;
        int i2;
        ArrayList<TLRPC.TL_transcriptionTimestamp> arrayList = message.transcription_timestamps;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        String str = message.message;
        int size = arrayList.size() << 2;
        int[] iArr = new int[size];
        int i3 = -1;
        int i4 = 0;
        int i5 = -1;
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            TLRPC.TL_transcriptionTimestamp tL_transcriptionTimestamp = arrayList.get(i6);
            if (tL_transcriptionTimestamp != null && (i = tL_transcriptionTimestamp.offset) > i3 && i < str.length() && (i2 = tL_transcriptionTimestamp.time_ms) >= i5 && i2 >= 0) {
                int i7 = tL_transcriptionTimestamp.offset;
                while (i7 < str.length() && !Character.isWhitespace(str.charAt(i7))) {
                    i7++;
                }
                int i8 = tL_transcriptionTimestamp.offset;
                if (i7 != i8) {
                    if (i4 > 0) {
                        iArr[i4 - 1] = tL_transcriptionTimestamp.time_ms;
                        int i9 = i4 - 3;
                        if (iArr[i9] > i8) {
                            iArr[i9] = i8;
                        }
                    }
                    iArr[i4] = i8;
                    iArr[i4 + 1] = i7;
                    int i10 = i4 + 3;
                    int i11 = tL_transcriptionTimestamp.time_ms;
                    iArr[i4 + 2] = i11;
                    i4 += 4;
                    iArr[i10] = i11 + 600;
                    i5 = i11;
                    i3 = i8;
                }
            }
        }
        if (i4 == 0) {
            return null;
        }
        if (i4 == size) {
            return iArr;
        }
        return Arrays.copyOf(iArr, i4);
    }

    public static int T(int i) {
        if (p3(i)) {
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
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) || (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji)) {
                return true;
            }
        }
        return false;
    }

    public static boolean T3(TLRPC.Document document) {
        TLRPC.DocumentAttribute documentAttribute;
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                if (document.attributes.get(i) instanceof TLRPC.TL_documentAttributeAudio) {
                    return !documentAttribute.voice;
                }
            }
            if (!TextUtils.isEmpty(document.mime_type)) {
                String lowerCase = document.mime_type.toLowerCase();
                if (lowerCase.equals("audio/flac") || lowerCase.equals("audio/ogg") || lowerCase.equals("audio/opus") || lowerCase.equals("audio/x-opus+ogg") || (lowerCase.equals("application/octet-stream") && uf4.D(document).endsWith(".opus"))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static long U1(long j, TLRPC.Message message) {
        TLRPC.Peer peer;
        TLRPC.Peer peer2 = message.saved_peer_id;
        if (peer2 != null) {
            long j2 = peer2.chat_id;
            if (j2 == 0) {
                j2 = peer2.channel_id;
                if (j2 == 0) {
                    return peer2.user_id;
                }
            }
            return -j2;
        } else if (message.from_id.user_id != j) {
            return 0L;
        } else {
            TLRPC.MessageFwdHeader messageFwdHeader = message.fwd_from;
            if (messageFwdHeader != null && (peer = messageFwdHeader.saved_from_peer) != null) {
                return qi3.n(peer);
            }
            if ((messageFwdHeader == null || messageFwdHeader.from_id == null) && messageFwdHeader != null) {
                return 2666000L;
            }
            return j;
        }
    }

    public static boolean U2(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockTable) && !(pageBlock instanceof TL_iv.pageBlockMath) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument) && !(pageBlock instanceof TL_iv.pageBlockMap) && !(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockCollage) && !(pageBlock instanceof TL_iv.pageBlockSlideshow)) {
            return false;
        }
        return true;
    }

    public static boolean U3(TLRPC.Message message) {
        if (r1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return T3(r1(message).webpage.document);
        }
        if (r1(message) != null && T3(r1(message).document)) {
            return true;
        }
        return false;
    }

    public static boolean U4(TLRPC.Document document) {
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
                    TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                        if (documentAttribute.round_message) {
                            break;
                        }
                        i2 = documentAttribute.w;
                        i3 = documentAttribute.h;
                        z2 = true;
                    } else if (documentAttribute instanceof TLRPC.TL_documentAttributeAnimated) {
                        z = true;
                    } else if (documentAttribute instanceof TLRPC.TL_documentAttributeFilename) {
                        str = documentAttribute.file_name;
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
                    if (hqa.x0 && !z2 && "video/x-matroska".equals(document.mime_type)) {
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

    public static String V(TLRPC.Document document) {
        return W(document, "😀", null);
    }

    public static boolean V4(TLRPC.Message message) {
        TL_iv.RichMessage richMessage;
        if (message != null && (richMessage = message.rich_message) != null) {
            return U4(b0(TL_iv.pageBlockGroup.unwrap(richMessage.blocks), richMessage));
        }
        if (r1(message) == null || !X4(r1(message).document)) {
            if (r1(message) instanceof TLRPC.TL_messageMediaWebPage) {
                return U4(r1(message).webpage.document);
            }
            if (r1(message) != null && U4(r1(message).document)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static String W(TLRPC.Document document, String str, Integer num) {
        if (document != null) {
            int size = document.attributes.size();
            for (int i = 0; i < size; i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) || (documentAttribute instanceof TLRPC.TL_documentAttributeSticker)) {
                    if (num != null) {
                        TLRPC.TL_messages_stickerSet o0 = uz6.e0(num.intValue()).o0(documentAttribute.stickerset, true);
                        StringBuilder sb = new StringBuilder("");
                        if (o0 != null && o0.packs != null) {
                            for (int i2 = 0; i2 < o0.packs.size(); i2++) {
                                TLRPC.TL_stickerPack tL_stickerPack = o0.packs.get(i2);
                                if (tL_stickerPack.documents.contains(Long.valueOf(document.id))) {
                                    sb.append(tL_stickerPack.emoticon);
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(sb)) {
                            return sb.toString();
                        }
                    }
                    return documentAttribute.alt;
                }
            }
        }
        return str;
    }

    public static boolean W3(TLRPC.Document document) {
        if (document != null && "video/mp4".equals(document.mime_type)) {
            boolean z = false;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i3);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAnimated) {
                    z = true;
                } else if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    i = documentAttribute.w;
                    i2 = documentAttribute.h;
                }
            }
            if (z && i <= 1280 && i2 <= 1280) {
                return true;
            }
        }
        return false;
    }

    public static TLRPC.Photo X(ArrayList arrayList, TL_iv.RichMessage richMessage) {
        if (arrayList != null && richMessage != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                    ArrayList<TLRPC.Photo> arrayList2 = richMessage.photos;
                    long j = ((TL_iv.pageBlockPhoto) pageBlock).photo_id;
                    Typeface typeface = bm.a;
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
                    return X(((TL_iv.pageBlockCollage) pageBlock).items, richMessage);
                } else {
                    if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                        return X(((TL_iv.pageBlockSlideshow) pageBlock).items, richMessage);
                    }
                }
            }
        }
        return null;
    }

    public static String X0(TLRPC.Message message) {
        TLRPC.PhotoSize y;
        if (r1(message) instanceof TLRPC.TL_messageMediaDocument) {
            return uf4.t(null, J0(message));
        }
        if (r1(message) instanceof TLRPC.TL_messageMediaPhoto) {
            ArrayList<TLRPC.PhotoSize> arrayList = r1(message).photo.sizes;
            if (arrayList.size() > 0 && (y = uf4.y(arrayList, bm.b1(false), false, null, false)) != null) {
                return uf4.t(null, y);
            }
            return "";
        } else if ((r1(message) instanceof TLRPC.TL_messageMediaWebPage) && r1(message).webpage != null) {
            return uf4.t(null, r1(message).webpage.document);
        } else {
            return "";
        }
    }

    public static boolean X4(TLRPC.Document document) {
        if (document != null && Y4(document)) {
            return true;
        }
        return false;
    }

    public static TLRPC.PollAnswer Y(fc7 fc7Var, byte[] bArr) {
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll;
        TLRPC.Poll poll;
        TLRPC.MessageMedia q1 = q1(fc7Var);
        if ((q1 instanceof TLRPC.TL_messageMediaPoll) && (poll = (tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) q1).poll) != null && poll.answers != null) {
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
        TLRPC.WebPage webPage;
        TLRPC.PhotoSize y;
        if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            return uf4.t(null, messageMedia.document);
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
            ArrayList<TLRPC.PhotoSize> arrayList = messageMedia.photo.sizes;
            if (arrayList.size() > 0 && (y = uf4.y(arrayList, bm.b1(false), false, null, false)) != null) {
                return uf4.t(null, y);
            }
            return "";
        } else if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null) {
            return uf4.t(null, webPage.document);
        } else {
            return "";
        }
    }

    public static boolean Y4(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) || (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji)) {
                    return "video/webm".equals(document.mime_type);
                }
            }
        }
        return false;
    }

    public static void Y5(int i, TLRPC.Message message) {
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

    public static void a(Spannable spannable, ArrayList arrayList, boolean z) {
        b(spannable, arrayList, z, false, false, false, 0);
    }

    public static TLRPC.TodoItem a0(int i, fc7 fc7Var) {
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        TLRPC.TodoList todoList;
        TLRPC.MessageMedia q1 = q1(fc7Var);
        if ((q1 instanceof TLRPC.TL_messageMediaToDo) && (todoList = (tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) q1).todo) != null && todoList.list != null) {
            for (int i2 = 0; i2 < tL_messageMediaToDo.todo.list.size(); i2++) {
                TLRPC.TodoItem todoItem = tL_messageMediaToDo.todo.list.get(i2);
                if (todoItem.id == i) {
                    return todoItem;
                }
            }
        }
        return null;
    }

    public static boolean a3(int i, fc7 fc7Var) {
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        TLRPC.TodoList todoList;
        TLRPC.MessageMedia q1 = q1(fc7Var);
        if ((q1 instanceof TLRPC.TL_messageMediaToDo) && (todoList = (tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) q1).todo) != null && todoList.list != null) {
            for (int i2 = 0; i2 < tL_messageMediaToDo.completions.size(); i2++) {
                if (tL_messageMediaToDo.completions.get(i2).id == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean a5(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    return documentAttribute.voice;
                }
            }
        }
        return false;
    }

    public static boolean b(java.lang.CharSequence r21, java.util.ArrayList r22, boolean r23, boolean r24, boolean r25, boolean r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc7.b(java.lang.CharSequence, java.util.ArrayList, boolean, boolean, boolean, boolean, int):boolean");
    }

    public static TLRPC.Document b0(ArrayList arrayList, TL_iv.RichMessage richMessage) {
        if (arrayList != null && richMessage != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if (pageBlock instanceof TL_iv.pageBlockVideo) {
                    return bm.a0(((TL_iv.pageBlockVideo) pageBlock).video_id, richMessage.documents);
                } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                    return b0(((TL_iv.pageBlockCollage) pageBlock).items, richMessage);
                } else {
                    if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                        return b0(((TL_iv.pageBlockSlideshow) pageBlock).items, richMessage);
                    }
                }
            }
        }
        return null;
    }

    public static CharSequence b2(TLRPC.ChatReactions chatReactions) {
        String str;
        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
            return wi6.M0(2131754276, null);
        }
        if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i = 0; i < tL_chatReactionsSome.reactions.size(); i++) {
                if (i != 0) {
                    spannableStringBuilder.append((CharSequence) " ");
                }
                TLRPC.Reaction reaction = tL_chatReactionsSome.reactions.get(i);
                if (reaction instanceof TLRPC.TL_reactionEmoji) {
                    str = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
                } else if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d");
                    spannableStringBuilder2.setSpan(new bn(((TLRPC.TL_reactionCustomEmoji) reaction).document_id, (Paint.FontMetricsInt) null), 0, 1, 0);
                    str = spannableStringBuilder2;
                } else {
                    str = "";
                }
                spannableStringBuilder.append(sy3.m(str, null, false, null, 0));
            }
            return spannableStringBuilder;
        }
        return wi6.M0(2131747772, null);
    }

    public static boolean b4(TLRPC.Message message) {
        TLRPC.Photo photo;
        TL_iv.RichMessage richMessage;
        if (message != null && (richMessage = message.rich_message) != null) {
            if (X(TL_iv.pageBlockGroup.unwrap(richMessage.blocks), richMessage) != null) {
                return true;
            }
            return false;
        } else if (r1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            if ((r1(message).webpage.photo instanceof TLRPC.TL_photo) && !(r1(message).webpage.document instanceof TLRPC.TL_document)) {
                return true;
            }
            return false;
        } else {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction != null && (photo = messageAction.photo) != null) {
                return photo instanceof TLRPC.TL_photo;
            }
            return r1(message) instanceof TLRPC.TL_messageMediaPhoto;
        }
    }

    public static boolean b5(TLRPC.Message message) {
        if (r1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return a5(r1(message).webpage.document);
        }
        if (r1(message) != null && a5(r1(message).document)) {
            return true;
        }
        return false;
    }

    public static void c0(ArrayList arrayList, long j) {
        if (arrayList != null && !arrayList.isEmpty() && j != 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                if (message instanceof TLRPC.TL_messageEmpty) {
                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                    message.peer_id = tL_peerChannel;
                    tL_peerChannel.channel_id = j;
                }
            }
        }
    }

    public static void d(CharSequence charSequence, boolean z) {
        e(z, charSequence, true, false, false);
    }

    public static void d0(TL_iv.PageBlock pageBlock, int i, SpannableStringBuilder spannableStringBuilder, TL_iv.RichMessage richMessage) {
        if (!(pageBlock instanceof TL_iv.pageBlockTitle) && !(pageBlock instanceof TL_iv.pageBlockHeader) && !(pageBlock instanceof TL_iv.pageBlockSubheader) && !(pageBlock instanceof TL_iv.pageBlockHeading1) && !(pageBlock instanceof TL_iv.pageBlockHeading2) && !(pageBlock instanceof TL_iv.pageBlockHeading3) && !(pageBlock instanceof TL_iv.pageBlockHeading4) && !(pageBlock instanceof TL_iv.pageBlockHeading5) && !(pageBlock instanceof TL_iv.pageBlockHeading6) && !(pageBlock instanceof TL_iv.pageBlockBlockquote) && !(pageBlock instanceof TL_iv.pageBlockPullquote)) {
            int i2 = 0;
            if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !(pageBlock instanceof TL_iv.pageBlockKicker)) {
                if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                    TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                    while (i2 < pageblockblockquoteblocks.blocks.size()) {
                        if (i2 > 0) {
                            spannableStringBuilder.append("  ");
                        }
                        d0(pageblockblockquoteblocks.blocks.get(i2), i, spannableStringBuilder, richMessage);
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
                        spannableStringBuilder.append((CharSequence) f6(2131231564, "fx")).append(" ").append((CharSequence) wi6.M0(2131754859, null));
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockMap) {
                        spannableStringBuilder.append((CharSequence) wi6.M0(2131748359, null));
                        TL_iv.PageCaption pageCaption = pageBlock.caption;
                        if (pageCaption != null && !(pageCaption.text instanceof TL_iv.textEmpty)) {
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
                            TL_iv.PageListItem pageListItem = pageblocklist.items.get(i3);
                            if (pageListItem instanceof TL_iv.TL_pageListItemText) {
                                TL_iv.TL_pageListItemText tL_pageListItemText = (TL_iv.TL_pageListItemText) pageListItem;
                                if (tL_pageListItemText.checkbox) {
                                    spannableStringBuilder.append((CharSequence) M(tL_pageListItemText.checked)).append(" ");
                                } else {
                                    spannableStringBuilder.append("• ");
                                }
                                g0(tL_pageListItemText.text, i, spannableStringBuilder, 0);
                            } else if (pageListItem instanceof TL_iv.TL_pageListItemBlocks) {
                                TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks = (TL_iv.TL_pageListItemBlocks) pageListItem;
                                if (tL_pageListItemBlocks.checkbox) {
                                    spannableStringBuilder.append((CharSequence) M(tL_pageListItemBlocks.checked)).append(" ");
                                } else {
                                    spannableStringBuilder.append("• ");
                                }
                                for (int i4 = 0; i4 < tL_pageListItemBlocks.blocks.size(); i4++) {
                                    if (i4 > 0) {
                                        spannableStringBuilder.append("  ");
                                    }
                                    d0(tL_pageListItemBlocks.blocks.get(i4), i, spannableStringBuilder, richMessage);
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
                            TL_iv.PageListOrderedItem pageListOrderedItem = pageblockorderedlist.items.get(i5);
                            if (pageListOrderedItem instanceof TL_iv.TL_pageListOrderedItemText) {
                                TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = (TL_iv.TL_pageListOrderedItemText) pageListOrderedItem;
                                spannableStringBuilder.append((CharSequence) tL_pageListOrderedItemText.num);
                                spannableStringBuilder.append(". ");
                                if (tL_pageListOrderedItemText.checkbox) {
                                    spannableStringBuilder.append((CharSequence) M(tL_pageListOrderedItemText.checked)).append(" ");
                                }
                                g0(tL_pageListOrderedItemText.text, i, spannableStringBuilder, 0);
                            } else if (pageListOrderedItem instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                                TL_iv.TL_pageListOrderedItemBlocks tL_pageListOrderedItemBlocks = (TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem;
                                spannableStringBuilder.append((CharSequence) tL_pageListOrderedItemBlocks.num);
                                spannableStringBuilder.append(". ");
                                if (tL_pageListOrderedItemBlocks.checkbox) {
                                    spannableStringBuilder.append((CharSequence) M(tL_pageListOrderedItemBlocks.checked)).append(" ");
                                }
                                for (int i6 = 0; i6 < tL_pageListOrderedItemBlocks.blocks.size(); i6++) {
                                    if (i6 > 0) {
                                        spannableStringBuilder.append("  ");
                                    }
                                    d0(tL_pageListOrderedItemBlocks.blocks.get(i6), i, spannableStringBuilder, richMessage);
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
                        spannableStringBuilder.append((CharSequence) f6(2131231586, "⊞")).append(" ");
                        TL_iv.RichText richText = ((TL_iv.pageBlockTable) pageBlock).title;
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            g0(richText, i, spannableStringBuilder, 0);
                            return;
                        } else {
                            spannableStringBuilder.append((CharSequence) wi6.M0(2131754850, null));
                            return;
                        }
                    } else if (pageBlock instanceof TL_iv.pageBlockAudio) {
                        TL_iv.pageBlockAudio pageblockaudio = (TL_iv.pageBlockAudio) pageBlock;
                        while (true) {
                            if (i2 >= richMessage.documents.size()) {
                                break;
                            } else if (richMessage.documents.get(i2).id == pageblockaudio.audio_id) {
                                document = richMessage.documents.get(i2);
                                break;
                            } else {
                                i2++;
                            }
                        }
                        if (document != null) {
                            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) bm.W(TLRPC.TL_documentAttributeAudio.class, document.attributes);
                            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = (TLRPC.TL_documentAttributeFilename) bm.W(TLRPC.TL_documentAttributeFilename.class, document.attributes);
                            if (tL_documentAttributeAudio != null) {
                                if (!TextUtils.isEmpty(tL_documentAttributeAudio.title) && !TextUtils.isEmpty(tL_documentAttributeAudio.performer)) {
                                    spannableStringBuilder.append((CharSequence) f6(2131231556, "🎵")).append(" ").append((CharSequence) tL_documentAttributeAudio.performer).append(" – ").append((CharSequence) tL_documentAttributeAudio.title);
                                    return;
                                } else if (!TextUtils.isEmpty(tL_documentAttributeAudio.title)) {
                                    spannableStringBuilder.append((CharSequence) f6(2131231556, "🎵")).append(" ").append((CharSequence) tL_documentAttributeAudio.title);
                                    return;
                                } else if (tL_documentAttributeFilename != null && tL_documentAttributeFilename.file_name != null) {
                                    spannableStringBuilder.append((CharSequence) f6(2131231556, "🎵")).append(" ").append((CharSequence) tL_documentAttributeFilename.file_name);
                                    return;
                                } else {
                                    return;
                                }
                            } else if (tL_documentAttributeFilename != null && tL_documentAttributeFilename.file_name != null) {
                                spannableStringBuilder.append((CharSequence) f6(2131231556, "🎵")).append(" ").append((CharSequence) tL_documentAttributeFilename.file_name);
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
                        TLRPC.Document a0 = bm.a0(((TL_iv.pageBlockDocument) pageBlock).document_id, richMessage.documents);
                        if (a0 != null) {
                            String D = uf4.D(a0);
                            SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) f6(2131232149, "📎")).append(" ");
                            if (TextUtils.isEmpty(D)) {
                                D = wi6.M0(2131753960, null);
                            }
                            append.append((CharSequence) D);
                            return;
                        }
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockCover) {
                        d0(((TL_iv.pageBlockCover) pageBlock).cover, i, spannableStringBuilder, richMessage);
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                        spannableStringBuilder.append((CharSequence) wi6.M0(2131753933, null));
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
                        spannableStringBuilder.append((CharSequence) wi6.M0(2131753918, null));
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                        spannableStringBuilder.append((CharSequence) wi6.M0(2131754891, null));
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                        spannableStringBuilder.append((CharSequence) wi6.M0(2131754851, null));
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockUnsupported) {
                        spannableStringBuilder.append((CharSequence) wi6.M0(2131743310, null));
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

    public static long d2(int i, TLRPC.Message message, int i2) {
        long f2 = f2(i, message, q7e.a(i2, 1), q7e.a(i2, 4));
        if (f2 == 0 && q7e.a(i2, 8)) {
            return -1L;
        }
        return f2;
    }

    public static boolean d4(TLRPC.StickerSetCovered stickerSetCovered) {
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet;
        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && !stickerSet.emojis) {
            return false;
        }
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else {
            arrayList = stickerSetCovered.covers;
        }
        if (stickerSetCovered != null && arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (!w3(arrayList.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean d6(TLRPC.Message message) {
        int i;
        if ((message == null || message.media == null || ((!a5(J0(message)) && !s4(message)) || message.media.ttl_seconds != Integer.MAX_VALUE)) && !(r1(message) instanceof TLRPC.TL_messageMediaPaidMedia)) {
            if (message instanceof TLRPC.TL_message_secret) {
                if (((r1(message) instanceof TLRPC.TL_messageMediaPhoto) || V4(message)) && (i = message.ttl) > 0 && i <= 60) {
                    return true;
                }
                return false;
            } else if (((r1(message) instanceof TLRPC.TL_messageMediaPhoto) || (r1(message) instanceof TLRPC.TL_messageMediaDocument)) && r1(message).ttl_seconds != 0) {
                return true;
            } else {
                return false;
            }
        }
        return true;
    }

    public static void e(boolean z, CharSequence charSequence, boolean z2, boolean z4, boolean z5) {
        if ((charSequence instanceof Spannable) && N(charSequence)) {
            try {
                bm.c((Spannable) charSequence, 1, z5, false);
            } catch (Exception e) {
                zf4.g(e, true);
            }
            h(z, charSequence, z2, 0, 0, z4);
        }
    }

    public static SpannableStringBuilder e0(TL_iv.RichMessage richMessage) {
        return f0(richMessage, 1024);
    }

    public static long e1(TLRPC.Message message) {
        return F1(message.from_id);
    }

    public static long e2(int i, TLRPC.Message message, boolean z) {
        return f2(i, message, z, false);
    }

    public static boolean e4(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        TLRPC.StickerSet stickerSet;
        if ((tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.emojis) && tL_messages_stickerSet != null && tL_messages_stickerSet.documents != null) {
            for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                if (!w3(tL_messages_stickerSet.documents.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean e5(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        TLRPC.PollResults pollResults;
        if (tL_messageMediaPoll != null && (pollResults = tL_messageMediaPoll.results) != null && !pollResults.results.isEmpty()) {
            int size = tL_messageMediaPoll.results.results.size();
            for (int i = 0; i < size; i++) {
                if (tL_messageMediaPoll.results.results.get(i).voters > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static SpannableStringBuilder f0(TL_iv.RichMessage richMessage, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (richMessage != null) {
            ArrayList<TL_iv.PageBlock> unwrap = TL_iv.pageBlockGroup.unwrap(richMessage.blocks);
            for (int i2 = 0; i2 < unwrap.size(); i2++) {
                TL_iv.PageBlock pageBlock = unwrap.get(i2);
                if (i2 > 0) {
                    spannableStringBuilder.append((CharSequence) "  ");
                }
                d0(pageBlock, i, spannableStringBuilder, richMessage);
                if (spannableStringBuilder.length() >= i) {
                    spannableStringBuilder.delete(i, spannableStringBuilder.length());
                    spannableStringBuilder.append((CharSequence) "…");
                    return spannableStringBuilder;
                }
            }
        }
        return spannableStringBuilder;
    }

    public static long f2(int i, TLRPC.Message message, boolean z, boolean z2) {
        int i2;
        long e = znc.h(i).e();
        if (z2) {
            return y1(message);
        }
        if ((message.flags & 1073741824) != 0 && qi3.n(message.peer_id) == e) {
            i2 = message.quick_reply_shortcut_id;
        } else if (!z && i >= 0 && qi3.n(message.peer_id) == e) {
            return U1(e, message);
        } else {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionTopicCreate) {
                i2 = message.id;
            } else {
                TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
                if (messageReplyHeader != null && messageReplyHeader.forum_topic) {
                    if ((message instanceof TLRPC.TL_messageService) && !(messageAction instanceof TLRPC.TL_messageActionPinMessage)) {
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

    public static boolean f3(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                if (document.attributes.get(i) instanceof TLRPC.TL_documentAttributeHasStickers) {
                    return true;
                }
            }
        }
        return false;
    }

    public static SpannableStringBuilder f6(int i, String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new gp2(i, 0), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static void g(int i, TLRPC.MessageReactions messageReactions, int i2, long j, boolean z) {
        TLRPC.MessageReactor messageReactor = null;
        boolean z2 = false;
        TLRPC.ReactionCount reactionCount = null;
        for (int i3 = 0; i3 < messageReactions.results.size(); i3++) {
            if (messageReactions.results.get(i3).reaction instanceof TLRPC.TL_reactionPaid) {
                reactionCount = messageReactions.results.get(i3);
            }
        }
        int i4 = 0;
        while (true) {
            if (i4 >= messageReactions.top_reactors.size()) {
                break;
            } else if (messageReactions.top_reactors.get(i4).my) {
                messageReactor = messageReactions.top_reactors.get(i4);
                break;
            } else {
                i4++;
            }
        }
        if (reactionCount == null && i2 > 0) {
            reactionCount = new TLRPC.TL_reactionCount();
            reactionCount.reaction = new TLRPC.TL_reactionPaid();
            messageReactions.results.add(0, reactionCount);
        }
        if (reactionCount != null) {
            reactionCount.chosen = z;
            int max = Math.max(0, reactionCount.count + i2);
            reactionCount.count = max;
            if (max <= 0) {
                messageReactions.results.remove(reactionCount);
            }
        }
        if (messageReactor == null && i2 > 0) {
            messageReactor = new TLRPC.TL_messageReactor();
            messageReactor.my = true;
            messageReactions.top_reactors.add(messageReactor);
        }
        if (messageReactor != null) {
            messageReactor.count = Math.max(0, messageReactor.count + i2);
            int i5 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
            if (i5 == 0) {
                z2 = true;
            }
            messageReactor.anonymous = z2;
            if (j != 0 && i5 != 0) {
                messageReactor.peer_id = pk7.u1(i).A1(j);
            } else {
                messageReactor.peer_id = pk7.u1(i).A1(znc.h(i).e());
            }
            if (messageReactor.count <= 0) {
                messageReactions.top_reactors.remove(messageReactor);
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
                    spannableStringBuilder.setSpan(new alc(richText.url, obj), length, spannableStringBuilder.length(), 33);
                }
            } else if (richText instanceof TL_iv.textEmail) {
                g0(richText.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    ?? obj2 = new Object();
                    obj2.a = i2;
                    spannableStringBuilder.setSpan(new elc("mailto:" + richText.email, obj2), length, spannableStringBuilder.length(), 33);
                }
            } else if (richText instanceof TL_iv.textMath) {
                spannableStringBuilder.append((CharSequence) f6(2131231564, "fx")).append(" ").append((CharSequence) wi6.M0(2131754859, null));
            } else if (richText instanceof TL_iv.textPhone) {
                g0(richText.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    TL_iv.textPhone textphone = (TL_iv.textPhone) richText;
                    String i3 = mh8.i(textphone.phone, false);
                    if (textphone.phone.startsWith("+")) {
                        i3 = o40.j("+", i3);
                    }
                    ?? obj3 = new Object();
                    obj3.a = i2;
                    spannableStringBuilder.setSpan(new clc(o40.j("tel:", i3), (gzb) obj3), length, spannableStringBuilder.length(), 33);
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
                spannableStringBuilder.setSpan(new hzb(obj4, 0), length, spannableStringBuilder.length(), 33);
            }
        }
    }

    public static int g2(TLRPC.Message message) {
        int i = !message.unread ? 1 : 0;
        if (!message.media_unread) {
            return i | 2;
        }
        return i;
    }

    public static boolean g3(TLRPC.Document document) {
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

    public static boolean g4(TLRPC.Document document) {
        if (document != null && document.thumbs != null) {
            for (int i = 0; i < document.video_thumbs.size(); i++) {
                if ("f".equals(document.video_thumbs.get(i).type)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean g5(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        TLRPC.PollResults pollResults;
        if (tL_messageMediaPoll != null && (pollResults = tL_messageMediaPoll.results) != null && !pollResults.results.isEmpty()) {
            int size = tL_messageMediaPoll.results.results.size();
            for (int i = 0; i < size; i++) {
                if (tL_messageMediaPoll.results.results.get(i).chosen) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void h(boolean r18, java.lang.CharSequence r19, boolean r20, int r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc7.h(boolean, java.lang.CharSequence, boolean, int, int, boolean):void");
    }

    public static CharSequence i0(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        p0c.M();
        TextPaint textPaint = p0c.m2;
        if (textPaint == null) {
            textPaint = new TextPaint(1);
            textPaint.setTypeface(bm.o());
            textPaint.setTextSize(bm.M(Math.max(16, hqa.T0) - 2));
        }
        return k0(tL_textWithEntities, z, false, textPaint);
    }

    public static String i2(TLObject tLObject, ArrayList arrayList, int i) {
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
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (user.deleted) {
                    str = wi6.M0(2131749000, null);
                } else {
                    str = yx2.m(0, user.first_name, user.last_name);
                }
                K = moc.p(user);
                j = user.id;
            } else {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                str = chat.title;
                K = bf2.K(chat, false);
                j = -chat.id;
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

    public static CharSequence j0(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, TextPaint textPaint) {
        return k0(tL_textWithEntities, z, false, textPaint);
    }

    public static int j1(TLRPC.BotInlineResult botInlineResult) {
        int n2 = (int) n2(botInlineResult.content);
        if (n2 == 0) {
            return (int) n2(botInlineResult.thumb);
        }
        return n2;
    }

    public static String j2(ArrayList arrayList) {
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
        return wi6.M0(2131743138, null).toLowerCase();
    }

    public static CharSequence k0(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, boolean z2, TextPaint textPaint) {
        if (tL_textWithEntities != null && tL_textWithEntities.text != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            b(spannableStringBuilder, tL_textWithEntities.entities, z, false, z2, false, 0);
            return M5(sy3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        }
        return "";
    }

    public static int[] k1(TLRPC.BotInlineResult botInlineResult) {
        int[] o2 = o2(botInlineResult.content);
        if (o2 == null) {
            int[] o22 = o2(botInlineResult.thumb);
            return o22 == null ? new int[]{0, 0} : o22;
        }
        return o2;
    }

    public static boolean k4(TLRPC.Message message) {
        if (message != null) {
            if ((message.flags & 1073741824) != 0 || message.quick_reply_shortcut != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static int l2(TLRPC.TL_document tL_document) {
        if (tL_document != null) {
            int size = tL_document.attributes.size();
            for (int i = 0; i < size; i++) {
                TLRPC.DocumentAttribute documentAttribute = tL_document.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    return documentAttribute.w;
                }
            }
        }
        return 0;
    }

    public static void l6(int i, long j, TLRPC.TL_messageMediaToDo tL_messageMediaToDo, int i2, boolean z, int i3) {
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
            TLRPC.TL_todoCompletion tL_todoCompletion = new TLRPC.TL_todoCompletion();
            tL_todoCompletion.id = i2;
            tL_todoCompletion.completed_by = pk7.u1(i).A1(j);
            tL_todoCompletion.date = i3;
            tL_messageMediaToDo.flags |= 1;
            tL_messageMediaToDo.completions.add(tL_todoCompletion);
        }
    }

    public static TLRPC.InputStickerSet m1(TLRPC.Document document) {
        if (document == null) {
            return null;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) || (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji)) {
                TLRPC.InputStickerSet inputStickerSet = documentAttribute.stickerset;
                if (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty) {
                    return null;
                }
                return inputStickerSet;
            }
        }
        return null;
    }

    public static boolean m3(TLRPC.Message message) {
        if (message != null) {
            if (p3(message.id) || message.ephemeralReceiverBotId != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static TLRPC.InputStickerSet n1(TLRPC.Message message) {
        TLRPC.Document J0 = J0(message);
        if (J0 != null) {
            return m1(J0);
        }
        return null;
    }

    public static double n2(TLRPC.WebDocument webDocument) {
        if (webDocument == null) {
            return 0.0d;
        }
        int size = webDocument.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = webDocument.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                return documentAttribute.duration;
            }
            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                return documentAttribute.duration;
            }
        }
        return 0.0d;
    }

    public static boolean n5(TLRPC.Message message) {
        if (m3(message)) {
            if (message.ephemeralReceiverBotId == -1 || message.ephemeralAnchorMsgId != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static int[] o2(TLRPC.WebDocument webDocument) {
        if (webDocument == null) {
            return null;
        }
        int size = webDocument.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = webDocument.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                return new int[]{documentAttribute.w, documentAttribute.h};
            }
            if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                return new int[]{documentAttribute.w, documentAttribute.h};
            }
        }
        return null;
    }

    public static boolean o3(TLRPC.Message message) {
        if (m3(message) && !n5(message)) {
            return true;
        }
        return false;
    }

    public static void o6(ArrayList arrayList, List list) {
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

    public static boolean p(TLRPC.Document document) {
        if ((Q2(document, true) || Y4(document)) && nf6.e(1)) {
            return true;
        }
        return false;
    }

    public static boolean p3(int i) {
        if ((i & 1879048192) == 1610612736) {
            return true;
        }
        return false;
    }

    public static void p5(TLRPC.Message message, TLRPC.Message message2) {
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

    public static void p6(TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollResults pollResults) {
        TLRPC.Poll poll;
        ArrayList<TLRPC.PollAnswerVoters> arrayList;
        ArrayList arrayList2;
        byte[] bArr;
        ArrayList<TLRPC.PollAnswerVoters> arrayList3;
        if (tL_messageMediaPoll != null && pollResults != null) {
            int i = pollResults.flags & 2;
            boolean z = pollResults.min;
            if (i != 0) {
                if (z && (arrayList3 = tL_messageMediaPoll.results.results) != null) {
                    int size = arrayList3.size();
                    arrayList2 = null;
                    bArr = null;
                    for (int i2 = 0; i2 < size; i2++) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll.results.results.get(i2);
                        if (pollAnswerVoters.chosen) {
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(pollAnswerVoters.option);
                        }
                        if (pollAnswerVoters.correct) {
                            bArr = pollAnswerVoters.option;
                        }
                    }
                } else {
                    arrayList2 = null;
                    bArr = null;
                }
                TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
                ArrayList<TLRPC.PollAnswerVoters> arrayList4 = pollResults.results;
                pollResults2.results = arrayList4;
                if (arrayList2 != null || bArr != null) {
                    int size2 = arrayList4.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        TLRPC.PollAnswerVoters pollAnswerVoters2 = tL_messageMediaPoll.results.results.get(i3);
                        if (arrayList2 != null) {
                            int size3 = arrayList2.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size3) {
                                    break;
                                } else if (Arrays.equals(pollAnswerVoters2.option, (byte[]) arrayList2.get(i4))) {
                                    pollAnswerVoters2.chosen = true;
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
                        if (bArr != null && Arrays.equals(pollAnswerVoters2.option, bArr)) {
                            pollAnswerVoters2.correct = true;
                            bArr = null;
                        }
                        if (arrayList2 == null && bArr == null) {
                            break;
                        }
                    }
                }
                tL_messageMediaPoll.results.flags |= 2;
            } else if (!z && (poll = tL_messageMediaPoll.poll) != null && poll.hide_results_until_close && ((arrayList = pollResults.results) == null || arrayList.isEmpty())) {
                tL_messageMediaPoll.results.results = new ArrayList<>();
                TLRPC.PollResults pollResults3 = tL_messageMediaPoll.results;
                pollResults3.flags = q7e.b(pollResults3.flags, 2, false);
            }
            if ((pollResults.flags & 4) != 0) {
                TLRPC.PollResults pollResults4 = tL_messageMediaPoll.results;
                pollResults4.total_voters = pollResults.total_voters;
                pollResults4.flags |= 4;
            }
            if ((pollResults.flags & 8) != 0) {
                TLRPC.PollResults pollResults5 = tL_messageMediaPoll.results;
                pollResults5.recent_voters = pollResults.recent_voters;
                pollResults5.flags |= 8;
            }
            if ((pollResults.flags & 16) != 0) {
                TLRPC.PollResults pollResults6 = tL_messageMediaPoll.results;
                pollResults6.solution = pollResults.solution;
                pollResults6.solution_entities = pollResults.solution_entities;
                pollResults6.flags |= 16;
            }
            if (!pollResults.min) {
                TLRPC.PollResults pollResults7 = tL_messageMediaPoll.results;
                pollResults7.has_unread_votes = pollResults.has_unread_votes;
                pollResults7.can_view_stats = pollResults.can_view_stats;
            }
        }
    }

    public static TLRPC.MessageMedia q1(fc7 fc7Var) {
        TLRPC.Message message;
        if (fc7Var != null && (message = fc7Var.k) != null) {
            TLRPC.MessageMedia messageMedia = fc7Var.a1;
            if (messageMedia != null) {
                return messageMedia;
            }
            return r1(message);
        }
        return null;
    }

    public static CharSequence q2() {
        if (z3 == null) {
            z3 = new SpannableStringBuilder("g");
            gp2 gp2Var = new gp2(2131232174, 0);
            gp2Var.I = 0.7f;
            gp2Var.J = 0.7f;
            z3.setSpan(gp2Var, 0, 1, 33);
        }
        return z3;
    }

    public static boolean r(int i, boolean z, TLRPC.Message message, TLRPC.Chat chat) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.Peer peer;
        if (message != null) {
            if (!bf2.V(chat) || !(message.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) {
                if (message.id >= 0) {
                    if (chat == null && (peer = message.peer_id) != null && peer.channel_id != 0) {
                        chat = pk7.u1(i).M0(Long.valueOf(message.peer_id.channel_id));
                    }
                    if (bf2.T(chat)) {
                        if (z && !chat.megagroup) {
                            if (!chat.creator) {
                                TLRPC.TL_chatAdminRights tL_chatAdminRights2 = chat.admin_rights;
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
                                if (message.id == 1 || !bf2.y(13, chat)) {
                                    return false;
                                }
                            } else if (!z) {
                                if (message.id != 1) {
                                    if (!chat.creator && (((tL_chatAdminRights = chat.admin_rights) == null || (!tL_chatAdminRights.delete_messages && (!z2 || (!chat.megagroup && !tL_chatAdminRights.post_messages)))) && (!chat.megagroup || !z2))) {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            }
                        }
                    } else if (!z && !message.out && bf2.T(chat)) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public static TLRPC.MessageMedia r1(TLRPC.Message message) {
        TLRPC.MessageMedia messageMedia = message.media;
        if (messageMedia != null && !(messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) && !messageMedia.extended_media.isEmpty() && (message.media.extended_media.get(0) instanceof TLRPC.TL_messageExtendedMedia)) {
            return ((TLRPC.TL_messageExtendedMedia) message.media.extended_media.get(0)).media;
        }
        return message.media;
    }

    public static boolean r4(TLRPC.Document document) {
        if (document != null && "video/mp4".equals(document.mime_type)) {
            boolean z = false;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i3);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    i = documentAttribute.w;
                    i2 = documentAttribute.h;
                    z = documentAttribute.round_message;
                }
            }
            if (z && i <= 1280 && i2 <= 1280) {
                return true;
            }
        }
        return false;
    }

    public static StaticLayout r5(CharSequence charSequence, TextPaint textPaint, int i, float f, float f2, boolean z, Layout.Alignment alignment, boolean z2) {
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

    public static void r6(TLRPC.Message message, TLRPC.TL_messageReactions tL_messageReactions) {
        if (message != null && tL_messageReactions != null) {
            TLRPC.TL_messageReactions tL_messageReactions2 = message.reactions;
            if (tL_messageReactions2 != null) {
                int size = tL_messageReactions2.results.size();
                boolean z = false;
                for (int i = 0; i < size; i++) {
                    TLRPC.ReactionCount reactionCount = message.reactions.results.get(i);
                    int size2 = tL_messageReactions.results.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        TLRPC.ReactionCount reactionCount2 = tL_messageReactions.results.get(i2);
                        if (wf9.g(reactionCount.reaction, reactionCount2.reaction)) {
                            if (!z && tL_messageReactions.min && reactionCount.chosen) {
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
            message.reactions = tL_messageReactions;
            message.flags |= 1048576;
        }
    }

    public static boolean s4(TLRPC.Message message) {
        if ((r1(message) instanceof TLRPC.TL_messageMediaWebPage) && r1(message).webpage != null) {
            return r4(r1(message).webpage.document);
        }
        if (r1(message) != null && r4(r1(message).document)) {
            return true;
        }
        return false;
    }

    public static StaticLayout s5(CharSequence charSequence, TextPaint textPaint, int i, float f, boolean z) {
        return r5(charSequence, textPaint, i, 1.0f, f, z, Layout.Alignment.ALIGN_NORMAL, false);
    }

    public static long t1(TLRPC.MessageMedia messageMedia) {
        TLRPC.Document document;
        TLRPC.WebPage webPage;
        if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null) {
            document = webPage.document;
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

    public static CharSequence t6() {
        CharSequence[] charSequenceArr = y3;
        if (charSequenceArr == null) {
            charSequenceArr = new CharSequence[2];
            y3 = charSequenceArr;
        }
        if (charSequenceArr[0] == null) {
            charSequenceArr[0] = new SpannableStringBuilder("u");
            gp2 gp2Var = new gp2(2131231983, 0);
            gp2Var.H = 0.9f;
            gp2Var.r = 0.0f;
            gp2Var.s = bm.M(1.0f);
            ((SpannableStringBuilder) y3[0]).setSpan(gp2Var, 0, 1, 33);
        }
        return y3[0];
    }

    public static String u0(TLRPC.Document document, boolean z) {
        String str;
        if (document != null && !"audio/ogg".equals(document.mime_type)) {
            int size = document.attributes.size();
            for (int i = 0; i < size; i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    if (!documentAttribute.voice) {
                        String str2 = documentAttribute.performer;
                        String str3 = documentAttribute.title;
                        if (!TextUtils.isEmpty(str2)) {
                            for (int i2 = 0; i2 < 14; i2++) {
                                str2 = str2.replace(w3[i2], " ");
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

    public static boolean v3(TLRPC.Message message) {
        if ((message.flags & 4) != 0 && message.fwd_from != null) {
            return true;
        }
        return false;
    }

    public static boolean v4(TLRPC.Message message) {
        if (message instanceof TLRPC.TL_message_secret) {
            if (((r1(message) instanceof TLRPC.TL_messageMediaPhoto) || s4(message) || V4(message)) && r1(message).ttl_seconds != 0) {
                return true;
            }
            return false;
        } else if (message instanceof TLRPC.TL_message) {
            if (((r1(message) instanceof TLRPC.TL_messageMediaPhoto) || (r1(message) instanceof TLRPC.TL_messageMediaDocument)) && r1(message).ttl_seconds != 0) {
                return true;
            }
            return false;
        } else {
            return false;
        }
    }

    public static long w0(TLRPC.Message message) {
        TLRPC.Peer peer = message.peer_id;
        if (peer != null) {
            return peer.channel_id;
        }
        return 0L;
    }

    public static boolean w3(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) {
                return ((TLRPC.TL_documentAttributeCustomEmoji) documentAttribute).free;
            }
        }
        return false;
    }

    public static boolean y(TLRPC.Document document) {
        String str;
        if (document != null && (str = document.mime_type) != null) {
            if ((g3(document) && (str.equalsIgnoreCase("image/png") || str.equalsIgnoreCase("image/jpg") || str.equalsIgnoreCase("image/jpeg"))) || (Build.VERSION.SDK_INT >= 26 && str.equalsIgnoreCase("image/heic"))) {
                for (int i = 0; i < document.attributes.size(); i++) {
                    TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                        TLRPC.TL_documentAttributeImageSize tL_documentAttributeImageSize = (TLRPC.TL_documentAttributeImageSize) documentAttribute;
                        if (tL_documentAttributeImageSize.w >= 6000 || tL_documentAttributeImageSize.h >= 6000) {
                            return false;
                        }
                        return true;
                    }
                }
            } else {
                boolean z = l21.a;
            }
        }
        return false;
    }

    public static long y1(TLRPC.Message message) {
        TLRPC.Peer peer;
        if (message == null || (peer = message.saved_peer_id) == null) {
            return 0L;
        }
        long j = peer.chat_id;
        if (j == 0) {
            j = peer.channel_id;
            if (j == 0) {
                return peer.user_id;
            }
        }
        return -j;
    }

    public static String z1(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && !documentAttribute.voice) {
                    String str = documentAttribute.performer;
                    if (TextUtils.isEmpty(str)) {
                        return wi6.M0(2131753886, null);
                    }
                    return str;
                }
            }
        }
        return wi6.M0(2131753886, null);
    }

    public final int A0() {
        if (t2()) {
            return bm.M(51.0f);
        }
        return 0;
    }

    public final java.lang.String A1(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc7.A1(boolean):java.lang.String");
    }

    public final boolean A2(vf9 vf9Var) {
        if (B2() && vf9Var != null) {
            for (int i = 0; i < this.k.reactions.results.size(); i++) {
                if (vf9Var.f(this.k.reactions.results.get(i).reaction)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean A3() {
        return D3(this.k);
    }

    public final boolean A4() {
        if (this.R0 != null) {
            return true;
        }
        return false;
    }

    public boolean A5() {
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        if (!this.k2 && !this.X2 && E0(this.k) != 489000) {
            boolean z = this.o2;
            int i = this.K1;
            if (z) {
                long j = znc.h(i).n;
                long U1 = U1(j, this.k);
                if (U1 != j && U1 != 2666000 && (message = this.k) != null && (messageFwdHeader = message.fwd_from) != null) {
                    if (messageFwdHeader.from_id != null || messageFwdHeader.saved_from_id != null) {
                        return true;
                    }
                    return false;
                }
                return false;
            } else if (this.D != 27 && !A4() && !this.D2 && !this.t1 && !this.r1 && this.T == 0) {
                if (this.q2 != 2) {
                    TLRPC.Message message2 = this.k;
                    if (!message2.noforwards) {
                        if (message2.fwd_from != null && !Y3()) {
                            TLRPC.Message message3 = this.k;
                            if (message3.fwd_from.saved_from_peer != null && E0(message3) == znc.h(i).e()) {
                                return true;
                            }
                        }
                        int i2 = this.D;
                        if (i2 != 13 && i2 != 15 && i2 != 19) {
                            TLRPC.MessageFwdHeader messageFwdHeader2 = this.k.fwd_from;
                            if (messageFwdHeader2 == null || !(messageFwdHeader2.from_id instanceof TLRPC.TL_peerChannel) || Y3()) {
                                if (z3()) {
                                    TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(this.k.from_id.user_id));
                                    if (Z1 == null || !Z1.bot || (!"reviews_bot".equals(moc.p(Z1)) && !"ReviewInsightsBot".equals(moc.p(Z1)))) {
                                        if (!(r1(this.k) instanceof TLRPC.TL_messageMediaEmpty) && r1(this.k) != null) {
                                            if (!(r1(this.k) instanceof TLRPC.TL_messageMediaWebPage) || (r1(this.k).webpage instanceof TLRPC.TL_webPage)) {
                                                if (Z1 == null || !Z1.bot || u2()) {
                                                    if (!X3()) {
                                                        if (!(r1(this.k) instanceof TLRPC.TL_messageMediaGame)) {
                                                            if ((!(r1(this.k) instanceof TLRPC.TL_messageMediaInvoice) || u2()) && !(r1(this.k) instanceof TLRPC.TL_messageMediaWebPage)) {
                                                                TLRPC.Peer peer = this.k.peer_id;
                                                                TLRPC.Chat chat = null;
                                                                if (peer != null) {
                                                                    long j2 = peer.channel_id;
                                                                    if (j2 != 0) {
                                                                        chat = x0(null, null, j2);
                                                                    }
                                                                }
                                                                if (bf2.T(chat) && chat.megagroup && bf2.t0(chat) && !(r1(this.k) instanceof TLRPC.TL_messageMediaContact) && !(r1(this.k) instanceof TLRPC.TL_messageMediaGeo)) {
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
                                if ((message4.from_id instanceof TLRPC.TL_peerChannel) || message4.post) {
                                    if (!(r1(message4) instanceof TLRPC.TL_messageMediaWebPage) || Y3()) {
                                        if (!J4()) {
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

    public final boolean B() {
        if (J2(true)) {
            return true;
        }
        TLRPC.Document I0 = I0();
        if (I0 != null && !(I0 instanceof TLRPC.TL_documentEncrypted)) {
            if (hqa.w0) {
                return true;
            }
            for (int i = 0; i < I0.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    return documentAttribute.supports_streaming;
                }
            }
            if (hqa.x0 && "video/x-matroska".equals(I0.mime_type)) {
                return true;
            }
        }
        return false;
    }

    public final int B0() {
        if (Y2() && !Y3()) {
            if (X2() || Z2()) {
                return bm.M(3.0f);
            }
            return 0;
        }
        return 0;
    }

    public final boolean B2() {
        TLRPC.TL_messageReactions tL_messageReactions = this.k.reactions;
        if (tL_messageReactions != null && !tL_messageReactions.results.isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean B4() {
        TLRPC.Message message = this.k;
        if (message != null) {
            TLRPC.MessageAction messageAction = message.action;
            if ((messageAction instanceof TLRPC.TL_messageActionStarGift) || (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean B5() {
        long E0 = E0(this.k);
        int i = this.K1;
        if (bf2.o0(i, E0) && d1() != znc.h(i).e() && !Y3()) {
            return true;
        }
        return false;
    }

    public final boolean C() {
        if (this.k != null && !this.Q2 && !this.M2 && d5()) {
            TLRPC.Message message = this.k;
            if (message.voiceTranscriptionFinal && !TextUtils.isEmpty(message.voiceTranscription)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final String C1(boolean z) {
        TLRPC.Document L0 = L0();
        if (L0 != null) {
            for (int i = 0; i < L0.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = L0.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    if (documentAttribute.voice) {
                        if (!z) {
                            return null;
                        }
                        return wi6.s(this.k.date, true);
                    }
                    String str = documentAttribute.title;
                    if (str != null && str.length() != 0) {
                        return str;
                    }
                    String D = uf4.D(L0);
                    if (TextUtils.isEmpty(D) && z) {
                        return wi6.M0(2131753885, null);
                    }
                    return D;
                } else if ((documentAttribute instanceof TLRPC.TL_documentAttributeVideo) && documentAttribute.round_message) {
                    boolean k4 = k4(this.k);
                    TLRPC.Message message = this.k;
                    if (k4) {
                        StringBuilder sb = new StringBuilder("/");
                        String N1 = N1(message);
                        if (N1 == null) {
                            ac9 c = bc9.f(this.K1).c(M1(this.k));
                            if (c != null) {
                                N1 = c.b;
                            } else {
                                N1 = "";
                            }
                        }
                        sb.append(N1);
                        return wi6.a0(null, null, 2131752701, sb.toString());
                    }
                    return wi6.s(message.date, true);
                }
            }
            String D2 = uf4.D(L0);
            if (!TextUtils.isEmpty(D2)) {
                return D2;
            }
        }
        return wi6.M0(2131753885, null);
    }

    public final boolean C2() {
        TLRPC.MessageReplies messageReplies = this.k.replies;
        if (messageReplies != null && messageReplies.replies > 0) {
            return true;
        }
        return false;
    }

    public final boolean C4() {
        int i = this.D;
        if (i != 1000) {
            if (i != 13) {
                return false;
            }
            return true;
        }
        TLRPC.Document L0 = L0();
        if (!D4(L0) && !X4(L0)) {
            return false;
        }
        return true;
    }

    public final boolean D() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia r1 = r1(this.k);
        if (!(r1 instanceof TLRPC.TL_messageMediaPoll)) {
            return false;
        }
        return E((TLRPC.TL_messageMediaPoll) r1);
    }

    public final long D0() {
        return E0(this.k);
    }

    public final Long D1() {
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.MessageReactor> arrayList;
        TLRPC.Message message = this.k;
        if (message == null || (tL_messageReactions = message.reactions) == null || (arrayList = tL_messageReactions.top_reactors) == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.MessageReactor messageReactor = arrayList.get(i);
            i++;
            TLRPC.MessageReactor messageReactor2 = messageReactor;
            if (messageReactor2 != null && messageReactor2.my) {
                if (messageReactor2.anonymous) {
                    return 2666000L;
                }
                TLRPC.Peer peer = messageReactor2.peer_id;
                if (peer != null) {
                    return Long.valueOf(qi3.n(peer));
                }
            }
        }
        return null;
    }

    public final boolean D2() {
        TLRPC.MessageMedia messageMedia = this.k.media;
        if (messageMedia == null || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || messageMedia.extended_media.isEmpty() || !(this.k.media.extended_media.get(0) instanceof TLRPC.TL_messageExtendedMedia)) {
            return false;
        }
        return true;
    }

    public final te7 D5() {
        TLRPC.Message message;
        fc7 fc7Var = this.C;
        if (fc7Var != null && (message = fc7Var.k) != null) {
            TLRPC.SuggestedPost suggestedPost = message.suggested_post;
            if (suggestedPost != null) {
                return te7.b(suggestedPost);
            }
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                TLRPC.TL_messageActionSuggestedPostApproval tL_messageActionSuggestedPostApproval = (TLRPC.TL_messageActionSuggestedPostApproval) messageAction;
                return new te7(ik.m(tL_messageActionSuggestedPostApproval.price), tL_messageActionSuggestedPostApproval.schedule_date);
            }
        }
        return null;
    }

    public final int E1() {
        int i;
        int M;
        int i2;
        if (this.t1 && (i2 = this.e2) > 0) {
            return i2;
        }
        if (bm.S1()) {
            if (this.D == 36) {
                Point point = bm.q;
                i = point.x;
                if (!bm.E) {
                    if (!bm.R1() || i > point.y) {
                        M = bm.o1(i, 0, 0);
                    } else {
                        return i;
                    }
                } else {
                    return i;
                }
            } else {
                return bm.S0();
            }
        } else {
            Point point2 = bm.q;
            i = point2.x;
            if (i > point2.y) {
                M = bm.M(50.0f);
            } else {
                return i;
            }
        }
        return i - M;
    }

    public final boolean E3() {
        if (this.D == 26) {
            return true;
        }
        return false;
    }

    public final boolean F() {
        int i;
        if (this.k.action == null) {
            if (!C2()) {
                fc7 fc7Var = this.C;
                if (fc7Var == null || fc7Var.k.replies == null) {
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
        if (!d3()) {
            return null;
        }
        TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) r1(this.k);
        if (TextUtils.isEmpty(tL_messageMediaDice.emoticon)) {
            return "🎲";
        }
        return tL_messageMediaDice.emoticon.replace("️", "");
    }

    public final boolean F2() {
        int i;
        if (g1() != 0) {
            ArrayList arrayList = this.p0;
            if ((arrayList != null && !arrayList.isEmpty()) || (i = this.D) == 3 || i == 1 || S3() || e3()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean F3() {
        if (!E3() && !G3()) {
            return false;
        }
        return true;
    }

    public final int G0() {
        if (r1(this.k) instanceof TLRPC.TL_messageMediaDice) {
            return ((TLRPC.TL_messageMediaDice) r1(this.k)).value;
        }
        return -1;
    }

    public final boolean G2() {
        int i;
        if (g1() != 0) {
            ArrayList arrayList = this.p0;
            if ((arrayList != null && !arrayList.isEmpty()) || (i = this.D) == 3 || i == 1 || i == 14 || i == 9) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean G3() {
        if (this.D == 28) {
            return true;
        }
        return false;
    }

    public final boolean G4() {
        if (this.l != null) {
            return true;
        }
        return false;
    }

    public final void H() {
        bn[] bnVarArr;
        int i;
        this.n = null;
        this.o = null;
        if (this.P1 == 1 && !(r1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && !(r1(this.k) instanceof TLRPC.TL_messageMediaInvoice) && ((r1(this.k) instanceof TLRPC.TL_messageMediaEmpty) || r1(this.k) == null)) {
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
                    if (TextUtils.isEmpty(this.u) || l04.k.contains(str.toString())) {
                        this.n = uz6.e0(i2).W(str);
                    }
                } else if (this.k.entities.size() == 1 && (this.k.entities.get(0) instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                    try {
                        Long valueOf = Long.valueOf(((TLRPC.TL_messageEntityCustomEmoji) this.k.entities.get(0)).document_id);
                        this.o = valueOf;
                        TLRPC.Document e = qm.e(i2, valueOf.longValue());
                        this.n = e;
                        if (e == null) {
                            CharSequence charSequence2 = this.v;
                            if ((charSequence2 instanceof Spanned) && (bnVarArr = (bn[]) ((Spanned) charSequence2).getSpans(0, charSequence2.length(), bn.class)) != null && bnVarArr.length == 1) {
                                this.n = bnVarArr[0].document;
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        if (this.n == null && this.o == null) {
            o0(null);
        } else if (C4()) {
            this.D = 13;
        } else if (P2()) {
            this.D = 15;
        } else {
            this.D = 1000;
        }
    }

    public org.telegram.tgnet.tl.TL_iv.RichMessage H0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc7.H0():org.telegram.tgnet.tl.TL_iv$RichMessage");
    }

    public final long H1() {
        if (this.D != 17) {
            return 0L;
        }
        TLRPC.MessageMedia r1 = r1(this.k);
        if (!(r1 instanceof TLRPC.TL_messageMediaPoll)) {
            return 0L;
        }
        return ((TLRPC.TL_messageMediaPoll) r1).poll.id;
    }

    public final boolean H2() {
        fc7 fc7Var;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.Message message = this.k;
        if ((message == null || (messageReplyHeader = message.reply_to) == null || !messageReplyHeader.forum_topic || messageReplyHeader.reply_to_msg_id != messageReplyHeader.reply_to_top_id) && (fc7Var = this.C) != null) {
            TLRPC.Message message2 = fc7Var.k;
            if (!(message2 instanceof TLRPC.TL_messageEmpty)) {
                TLRPC.MessageAction messageAction = message2.action;
                if (!(messageAction instanceof TLRPC.TL_messageActionHistoryClear) && !(messageAction instanceof TLRPC.TL_messageActionTopicCreate)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean H3() {
        if (y4() && !pk7.u1(this.K1).j5()) {
            return true;
        }
        return false;
    }

    public final boolean H4() {
        TLRPC.Message message = this.k;
        if (message != null && (message.media instanceof TLRPC.TL_messageMediaStory)) {
            return true;
        }
        return false;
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
        if (valueOf != null && valueOf.intValue() >= 1 && this.k != null && !z2()) {
            CharSequence charSequence = this.v;
            py3[] py3VarArr = (py3[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), py3.class);
            CharSequence charSequence2 = this.v;
            bn[] bnVarArr = (bn[]) ((Spannable) charSequence2).getSpans(0, charSequence2.length(), bn.class);
            int intValue = valueOf.intValue();
            if (py3VarArr == null) {
                length = 0;
            } else {
                length = py3VarArr.length;
            }
            if (bnVarArr == null) {
                length2 = 0;
            } else {
                length2 = bnVarArr.length;
            }
            this.P1 = Math.max(intValue, length + length2);
            if (bnVarArr == null) {
                length3 = 0;
            } else {
                length3 = bnVarArr.length;
            }
            this.R1 = length3;
            this.Q1 = 0;
            if (bnVarArr != null) {
                for (bn bnVar : bnVarArr) {
                    if (!bnVar.standard) {
                        this.Q1++;
                    }
                }
            }
            int i2 = this.P1;
            if (py3VarArr == null) {
                length4 = 0;
            } else {
                length4 = py3VarArr.length;
            }
            int i3 = i2 - length4;
            if (bnVarArr == null) {
                length5 = 0;
            } else {
                length5 = bnVarArr.length;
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
                        TextPaint[] textPaintArr = p0c.s2;
                        if (z2) {
                            textPaint = textPaintArr[0];
                        } else {
                            textPaint = textPaintArr[2];
                        }
                        i5 = 1;
                        break;
                    case 3:
                        TextPaint[] textPaintArr2 = p0c.s2;
                        if (z2) {
                            textPaint = textPaintArr2[1];
                        } else {
                            textPaint = textPaintArr2[3];
                        }
                        i5 = 1;
                        break;
                    case 4:
                        TextPaint[] textPaintArr3 = p0c.s2;
                        if (z2) {
                            textPaint = textPaintArr3[2];
                        } else {
                            textPaint = textPaintArr3[4];
                        }
                        i5 = 1;
                        break;
                    case 5:
                        TextPaint[] textPaintArr4 = p0c.s2;
                        if (z2) {
                            textPaint = textPaintArr4[3];
                            break;
                        } else {
                            textPaint = textPaintArr4[5];
                            break;
                        }
                    case 6:
                        TextPaint[] textPaintArr5 = p0c.s2;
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
                        textPaint = p0c.s2[5];
                        i5 = i;
                        break;
                }
                int textSize = (int) (textPaint.getTextSize() + bm.M(4.0f));
                if (py3VarArr != null && py3VarArr.length > 0) {
                    for (py3 py3Var : py3VarArr) {
                        py3Var.a = textPaint.getFontMetricsInt();
                        py3Var.c = textSize;
                    }
                }
                if (bnVarArr != null && bnVarArr.length > 0) {
                    for (int i6 = 0; i6 < bnVarArr.length; i6++) {
                        bnVarArr[i6].replaceFontMetrics(textPaint.getFontMetricsInt(), textSize, i5);
                        bnVarArr[i6].full = true;
                    }
                    return;
                }
                return;
            } else if (bnVarArr != null && bnVarArr.length > 0) {
                for (int i7 = 0; i7 < bnVarArr.length; i7++) {
                    bnVarArr[i7].replaceFontMetrics(p0c.i2.getFontMetricsInt(), (int) (p0c.i2.getTextSize() + bm.M(4.0f)), -1);
                    bnVarArr[i7].full = false;
                }
                return;
            } else {
                return;
            }
        }
        CharSequence charSequence3 = this.v;
        bn[] bnVarArr2 = (bn[]) ((Spannable) charSequence3).getSpans(0, charSequence3.length(), bn.class);
        if (bnVarArr2 != null && bnVarArr2.length > 0) {
            this.R1 = bnVarArr2.length;
            for (int i8 = 0; i8 < bnVarArr2.length; i8++) {
                bnVarArr2[i8].replaceFontMetrics(p0c.i2.getFontMetricsInt(), (int) (p0c.i2.getTextSize() + bm.M(4.0f)), -1);
                bnVarArr2[i8].full = false;
            }
            return;
        }
        this.R1 = 0;
    }

    public final TLRPC.Document I0() {
        btc btcVar;
        TLRPC.Document document = this.n;
        if (document != null) {
            return document;
        }
        if (J2(true) && (btcVar = this.n3) != null) {
            return btcVar.g;
        }
        return J0(this.k);
    }

    public final boolean I2() {
        return J2(true);
    }

    public final boolean I3() {
        TLRPC.MessageFwdHeader messageFwdHeader = this.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.imported) {
            return true;
        }
        return false;
    }

    public final boolean I4() {
        if (this.D == 24 && !q3()) {
            return true;
        }
        return false;
    }

    public final boolean I5() {
        if (!c5() && I0() != null && rx9.i.contains(I0().mime_type) && I0().size < (pk7.u1(this.K1).n4.g1.f() << 1)) {
            for (int i = 0; i < I0().attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = I0().attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && documentAttribute.duration < 5.0d) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean J() {
        CharSequence charSequence;
        TLRPC.User user;
        TextPaint textPaint;
        int[] iArr;
        int E1;
        float f;
        int M;
        int i = this.D;
        if ((i == 0 || i == 19 || i == 36) && this.k.peer_id != null && (charSequence = this.v) != null && (charSequence.length() != 0 || this.Z1)) {
            if (this.S1) {
                if (bm.S1() && this.T != 0) {
                    E1 = bm.M(530.0f);
                } else {
                    E1 = E1();
                }
                TextPaint textPaint2 = p0c.i2;
                if (textPaint2 != null) {
                    f = textPaint2.getTextSize();
                } else {
                    f = 0.0f;
                }
                if (this.D == 36) {
                    M = 0;
                } else {
                    M = bm.M(52.0f);
                }
                if (Math.abs(this.T1 - E1) > M || this.U1 != bm.p || this.X1 != f || this.V1 != Y2() || this.W1 != A0()) {
                    this.S1 = false;
                }
            }
            if (!this.S1) {
                this.S1 = true;
                if (z3()) {
                    user = pk7.u1(this.K1).Z1(Long.valueOf(this.k.from_id.user_id));
                } else {
                    user = null;
                }
                if (r1(this.k) instanceof TLRPC.TL_messageMediaGame) {
                    textPaint = p0c.r2;
                } else {
                    textPaint = p0c.i2;
                }
                if (i()) {
                    iArr = new int[1];
                } else {
                    iArr = null;
                }
                CharSequence m = sy3.m(this.v, textPaint.getFontMetricsInt(), false, iArr, 0);
                this.v = m;
                Spannable L5 = L5(m, textPaint.getFontMetricsInt());
                this.v = L5;
                if (iArr != null && iArr[0] > 1) {
                    O5(L5, iArr);
                }
                I(iArr);
                H();
                X5();
                o0(user);
                if (this.z != null) {
                    this.z = null;
                    l0();
                }
                return true;
            }
        }
        return false;
    }

    public final boolean J2(boolean z) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.MessageMedia messageMedia2;
        ArrayList X;
        if (this.k3 == null) {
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
                        int i2 = ctc.n0;
                        X = new ArrayList();
                    } else {
                        X = ctc.X(i, messageMedia2.document, messageMedia2.alt_documents, 0, z);
                    }
                    this.l3 = X;
                    if (X.size() > 1) {
                        z2 = true;
                    }
                    this.k3 = Boolean.valueOf(z2);
                    this.n3 = ctc.a0(this.l3);
                    this.o3 = ctc.b0(this.l3);
                    this.p3 = ctc.O(this.l3);
                } else {
                    this.k3 = Boolean.FALSE;
                    return false;
                }
            } catch (Exception e) {
                zf4.g(e, true);
                this.k3 = Boolean.FALSE;
            }
        }
        return this.k3.booleanValue();
    }

    public final boolean J3() {
        return r1(this.k) instanceof TLRPC.TL_messageMediaInvoice;
    }

    public final boolean J4() {
        if (this.g) {
            return true;
        }
        Boolean bool = this.h;
        if (bool != null) {
            return bool.booleanValue();
        }
        TLRPC.Peer peer = this.k.peer_id;
        if (peer != null) {
            long j = peer.channel_id;
            if (j != 0) {
                TLRPC.Chat x0 = x0(null, null, j);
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

    public final void K() {
        L(true);
    }

    public float K1() {
        return 0.0f;
    }

    public final boolean K2() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia r1 = r1(this.k);
        if (!(r1 instanceof TLRPC.TL_messageMediaPoll)) {
            return false;
        }
        return e5((TLRPC.TL_messageMediaPoll) r1);
    }

    public final boolean K3() {
        TLRPC.WebPage webPage;
        String str = null;
        if (!this.G0 && !this.O2 && (r1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && (r1(this.k).webpage instanceof TLRPC.TL_webPage)) {
            webPage = r1(this.k).webpage;
        } else {
            webPage = null;
        }
        if (webPage != null) {
            str = webPage.type;
        }
        if (webPage == null || !TextUtils.isEmpty(webPage.description) || !TextUtils.isEmpty(webPage.title)) {
            if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && !"telegram_bot".equals(str) && !"telegram_botinvite".equals(str) && !"telegram_user".equals(str) && !"telegram_channel".equals(str) && !"telegram_megagroup".equals(str) && !"telegram_voicechat".equals(str) && !"telegram_videochat".equals(str) && !"telegram_livestream".equals(str) && !"telegram_channel_boost".equals(str) && !"telegram_group_boost".equals(str) && !"telegram_chat".equals(str)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final void L(boolean z) {
        int i;
        btc btcVar;
        File P;
        boolean z2;
        this.y0 = false;
        this.z0 = false;
        int i2 = this.D;
        int i3 = this.K1;
        if (i2 == 20) {
            TLRPC.TL_messageExtendedMediaPreview tL_messageExtendedMediaPreview = (TLRPC.TL_messageExtendedMediaPreview) this.k.media.extended_media.get(0);
            if (tL_messageExtendedMediaPreview.thumb != null) {
                uf4.I(i3);
                File M = uf4.M(tL_messageExtendedMediaPreview.thumb, null, z, true);
                if (!this.z0) {
                    if (!gg4.e(M) && !(tL_messageExtendedMediaPreview.thumb instanceof TLRPC.TL_photoStrippedSize)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    this.z0 = z2;
                }
            }
        } else if (i2 == 1 && uf4.y(this.p0, bm.b1(true), false, null, false) != null) {
            uf4.I(i3);
            File P2 = uf4.P(this.k, false, z);
            if (y5()) {
                this.z0 = gg4.e(new File(P2.getAbsolutePath() + ".enc"));
            }
            if (!this.z0) {
                this.z0 = gg4.e(P2);
            }
        }
        if ((!this.z0 && this.D == 8) || (i = this.D) == 3 || i == 9 || i == 2 || i == 14 || i == 5) {
            String str = this.k.attachPath;
            if (str != null && str.length() > 0) {
                this.y0 = gg4.e(new File(this.k.attachPath));
            }
            if (!this.y0) {
                if (this.D == 3 && y5() && N3() && L0() != null) {
                    uf4.I(i3);
                    P = uf4.M(L0(), null, true, z);
                } else {
                    uf4.I(i3);
                    P = uf4.P(this.k, false, z);
                }
                if ((this.D == 3 && y5()) || c5() || p4()) {
                    this.z0 = gg4.e(new File(P.getAbsolutePath() + ".enc"));
                }
                if (!this.z0) {
                    this.z0 = gg4.e(P);
                }
            }
        }
        if (!this.z0) {
            TLRPC.Document L0 = L0();
            if (L0 != null) {
                if ((r1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && r1(this.k).webpage != null && "telegram_background".equals(r1(this.k).webpage.type)) {
                    uf4.I(i3);
                    this.z0 = gg4.e(uf4.M(L0, null, true, z));
                } else {
                    uf4.I(i3);
                    this.z0 = gg4.e(uf4.M(L0, null, false, z));
                }
            } else {
                int i4 = this.D;
                if (i4 == 0) {
                    TLRPC.PhotoSize y = uf4.y(this.p0, bm.b1(false), false, null, false);
                    if (y != null) {
                        uf4.I(i3);
                        this.z0 = gg4.e(uf4.M(y, null, true, z));
                    } else {
                        return;
                    }
                } else if (i4 == 11) {
                    TLRPC.Photo photo = this.k.action.photo;
                    if (photo != null && !photo.video_sizes.isEmpty()) {
                        uf4.I(i3);
                        this.z0 = gg4.e(uf4.M(photo.video_sizes.get(0), null, true, z));
                    } else {
                        return;
                    }
                }
            }
        }
        q6(z);
        if (!this.z0 && Boolean.TRUE.equals(this.k3) && (btcVar = this.n3) != null) {
            this.z0 = btcVar.b();
        }
    }

    public final TLRPC.Document L0() {
        TLRPC.Document document = this.n;
        if (document != null) {
            return document;
        }
        return J0(this.k);
    }

    public final boolean L2() {
        if (M2() && N2(I0())) {
            return true;
        }
        return false;
    }

    public final boolean L3(long j) {
        TLRPC.MessageReplies messageReplies = this.k.replies;
        if (messageReplies != null) {
            if (j == 0 || messageReplies.channel_id == j) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final Spannable L5(CharSequence charSequence, Paint.FontMetricsInt fontMetricsInt) {
        return M5(charSequence, S0(), fontMetricsInt, false);
    }

    public final String M0() {
        return uf4.D(L0());
    }

    public final boolean M2() {
        if (this.n == null && this.o == null) {
            return false;
        }
        return true;
    }

    public final boolean M3() {
        return r1(this.k) instanceof TLRPC.TL_messageMediaGeoLive;
    }

    public final boolean M4() {
        if (this.D == 17 && (r1(this.k) instanceof TLRPC.TL_messageMediaToDo)) {
            return true;
        }
        return false;
    }

    public final boolean N3() {
        TLRPC.MessageMedia q1 = q1(this);
        if (q1 != null && q1.live_photo) {
            return true;
        }
        return false;
    }

    public final void O(fc7 fc7Var) {
        ArrayList arrayList;
        TLRPC.MessageMedia messageMedia;
        ArrayList<TLRPC.ReactionCount> arrayList2;
        TLRPC.TL_messageReactions tL_messageReactions;
        this.m1 = fc7Var.m1;
        TLRPC.Message message = this.k;
        message.premiumEffectWasPlayed = fc7Var.k.premiumEffectWasPlayed;
        this.R = fc7Var.R;
        this.Y1 = fc7Var.Y1;
        TLRPC.TL_messageReactions tL_messageReactions2 = message.reactions;
        int i = 0;
        if (tL_messageReactions2 != null && (arrayList2 = tL_messageReactions2.results) != null && !arrayList2.isEmpty() && (tL_messageReactions = fc7Var.k.reactions) != null && tL_messageReactions.results != null) {
            for (int i2 = 0; i2 < this.k.reactions.results.size(); i2++) {
                TLRPC.ReactionCount reactionCount = this.k.reactions.results.get(i2);
                for (int i3 = 0; i3 < fc7Var.k.reactions.results.size(); i3++) {
                    TLRPC.ReactionCount reactionCount2 = fc7Var.k.reactions.results.get(i3);
                    if (wf9.g(reactionCount.reaction, reactionCount2.reaction)) {
                        reactionCount.lastDrawnPosition = reactionCount2.lastDrawnPosition;
                    }
                }
            }
        }
        boolean z = fc7Var.N0;
        this.N0 = z;
        TLRPC.Message message2 = this.k;
        TLRPC.Message message3 = fc7Var.k;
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
                ((cc7) obj).y.clear();
            }
        }
    }

    public final TLRPC.MessagePeerReaction O1() {
        ArrayList<TLRPC.MessagePeerReaction> arrayList;
        TLRPC.TL_messageReactions tL_messageReactions = this.k.reactions;
        if (tL_messageReactions != null && (arrayList = tL_messageReactions.recent_reactions) != null && !arrayList.isEmpty()) {
            return this.k.reactions.recent_reactions.get(0);
        }
        return null;
    }

    public final boolean O2() {
        if (this.D == 19) {
            return true;
        }
        return false;
    }

    public final boolean O4() {
        if (C() && !this.k.voiceTranscriptionExpanded) {
            return true;
        }
        return false;
    }

    public final void O5(Spannable spannable, int[] iArr) {
        int length;
        boolean z;
        CharSequence charSequence;
        if (vu8.B(spannable)) {
            Object[] objArr = (py3[]) spannable.getSpans(0, spannable.length(), py3.class);
            bn[] bnVarArr = (bn[]) spannable.getSpans(0, spannable.length(), bn.class);
            if (objArr != null) {
                int length2 = iArr[0] - objArr.length;
                if (bnVarArr == null) {
                    length = 0;
                } else {
                    length = bnVarArr.length;
                }
                if (length2 - length <= 0) {
                    for (int i = 0; i < objArr.length; i++) {
                        String str = objArr[i].d;
                        if (sy3.b(str)) {
                            z = true;
                            charSequence = str.subSequence(0, str.length() - 2);
                        } else {
                            z = false;
                            charSequence = str;
                        }
                        TLRPC.Document W = uz6.e0(this.K1).W(charSequence);
                        if (W != null) {
                            int spanStart = spannable.getSpanStart(objArr[i]);
                            int spanEnd = spannable.getSpanEnd(objArr[i]);
                            spannable.removeSpan(objArr[i]);
                            bn bnVar = new bn(W, objArr[i].a);
                            bnVar.standard = true;
                            bnVar.invert = z;
                            spannable.setSpan(bnVar, spanStart, spanEnd, 33);
                        }
                    }
                }
            }
        }
    }

    public final void P(int i, TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent, ArrayList arrayList, HashMap hashMap, boolean z) {
        String str = this.W;
        if (((ArrayList) hashMap.get(str)) == null) {
            hashMap.put(str, new ArrayList());
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = wi6.u(tL_channelAdminLogEvent.date, false);
            tL_message.id = 0;
            tL_message.date = tL_channelAdminLogEvent.date;
            fc7 fc7Var = new fc7(i, tL_message, false, false);
            fc7Var.D = 10;
            fc7Var.U = ac2.b;
            fc7Var.l0 = true;
            if (z) {
                arrayList.add(0, fc7Var);
            } else {
                arrayList.add(fc7Var);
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
        if (L0 == null && this.D == 23 && (storyItem = r1(this.k).storyItem) != null && (messageMedia = storyItem.media) != null) {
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
            TLRPC.DocumentAttribute documentAttribute = L0.attributes.get(i2);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                double d2 = documentAttribute.duration;
                this.k0 = d2;
                return d2;
            } else if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                double d3 = documentAttribute.duration;
                this.k0 = d3;
                return d3;
            }
        }
        return this.j0;
    }

    public final int P1() {
        TLRPC.Message message = this.k;
        int i = message.realId;
        if (i != 0) {
            return i;
        }
        return message.id;
    }

    public final boolean P2() {
        int i = this.D;
        boolean z = false;
        if (i != 1000) {
            if (i != 15) {
                return false;
            }
            return true;
        }
        boolean B = qi3.B(E0(this.k));
        if (B && this.k.stickerVerified != 1) {
            return false;
        }
        if (this.o != null && this.n == null) {
            return true;
        }
        TLRPC.Document L0 = L0();
        if (this.n != null || !B || X3()) {
            z = true;
        }
        return Q2(L0, z);
    }

    public final boolean P3() {
        return Q3(this.k, true);
    }

    public final boolean P4() {
        TLRPC.Message message = this.k;
        if (message != null && message.unread) {
            return true;
        }
        return false;
    }

    public final void Q(boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc7.Q(boolean):void");
    }

    public final TLRPC.TL_availableEffect Q0() {
        TLRPC.Message message = this.k;
        if (message != null && (message.flags2 & 4) != 0) {
            return pk7.u1(this.K1).Z0(this.k.effect);
        }
        return null;
    }

    public final int Q1() {
        TLRPC.MessageReplies messageReplies = this.k.replies;
        if (messageReplies != null) {
            return messageReplies.replies;
        }
        return 0;
    }

    public final boolean Q4() {
        return r1(this.k) instanceof TLRPC.TL_messageMediaUnsupported;
    }

    public final CharSequence Q5(String str, ArrayList arrayList, AbstractMap abstractMap, kp6 kp6Var) {
        TLRPC.User user;
        if (TextUtils.indexOf(str, "un2") >= 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
            for (int i = 0; i < arrayList.size(); i++) {
                if (abstractMap != null) {
                    user = (TLRPC.User) abstractMap.get(arrayList.get(i));
                } else if (kp6Var != null) {
                    user = (TLRPC.User) kp6Var.f(((Long) arrayList.get(i)).longValue());
                } else {
                    user = null;
                }
                if (user == null) {
                    user = pk7.u1(this.K1).Z1((Long) arrayList.get(i));
                }
                if (user != null) {
                    String r = moc.r(user);
                    int length = spannableStringBuilder.length();
                    if (spannableStringBuilder.length() != 0) {
                        spannableStringBuilder.append((CharSequence) ", ");
                    }
                    spannableStringBuilder.append((CharSequence) r);
                    spannableStringBuilder.setSpan(new dlc(String.valueOf(user.id)), length, r.length() + length, 33);
                }
            }
            return TextUtils.replace(str, new String[]{"un2"}, new CharSequence[]{spannableStringBuilder});
        }
        return str;
    }

    public final void R() {
        if (this.p0 != null) {
            if ((hqa.o() == 2 || v2()) && this.I1 == null) {
                try {
                    String str = "b";
                    if (q4()) {
                        str = "br";
                    }
                    int size = this.p0.size();
                    for (int i = 0; i < size; i++) {
                        TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.p0.get(i);
                        if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                            this.I1 = new BitmapDrawable(a.b.getResources(), fu5.B(str, photoSize.bytes));
                            return;
                        }
                    }
                } catch (Throwable th) {
                    zf4.g(th, true);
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
        TLRPC.MessageReplyHeader messageReplyHeader = this.k.reply_to;
        if (messageReplyHeader != null) {
            return messageReplyHeader.reply_to_msg_id;
        }
        return 0;
    }

    public final boolean R3() {
        TLRPC.Message message = this.k;
        if (message != null && r1(message) != null && !(r1(message) instanceof TLRPC.TL_messageMediaEmpty)) {
            return false;
        }
        return true;
    }

    public final boolean R4() {
        return V4(this.k);
    }

    public final void R5() {
        this.b0 = 0.0f;
        this.i0 = 0;
        this.g0 = 0.0f;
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

    public final CharSequence S1() {
        CharSequence charSequence;
        CharSequence charSequence2;
        boolean z;
        CharSequence F5;
        TLRPC.Message message = this.k;
        if (message == null) {
            return "";
        }
        TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
        int i = this.K1;
        if (messageReplyHeader == null) {
            boolean y = qi3.y(E0(message));
            TLRPC.Message message2 = this.k;
            if (y) {
                F5 = E5(i, E0(message2));
                charSequence2 = F5;
                charSequence = null;
            } else {
                charSequence = E5(i, E0(message2));
                charSequence2 = null;
            }
        } else {
            if (messageReplyHeader.reply_from != null) {
                TLRPC.Peer peer = messageReplyHeader.reply_to_peer_id;
                if (peer != null && qi3.n(peer) == E0(this.k)) {
                    z = false;
                } else {
                    z = true;
                }
                TLRPC.MessageFwdHeader messageFwdHeader = this.k.reply_to.reply_from;
                TLRPC.Peer peer2 = messageFwdHeader.from_id;
                if (peer2 != null) {
                    if (peer2 instanceof TLRPC.TL_peerUser) {
                        charSequence = F5(i, peer2, z);
                        charSequence2 = null;
                    } else {
                        F5 = F5(i, peer2, z);
                        charSequence2 = F5;
                        charSequence = null;
                    }
                } else {
                    TLRPC.Peer peer3 = messageFwdHeader.saved_from_peer;
                    if (peer3 != null) {
                        if (peer3 instanceof TLRPC.TL_peerUser) {
                            charSequence = F5(i, peer3, z);
                        } else {
                            F5 = F5(i, peer3, z);
                            charSequence2 = F5;
                            charSequence = null;
                        }
                    } else if (!TextUtils.isEmpty(messageFwdHeader.from_name)) {
                        if (z) {
                            charSequence = new SpannableStringBuilder(t6()).append((CharSequence) " ").append((CharSequence) this.k.reply_to.reply_from.from_name);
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
        TLRPC.Peer peer4 = this.k.reply_to.reply_to_peer_id;
        if (peer4 != null && qi3.n(peer4) != E0(this.k)) {
            TLRPC.Peer peer5 = this.k.reply_to.reply_to_peer_id;
            boolean z2 = peer5 instanceof TLRPC.TL_peerUser;
            if (z2) {
                charSequence = F5(i, peer5, true);
            } else {
                charSequence2 = F5(i, peer5, !z2);
            }
        }
        fc7 fc7Var = this.C;
        if (fc7Var != null) {
            if (qi3.y(fc7Var.V1())) {
                if (charSequence2 == null) {
                    charSequence2 = E5(i, this.C.V1());
                }
            } else if (charSequence == null) {
                charSequence = E5(i, this.C.V1());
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
            return wi6.M0(2131748448, null);
        }
    }

    public final boolean S2() {
        int i = this.D;
        if (i != 13 && i != 15 && i != 19) {
            return false;
        }
        return true;
    }

    public final boolean S3() {
        if (U3(this.k) && !V4(this.k) && !q4()) {
            return true;
        }
        return false;
    }

    public final boolean S4() {
        TLRPC.Photo photo;
        TLRPC.MessageAction messageAction = this.k.action;
        if (messageAction != null && (photo = messageAction.photo) != null && !photo.video_sizes.isEmpty()) {
            return true;
        }
        return false;
    }

    public final int T0() {
        if (m3(this.k)) {
            return T(this.k.id);
        }
        return 0;
    }

    public final long T1() {
        return U1(znc.h(this.K1).e(), this.k);
    }

    public final boolean T4() {
        TLRPC.MessageAction messageAction = this.k.action;
        if (!(messageAction instanceof TLRPC.TL_messageActionPhoneCall) || !messageAction.video) {
            if ((messageAction instanceof TLRPC.TL_messageActionConferenceCall) && messageAction.video) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean T5(vf9 vf9Var, boolean z) {
        qu2 qu2Var;
        TLRPC.Peer tL_peerUser;
        TLRPC.Peer tL_peerUser2;
        int i;
        TLRPC.TL_messageReactions tL_messageReactions;
        boolean z2;
        boolean z4;
        TLRPC.Message message = this.k;
        TLRPC.TL_messageReactions tL_messageReactions2 = message.reactions;
        int i2 = this.K1;
        if (tL_messageReactions2 == null) {
            message.reactions = new TLRPC.TL_messageReactions();
            TLRPC.Message message2 = this.k;
            TLRPC.TL_messageReactions tL_messageReactions3 = message2.reactions;
            if (E0(message2) == znc.h(i2).e()) {
                z2 = true;
            } else {
                z2 = false;
            }
            tL_messageReactions3.reactions_as_tags = z2;
            TLRPC.TL_messageReactions tL_messageReactions4 = this.k.reactions;
            if (!y3() && !z3()) {
                z4 = false;
            } else {
                z4 = true;
            }
            tL_messageReactions4.can_see_list = z4;
        }
        ArrayList arrayList = new ArrayList();
        TLRPC.ReactionCount reactionCount = null;
        int i3 = 0;
        for (int i4 = 0; i4 < this.k.reactions.results.size(); i4++) {
            TLRPC.ReactionCount reactionCount2 = this.k.reactions.results.get(i4);
            if (reactionCount2.chosen && !(reactionCount2.reaction instanceof TLRPC.TL_reactionPaid)) {
                arrayList.add(reactionCount2);
                int i5 = reactionCount2.chosen_order;
                if (i5 > i3) {
                    i3 = i5;
                }
            }
            TLRPC.Reaction reaction = this.k.reactions.results.get(i4).reaction;
            if (reaction instanceof TLRPC.TL_reactionEmoji) {
                String str = vf9Var.f;
                if (str != null) {
                    if (((TLRPC.TL_reactionEmoji) reaction).emoticon.equals(str)) {
                        reactionCount = this.k.reactions.results.get(i4);
                    }
                }
            }
            if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                long j = vf9Var.g;
                if (j != 0 && ((TLRPC.TL_reactionCustomEmoji) reaction).document_id == j) {
                    reactionCount = this.k.reactions.results.get(i4);
                }
            }
        }
        if (!arrayList.isEmpty() && arrayList.contains(reactionCount) && z) {
            return true;
        }
        pk7 u1 = pk7.u1(i2);
        boolean p = u1.getUserConfig().p();
        gs gsVar = u1.n4;
        if (p) {
            qu2Var = gsVar.C1;
        } else {
            qu2Var = gsVar.B1;
        }
        int f = qu2Var.f();
        if (!arrayList.isEmpty() && arrayList.contains(reactionCount)) {
            if (reactionCount != null) {
                reactionCount.chosen = false;
                int i6 = reactionCount.count - 1;
                reactionCount.count = i6;
                if (i6 <= 0) {
                    this.k.reactions.results.remove(reactionCount);
                }
            }
            if (this.k.reactions.can_see_list) {
                int i7 = 0;
                while (i7 < this.k.reactions.recent_reactions.size()) {
                    if (F1(this.k.reactions.recent_reactions.get(i7).peer_id) == znc.h(i2).e() && yf9.c(this.k.reactions.recent_reactions.get(i7).reaction, vf9Var)) {
                        this.k.reactions.recent_reactions.remove(i7);
                        i7--;
                    }
                    i7++;
                }
            }
            this.H = true;
            return false;
        }
        while (!arrayList.isEmpty() && arrayList.size() >= f) {
            int i8 = 0;
            for (int i9 = 1; i9 < arrayList.size(); i9++) {
                if (!(((TLRPC.ReactionCount) arrayList.get(i9)).reaction instanceof TLRPC.TL_reactionPaid) && ((TLRPC.ReactionCount) arrayList.get(i9)).chosen_order < ((TLRPC.ReactionCount) arrayList.get(i8)).chosen_order) {
                    i8 = i9;
                }
            }
            TLRPC.ReactionCount reactionCount3 = (TLRPC.ReactionCount) arrayList.get(i8);
            reactionCount3.chosen = false;
            int i10 = reactionCount3.count - 1;
            reactionCount3.count = i10;
            if (i10 <= 0) {
                this.k.reactions.results.remove(reactionCount3);
            }
            arrayList.remove(reactionCount3);
            if (this.k.reactions.can_see_list) {
                int i11 = 0;
                while (i11 < this.k.reactions.recent_reactions.size()) {
                    if (F1(this.k.reactions.recent_reactions.get(i11).peer_id) == znc.h(i2).e() && yf9.c(this.k.reactions.recent_reactions.get(i11).reaction, vf9Var)) {
                        this.k.reactions.recent_reactions.remove(i11);
                        i11--;
                    }
                    i11++;
                }
            }
        }
        if (reactionCount == null) {
            int O0 = pk7.u1(i2).O0(E0(this.k));
            TLRPC.Message message3 = this.k;
            if (message3 != null && (tL_messageReactions = message3.reactions) != null) {
                ArrayList<TLRPC.ReactionCount> arrayList2 = tL_messageReactions.results;
                int size = arrayList2.size();
                i = 0;
                int i12 = 0;
                while (i12 < size) {
                    TLRPC.ReactionCount reactionCount4 = arrayList2.get(i12);
                    i12++;
                    if (!(reactionCount4.reaction instanceof TLRPC.TL_reactionPaid)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (i + 1 > O0) {
                return false;
            }
            reactionCount = new TLRPC.TL_reactionCount();
            reactionCount.reaction = vf9Var.g();
            this.k.reactions.results.add(reactionCount);
        }
        reactionCount.chosen = true;
        reactionCount.count++;
        reactionCount.chosen_order = i3 + 1;
        TLRPC.Message message4 = this.k;
        if (message4.reactions.can_see_list || (message4.dialog_id > 0 && f > 1)) {
            TLRPC.TL_messagePeerReaction tL_messagePeerReaction = new TLRPC.TL_messagePeerReaction();
            TLRPC.Message message5 = this.k;
            if (message5.isThreadMessage && message5.fwd_from != null) {
                pk7 u12 = pk7.u1(i2);
                TLRPC.ChatFull N0 = u12.N0(-d1());
                if (N0 == null || (tL_peerUser2 = N0.default_send_as) == null) {
                    tL_peerUser2 = new TLRPC.TL_peerUser();
                    tL_peerUser2.user_id = znc.h(u12.getAccountInstance().a).n;
                }
                tL_messagePeerReaction.peer_id = tL_peerUser2;
            } else {
                pk7 u13 = pk7.u1(i2);
                TLRPC.ChatFull N02 = u13.N0(-E0(this.k));
                if (N02 == null || (tL_peerUser = N02.default_send_as) == null) {
                    tL_peerUser = new TLRPC.TL_peerUser();
                    tL_peerUser.user_id = znc.h(u13.getAccountInstance().a).n;
                }
                tL_messagePeerReaction.peer_id = tL_peerUser;
            }
            this.k.reactions.recent_reactions.add(0, tL_messagePeerReaction);
            if (vf9Var.f != null) {
                TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                tL_messagePeerReaction.reaction = tL_reactionEmoji;
                tL_reactionEmoji.emoticon = vf9Var.f;
            } else {
                TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji = new TLRPC.TL_reactionCustomEmoji();
                tL_messagePeerReaction.reaction = tL_reactionCustomEmoji;
                tL_reactionCustomEmoji.document_id = vf9Var.g;
            }
        }
        this.H = true;
        return true;
    }

    public final boolean U(fc7 fc7Var) {
        if (fc7Var == null || i1() != fc7Var.i1() || E0(this.k) != E0(fc7Var.k)) {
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

    public final void U5() {
        this.k.unread = false;
    }

    public final TLRPC.TL_factCheck V0() {
        TLRPC.TL_factCheck tL_factCheck;
        lb4 b = lb4.b(this.K1);
        LongSparseArray longSparseArray = b.c;
        LongSparseArray longSparseArray2 = b.b;
        TLRPC.Message message = this.k;
        if (message != null && (tL_factCheck = message.factcheck) != null) {
            if (!tL_factCheck.need_check) {
                if (longSparseArray2.get(tL_factCheck.hash) == null) {
                    TLRPC.TL_factCheck tL_factCheck2 = this.k.factcheck;
                    longSparseArray2.put(tL_factCheck2.hash, tL_factCheck2);
                    TLRPC.TL_factCheck tL_factCheck3 = this.k.factcheck;
                    int i = b.a;
                    if (tL_factCheck3 != null) {
                        en7 a0 = en7.a0(i);
                        a0.a.b(new z24(a0, tL_factCheck3, (byte) 11));
                        if (!b.f) {
                            b.f = true;
                            en7 a02 = en7.a0(i);
                            a02.a.b(new bl7(a02, (byte) 9));
                        }
                    }
                }
                return this.k.factcheck;
            }
            long E0 = E0(message);
            int i1 = i1();
            long j = this.k.factcheck.hash;
            kb4 kb4Var = new kb4(E0, i1, j);
            if (i1 < 0) {
                return null;
            }
            TLRPC.TL_factCheck tL_factCheck4 = (TLRPC.TL_factCheck) longSparseArray2.get(j);
            if (tL_factCheck4 != null) {
                this.k.factcheck = tL_factCheck4;
                return tL_factCheck4;
            } else if (b.d.contains(kb4Var)) {
                return this.k.factcheck;
            } else {
                HashMap hashMap = (HashMap) longSparseArray.get(E0);
                if (hashMap == null) {
                    hashMap = new HashMap();
                    longSparseArray.put(E0, hashMap);
                }
                if (!hashMap.containsKey(kb4Var)) {
                    hashMap.put(kb4Var, new rd(b, kb4Var, this, (byte) 17));
                    nz3 nz3Var = b.e;
                    bm.r(nz3Var);
                    bm.h3(nz3Var, 80L);
                }
                return this.k.factcheck;
            }
        }
        return null;
    }

    public final long V1() {
        TLRPC.Peer peer;
        TLRPC.Message message = this.k;
        TLRPC.MessageFwdHeader messageFwdHeader = message.fwd_from;
        if (messageFwdHeader != null && (peer = messageFwdHeader.saved_from_peer) != null) {
            long j = peer.user_id;
            if (j != 0) {
                TLRPC.Peer peer2 = messageFwdHeader.from_id;
                if (peer2 instanceof TLRPC.TL_peerUser) {
                    return peer2.user_id;
                }
                return j;
            } else if (peer.channel_id != 0) {
                if (t4()) {
                    TLRPC.Peer peer3 = this.k.fwd_from.from_id;
                    if (peer3 instanceof TLRPC.TL_peerUser) {
                        return peer3.user_id;
                    }
                }
                TLRPC.MessageFwdHeader messageFwdHeader2 = this.k.fwd_from;
                TLRPC.Peer peer4 = messageFwdHeader2.from_id;
                if (peer4 instanceof TLRPC.TL_peerChannel) {
                    return -peer4.channel_id;
                }
                if (peer4 instanceof TLRPC.TL_peerChat) {
                    return -peer4.chat_id;
                }
                return -messageFwdHeader2.saved_from_peer.channel_id;
            } else {
                long j2 = peer.chat_id;
                if (j2 != 0) {
                    TLRPC.Peer peer5 = messageFwdHeader.from_id;
                    if (peer5 instanceof TLRPC.TL_peerUser) {
                        return peer5.user_id;
                    }
                    if (peer5 instanceof TLRPC.TL_peerChannel) {
                        return -peer5.channel_id;
                    }
                    if (peer5 instanceof TLRPC.TL_peerChat) {
                        return -peer5.chat_id;
                    }
                    return -j2;
                }
            }
        } else {
            TLRPC.Peer peer6 = message.from_id;
            if (peer6 instanceof TLRPC.TL_peerUser) {
                return peer6.user_id;
            }
            if (peer6 instanceof TLRPC.TL_peerChannel) {
                return -peer6.channel_id;
            }
            if (peer6 instanceof TLRPC.TL_peerChat) {
                return -peer6.chat_id;
            }
            if (message.post) {
                return message.peer_id.channel_id;
            }
        }
        return 0L;
    }

    public final boolean V2() {
        TLRPC.User user;
        byte b = this.Y2;
        if (b == 0) {
            if (E0(this.k) > 0) {
                user = pk7.u1(this.K1).Z1(Long.valueOf(E0(this.k)));
            } else {
                user = null;
            }
            if (user != null && user.bot) {
                b = 2;
            } else {
                b = 1;
            }
            this.Y2 = b;
        }
        if (b == 2) {
            return true;
        }
        return false;
    }

    public final boolean V3() {
        if (r1(this.k) != null && W3(L0())) {
            return true;
        }
        return false;
    }

    public final void V5(long j) {
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.MessageReactor> arrayList;
        boolean z;
        TLRPC.Message message = this.k;
        if (message != null && (tL_messageReactions = message.reactions) != null && (arrayList = tL_messageReactions.top_reactors) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.MessageReactor messageReactor = arrayList.get(i);
                i++;
                TLRPC.MessageReactor messageReactor2 = messageReactor;
                if (messageReactor2 != null && messageReactor2.my) {
                    if (j == 2666000) {
                        z = true;
                    } else {
                        z = false;
                    }
                    messageReactor2.anonymous = z;
                    int i2 = messageReactor2.flags;
                    if (z) {
                        messageReactor2.flags = i2 & (-9);
                        messageReactor2.peer_id = null;
                    } else {
                        messageReactor2.flags = i2 | 8;
                        messageReactor2.peer_id = pk7.u1(this.K1).A1(j);
                    }
                }
            }
        }
    }

    public final String W0() {
        if (I0() != null) {
            return uf4.t(null, I0());
        }
        return X0(this.k);
    }

    public final long W1() {
        btc btcVar = this.n3;
        if (btcVar != null) {
            return btcVar.g.size;
        }
        btc btcVar2 = this.o3;
        if (btcVar2 != null) {
            return btcVar2.g.size;
        }
        btc btcVar3 = this.p3;
        if (btcVar3 != null) {
            return btcVar3.g.size;
        }
        return t1(r1(this.k));
    }

    public final boolean W2() {
        byte b = this.Z2;
        if (b == 0) {
            if (E0(this.k) < 0 && bf2.V(pk7.u1(this.K1).M0(Long.valueOf(-E0(this.k))))) {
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

    public final boolean W4() {
        if (I0() != null && Y4(I0())) {
            return true;
        }
        return false;
    }

    public final void W5(String str, boolean z) {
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
                r2(arrayList, split, true, z);
                return;
            }
            arrayList2.addAll(Arrays.asList(lowerCase2.split("[^\\p{L}#$]+")));
        }
        if (!TextUtils.isEmpty(this.k.message)) {
            String lowerCase3 = this.k.message.trim().toLowerCase();
            if (lowerCase3.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
                r2(arrayList, split, false, z);
                return;
            }
            arrayList2.addAll(Arrays.asList(lowerCase3.split("[^\\p{L}#$]+")));
        }
        if (I0() != null) {
            String lowerCase4 = uf4.D(I0()).toLowerCase();
            if (lowerCase4.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
            }
            arrayList2.addAll(Arrays.asList(lowerCase4.split("[^\\p{L}#$]+")));
        }
        if ((r1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && (r1(this.k).webpage instanceof TLRPC.TL_webPage)) {
            TLRPC.WebPage webPage = r1(this.k).webpage;
            String str3 = webPage.title;
            if (str3 == null) {
                str3 = webPage.site_name;
            }
            if (str3 != null) {
                String lowerCase5 = str3.toLowerCase();
                if (lowerCase5.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                    arrayList.add(lowerCase);
                }
                arrayList2.addAll(Arrays.asList(lowerCase5.split("[^\\p{L}#$]+")));
            }
        }
        String A1 = A1(true);
        if (A1 != null) {
            String lowerCase6 = A1.toLowerCase();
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
        r2(arrayList, split, false, z);
    }

    public final long X1() {
        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome;
        TLRPC.MessageMedia r1 = r1(this.k);
        if (!(r1 instanceof TLRPC.TL_messageMediaDice) || (tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) r1).game_outcome) == null) {
            return 0L;
        }
        long j = tL_messages_emojiGameOutcome.ton_amount;
        if (j > 0) {
            return j;
        }
        return -tL_messages_emojiGameOutcome.stake_ton_amount;
    }

    public final boolean X2() {
        if (!W2()) {
            if (!V2() || Y3()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public boolean X3() {
        return this.k.out;
    }

    public final void X5() {
        int i;
        int i2;
        int i3 = this.D;
        this.D = 1000;
        this.S = (byte) 0;
        boolean A4 = A4();
        int i4 = this.K1;
        if (A4) {
            this.D = 0;
        } else {
            int i5 = 1;
            if (this.h1) {
                this.U = ac2.a;
                this.D = 27;
                this.i1 = pk7.u1(i4).a4.getBoolean("c" + E0(this.k) + "_rec", true);
            } else {
                TLRPC.Message message = this.k;
                if (!(message instanceof TLRPC.TL_message) && !(message instanceof TLRPC.TL_messageForwarded_old2)) {
                    TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = this.L1;
                    if (tL_channelAdminLogEvent != null) {
                        TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                        if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeWallpaper) {
                            TLRPC.TL_channelAdminLogEventActionChangeWallpaper tL_channelAdminLogEventActionChangeWallpaper = (TLRPC.TL_channelAdminLogEventActionChangeWallpaper) channelAdminLogEventAction;
                            this.U = ac2.b;
                            TLRPC.WallPaper wallPaper = tL_channelAdminLogEventActionChangeWallpaper.new_value;
                            if ((wallPaper instanceof TLRPC.TL_wallPaperNoFile) && wallPaper.id == 0 && wallPaper.settings == null) {
                                this.D = 10;
                            } else {
                                this.D = 22;
                                ArrayList arrayList = new ArrayList();
                                this.p0 = arrayList;
                                TLRPC.Document document = tL_channelAdminLogEventActionChangeWallpaper.new_value.document;
                                if (document != null) {
                                    arrayList.addAll(document.thumbs);
                                    this.n0 = tL_channelAdminLogEventActionChangeWallpaper.new_value.document;
                                }
                            }
                        }
                    }
                    if (message instanceof TLRPC.TL_messageService) {
                        TLRPC.MessageAction messageAction = message.action;
                        if (!(messageAction instanceof TLRPC.TL_messageActionChangeCreator) && !(messageAction instanceof TLRPC.TL_messageActionNewCreatorPending) && !(messageAction instanceof TLRPC.TL_messageActionManagedBotCreated)) {
                            if (messageAction instanceof TLRPC.TL_messageActionSetSameChatWallPaper) {
                                this.U = ac2.b;
                                this.D = 10;
                            } else if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
                                this.U = ac2.b;
                                this.D = 22;
                                TLRPC.TL_messageActionSetChatWallPaper tL_messageActionSetChatWallPaper = (TLRPC.TL_messageActionSetChatWallPaper) messageAction;
                                ArrayList arrayList2 = new ArrayList();
                                this.p0 = arrayList2;
                                TLRPC.Document document2 = tL_messageActionSetChatWallPaper.wallpaper.document;
                                if (document2 != null) {
                                    arrayList2.addAll(document2.thumbs);
                                    this.n0 = tL_messageActionSetChatWallPaper.wallpaper.document;
                                }
                            } else if (messageAction instanceof TLRPC.TL_messageActionSuggestProfilePhoto) {
                                this.U = ac2.b;
                                this.D = 21;
                                ArrayList arrayList3 = new ArrayList();
                                this.p0 = arrayList3;
                                arrayList3.addAll(this.k.action.photo.sizes);
                                this.n0 = this.k.action.photo;
                            } else if (messageAction instanceof TLRPC.TL_messageActionLoginUnknownLocation) {
                                this.D = 0;
                            } else {
                                boolean z = messageAction instanceof TLRPC.TL_messageActionGiftCode;
                                if (z && ((TLRPC.TL_messageActionGiftCode) messageAction).boost_peer != null) {
                                    this.U = ac2.b;
                                    this.D = 25;
                                } else if (!(messageAction instanceof TLRPC.TL_messageActionGiftPremium) && !z) {
                                    if (!(messageAction instanceof TLRPC.TL_messageActionGiftStars) && !(messageAction instanceof TLRPC.TL_messageActionStarGift) && !(messageAction instanceof TLRPC.TL_messageActionPrizeStars) && ((!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) || !((TLRPC.TL_messageActionStarGiftUnique) messageAction).refunded) && !(messageAction instanceof TLRPC.TL_messageActionGiftTon))) {
                                        if (!(messageAction instanceof TLRPC.TL_messageActionChatEditPhoto) && !(messageAction instanceof TLRPC.TL_messageActionUserUpdatedPhoto)) {
                                            if (messageAction instanceof TLRPC.TL_messageEncryptedAction) {
                                                TLRPC.DecryptedMessageAction decryptedMessageAction = messageAction.encryptedAction;
                                                if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) && !(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                                                    this.U = ac2.y;
                                                    this.D = -1;
                                                } else {
                                                    this.U = ac2.b;
                                                    this.D = 10;
                                                }
                                            } else if (messageAction instanceof TLRPC.TL_messageActionHistoryClear) {
                                                this.U = ac2.y;
                                                this.D = -1;
                                            } else if (!(messageAction instanceof TLRPC.TL_messageActionPhoneCall) && !(messageAction instanceof TLRPC.TL_messageActionConferenceCall)) {
                                                if ((messageAction instanceof TLRPC.TL_messageActionSetChatTheme) && (((TLRPC.TL_messageActionSetChatTheme) messageAction).theme instanceof TLRPC.TL_chatThemeUniqueGift)) {
                                                    this.D = 31;
                                                    this.U = ac2.b;
                                                } else if (t28.o(message)) {
                                                    this.D = 10;
                                                    this.U = ac2.b;
                                                } else {
                                                    TLRPC.MessageAction messageAction2 = this.k.action;
                                                    if (!(messageAction2 instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) && !(messageAction2 instanceof TLRPC.TL_messageActionStarGiftOnchainOffer)) {
                                                        if ((messageAction2 instanceof TLRPC.TL_messageActionChangeCommunity) && ((TLRPC.TL_messageActionChangeCommunity) messageAction2).community_id != 0) {
                                                            this.D = 37;
                                                            this.U = ac2.b;
                                                        } else if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftPurchaseOfferDeclined) {
                                                            this.D = 34;
                                                            this.U = ac2.b;
                                                        } else if (messageAction2 instanceof TLRPC.TL_messageActionSuggestBirthday) {
                                                            this.D = 32;
                                                            this.U = ac2.b;
                                                        } else if (messageAction2 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                                            this.D = 35;
                                                            this.U = ac2.b;
                                                        } else {
                                                            this.U = ac2.b;
                                                            this.D = 10;
                                                        }
                                                    } else {
                                                        this.D = 33;
                                                        this.U = ac2.b;
                                                    }
                                                }
                                            } else {
                                                this.D = 16;
                                            }
                                        } else {
                                            this.U = ac2.b;
                                            this.D = 11;
                                        }
                                    } else {
                                        this.U = ac2.b;
                                        this.D = 30;
                                    }
                                } else {
                                    this.U = ac2.b;
                                    this.D = 18;
                                }
                            }
                        } else {
                            this.U = ac2.b;
                            this.D = 10;
                        }
                    }
                } else if (r1(message) instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.U = ac2.s;
                    this.D = 38;
                } else if (this.G0) {
                    this.D = 0;
                } else {
                    TLRPC.Message message2 = this.k;
                    if (message2.rich_message == null && !(r1(message2) instanceof TLRPC.TL_messageMediaWidget)) {
                        if (this.n == null && this.o == null) {
                            TLRPC.Message message3 = this.k;
                            if (message3.media instanceof TLRPC.TL_messageMediaPaidMedia) {
                                this.D = 29;
                            } else if (Q3(message3, false) && !d3() && !A4() && this.P1 >= 1 && !this.O1 && this.k != null && !z2()) {
                                this.D = 19;
                            } else if (P3()) {
                                this.D = 0;
                                if (TextUtils.isEmpty(this.v) && this.T == 0) {
                                    this.v = "";
                                }
                            } else if (v2()) {
                                this.D = 20;
                            } else if (r1(this.k).ttl_seconds != 0 && ((r1(this.k).photo instanceof TLRPC.TL_photoEmpty) || (L0() instanceof TLRPC.TL_documentEmpty) || (((r1(this.k) instanceof TLRPC.TL_messageMediaDocument) && L0() == null) || this.I0))) {
                                this.U = ac2.b;
                                this.D = 10;
                            } else if (r1(this.k) instanceof TLRPC.TL_messageMediaGiveaway) {
                                this.D = 26;
                            } else if (r1(this.k) instanceof TLRPC.TL_messageMediaGiveawayResults) {
                                this.D = 28;
                            } else if (r1(this.k) instanceof TLRPC.TL_messageMediaDice) {
                                this.D = 15;
                                if (r1(this.k).document == null) {
                                    r1(this.k).document = new TLRPC.TL_document();
                                    r1(this.k).document.file_reference = new byte[0];
                                    r1(this.k).document.mime_type = "application/x-tgsdice";
                                    r1(this.k).document.dc_id = Integer.MIN_VALUE;
                                    r1(this.k).document.id = -2147483648L;
                                    TLRPC.TL_documentAttributeImageSize tL_documentAttributeImageSize = new TLRPC.TL_documentAttributeImageSize();
                                    tL_documentAttributeImageSize.w = 512;
                                    tL_documentAttributeImageSize.h = 512;
                                    r1(this.k).document.attributes.add(tL_documentAttributeImageSize);
                                }
                            } else {
                                boolean z2 = r1(this.k) instanceof TLRPC.TL_messageMediaPhoto;
                                TLRPC.Message message4 = this.k;
                                if (z2) {
                                    if (V4(message4)) {
                                        i5 = 3;
                                    }
                                    this.D = i5;
                                } else if (!(r1(message4) instanceof TLRPC.TL_messageMediaGeo) && !(r1(this.k) instanceof TLRPC.TL_messageMediaVenue) && !(r1(this.k) instanceof TLRPC.TL_messageMediaGeoLive)) {
                                    if (q4()) {
                                        this.D = 5;
                                    } else if (V4(this.k)) {
                                        this.D = 3;
                                    } else if (b5(this.k)) {
                                        this.D = 2;
                                    } else if (S3()) {
                                        this.D = 14;
                                    } else if (r1(this.k) instanceof TLRPC.TL_messageMediaContact) {
                                        this.D = 12;
                                    } else if (!(r1(this.k) instanceof TLRPC.TL_messageMediaPoll) && !(r1(this.k) instanceof TLRPC.TL_messageMediaToDo)) {
                                        if (r1(this.k) instanceof TLRPC.TL_messageMediaUnsupported) {
                                            this.D = 0;
                                        } else if (r1(this.k) instanceof TLRPC.TL_messageMediaDocument) {
                                            TLRPC.Document L0 = L0();
                                            if (L0 != null && L0.mime_type != null) {
                                                if (C3(L0, F2())) {
                                                    this.D = 8;
                                                } else if (C4()) {
                                                    this.D = 13;
                                                } else if (P2()) {
                                                    this.D = 15;
                                                } else {
                                                    this.D = 9;
                                                }
                                            } else {
                                                this.D = 9;
                                            }
                                        } else if (r1(this.k) instanceof TLRPC.TL_messageMediaGame) {
                                            this.D = 0;
                                        } else if (r1(this.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                            this.D = 0;
                                        } else if (r1(this.k) instanceof TLRPC.TL_messageMediaStory) {
                                            if (r1(this.k).via_mention) {
                                                i = 24;
                                            } else {
                                                i = 23;
                                            }
                                            this.D = i;
                                            if (i == 24) {
                                                this.U = ac2.b;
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
                        } else if (C4()) {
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
            n6(pk7.u1(i4).d, pk7.u1(i4).b, null, null);
            s0(false);
        }
    }

    public final String Y1() {
        TLRPC.Document L0 = L0();
        if (L0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = L0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeSticker) {
                    return documentAttribute2.alt;
                }
            }
            return null;
        }
        return null;
    }

    public final boolean Y2() {
        TLRPC.Message message;
        long E0;
        int i;
        byte b;
        if (!hqa.B0) {
            if (this.e3 == 0 && (message = this.k) != null && (E0(message)) != 0) {
                if (i > 0 && pk7.u1(this.K1).n4.G0.f.contains(Long.valueOf(E0))) {
                    b = 2;
                } else {
                    b = 1;
                }
                this.e3 = b;
            }
            if (this.e3 != 2 || hqa.E0) {
                return false;
            }
        }
        return true;
    }

    public boolean Y3() {
        boolean z = true;
        if (this.u1) {
            return true;
        }
        Boolean bool = this.d3;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (n5(this.k) && !l5()) {
            this.d3 = Boolean.FALSE;
            return false;
        }
        long e = znc.h(this.K1).e();
        if (!this.o2 && E0(this.k) != e) {
            TLRPC.Peer peer = this.k.peer_id;
            TLRPC.Chat chat = null;
            if (peer != null) {
                long j = peer.channel_id;
                if (j != 0) {
                    chat = x0(null, null, j);
                }
            }
            TLRPC.Message message = this.k;
            if (message.out) {
                TLRPC.Peer peer2 = message.from_id;
                if ((peer2 instanceof TLRPC.TL_peerUser) || ((peer2 instanceof TLRPC.TL_peerChannel) && !bf2.V(chat))) {
                    TLRPC.Message message2 = this.k;
                    if (!message2.post) {
                        TLRPC.MessageFwdHeader messageFwdHeader = message2.fwd_from;
                        if (messageFwdHeader == null) {
                            this.d3 = Boolean.TRUE;
                            return true;
                        }
                        TLRPC.Peer peer3 = messageFwdHeader.saved_from_peer;
                        if (peer3 != null && peer3.user_id != e) {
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
        TLRPC.MessageFwdHeader messageFwdHeader2 = this.k.fwd_from;
        if (messageFwdHeader2 != null) {
            TLRPC.Peer peer4 = messageFwdHeader2.from_id;
            if ((peer4 == null || peer4.user_id != e) && !messageFwdHeader2.saved_out) {
                z = false;
            }
            this.d3 = Boolean.valueOf(z);
            return z;
        }
        this.d3 = Boolean.TRUE;
        return true;
    }

    public final String Z0() {
        if (L0() != null) {
            return uf4.t(null, L0());
        }
        return X0(this.k);
    }

    public final String Z1() {
        TLRPC.Document I0 = I0();
        if (I0 == null) {
            return null;
        }
        for (int i = 0; i < I0.attributes.size(); i++) {
            TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i);
            if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) || (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji)) {
                String str = documentAttribute.alt;
                if (str != null && str.length() > 0) {
                    return documentAttribute.alt;
                }
                return null;
            }
        }
        return null;
    }

    public final boolean Z2() {
        byte b = this.a3;
        if (b == 0) {
            int i = this.K1;
            long E0 = E0(this.k);
            if (E0 > 0 && pk7.u1(i).n4.G0.f.contains(Long.valueOf(E0))) {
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

    public final boolean Z3() {
        TLRPC.Message message = this.k;
        if (message != null) {
            if (message.paid_suggested_post_stars || message.paid_suggested_post_ton) {
                int i = this.K1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                if (currentTime - this.k.date < pk7.u1(i).n4.h.g(TimeUnit.SECONDS)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean Z4() {
        return b5(this.k);
    }

    public final boolean Z5() {
        if (this.Y1) {
            if (this.D != 5 && !b5(this.k)) {
                if (!S2() || this.N1 == null) {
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

    public final Long a1() {
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        TLRPC.Message message = this.k;
        if (message == null || (messageFwdHeader = message.fwd_from) == null || (peer = messageFwdHeader.from_id) == null) {
            return null;
        }
        return Long.valueOf(qi3.n(peer));
    }

    public final TLRPC.WebPage a2() {
        if (!I4()) {
            return null;
        }
        TLRPC.TL_webPage tL_webPage = this.i3;
        if (tL_webPage != null) {
            return tL_webPage;
        }
        TLRPC.TL_webPage tL_webPage2 = new TLRPC.TL_webPage();
        tL_webPage2.type = "telegram_story";
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory = new TLRPC.TL_webPageAttributeStory();
        tL_webPageAttributeStory.id = this.k.media.id;
        tL_webPageAttributeStory.peer = pk7.u1(this.K1).A1(this.k.media.user_id);
        TL_stories.StoryItem storyItem = this.k.media.storyItem;
        if (storyItem != null) {
            tL_webPageAttributeStory.flags |= 1;
            tL_webPageAttributeStory.storyItem = storyItem;
        }
        tL_webPage2.attributes.add(tL_webPageAttributeStory);
        this.i3 = tL_webPage2;
        return tL_webPage2;
    }

    public final boolean a4() {
        return b4(this.k);
    }

    public final boolean a6() {
        if (this.k2) {
            return false;
        }
        return true;
    }

    public final TLObject b1() {
        Long a1 = a1();
        if (a1 == null) {
            return null;
        }
        return pk7.u1(this.K1).d2(a1.longValue());
    }

    public final boolean b3() {
        return this.k.media_unread;
    }

    public final boolean b6() {
        if (!A4()) {
            int i = this.D;
            if (i == 13 || i == 15 || i == 5 || i == 19 || q3()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean c(CharSequence charSequence, boolean z, boolean z2) {
        if (charSequence == null) {
            return false;
        }
        if (!this.G0 && !(r1(this.k) instanceof TLRPC.TL_messageMediaUnsupported)) {
            return b(charSequence, S0(), Y3(), true, z, z2, 0);
        }
        ArrayList arrayList = new ArrayList();
        TLRPC.TL_messageEntityItalic tL_messageEntityItalic = new TLRPC.TL_messageEntityItalic();
        tL_messageEntityItalic.offset = 0;
        tL_messageEntityItalic.length = charSequence.length();
        arrayList.add(tL_messageEntityItalic);
        return b(charSequence, arrayList, Y3(), true, z, z2, 0);
    }

    public final String c1() {
        TLRPC.MessageFwdHeader messageFwdHeader = this.k.fwd_from;
        if (messageFwdHeader != null) {
            TLRPC.Peer peer = messageFwdHeader.from_id;
            boolean z = peer instanceof TLRPC.TL_peerChannel;
            int i = this.K1;
            if (z) {
                TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(this.k.fwd_from.from_id.channel_id));
                if (M0 != null) {
                    return M0.title;
                }
                return null;
            } else if (peer instanceof TLRPC.TL_peerChat) {
                TLRPC.Chat M02 = pk7.u1(i).M0(Long.valueOf(this.k.fwd_from.from_id.chat_id));
                if (M02 != null) {
                    return M02.title;
                }
                return null;
            } else if (peer instanceof TLRPC.TL_peerUser) {
                TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(this.k.fwd_from.from_id.user_id));
                if (Z1 != null) {
                    return moc.r(Z1);
                }
                return null;
            } else {
                String str = messageFwdHeader.from_name;
                if (str != null) {
                    return str;
                }
                return null;
            }
        }
        return null;
    }

    public final long c2() {
        int i = this.K1;
        TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-E0(this.k)));
        return d2(i, this.k, q7e.b(q7e.b(q7e.b(0, 1, bf2.c0(M0)), 4, bf2.p0(M0)), 8, moc.w(pk7.u1(i).Z1(Long.valueOf(E0(this.k))))));
    }

    public final boolean c3() {
        TLRPC.Message message;
        TLRPC.MessageAction messageAction;
        TLRPC.UserFull a2;
        TLRPC.WallPaper wallPaper;
        if (!h5() || (message = this.k) == null || (messageAction = message.action) == null || messageAction.wallpaper == null || (a2 = pk7.u1(this.K1).a2(E0(this.k))) == null || (wallPaper = a2.wallpaper) == null || !a2.wallpaper_overridden || this.k.action.wallpaper.id != wallPaper.id) {
            return false;
        }
        return true;
    }

    public final boolean c4() {
        if (this.D == 17 && (r1(this.k) instanceof TLRPC.TL_messageMediaPoll)) {
            return true;
        }
        return false;
    }

    public final boolean c5() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        if (b5(this.k) && (message = this.k) != null && (messageMedia = message.media) != null && messageMedia.ttl_seconds == Integer.MAX_VALUE) {
            return true;
        }
        return false;
    }

    public final boolean c6() {
        return d6(this.k);
    }

    public final long d1() {
        return F1(this.k.from_id);
    }

    public final boolean d3() {
        return r1(this.k) instanceof TLRPC.TL_messageMediaDice;
    }

    public final boolean d5() {
        TLRPC.Message message = this.k;
        if (message != null) {
            if (b5(message) || (q4() && tfc.p(this))) {
                TLRPC.Message message2 = this.k;
                if (message2.voiceTranscriptionOpen && message2.voiceTranscription != null) {
                    if (message2.voiceTranscriptionFinal || tfc.o(this)) {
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

    public final boolean e3() {
        if (L0() != null && !V4(this.k) && !S3() && !b5(this.k) && !S2()) {
            return true;
        }
        return false;
    }

    public final boolean e6() {
        TLRPC.Message message = this.k;
        if (message != null && message.peer_id != null && !X3() && !A4() && pk7.u1(this.K1).P2(E0(this.k))) {
            return true;
        }
        return false;
    }

    public final void f(int i, long j, boolean z) {
        boolean z2;
        TLRPC.Message message = this.k;
        if (message.reactions == null) {
            message.reactions = new TLRPC.TL_messageReactions();
            TLRPC.Message message2 = this.k;
            TLRPC.TL_messageReactions tL_messageReactions = message2.reactions;
            boolean z4 = false;
            if (E0(message2) == znc.h(this.K1).e()) {
                z2 = true;
            } else {
                z2 = false;
            }
            tL_messageReactions.reactions_as_tags = z2;
            TLRPC.TL_messageReactions tL_messageReactions2 = this.k.reactions;
            if (y3() || z3()) {
                z4 = true;
            }
            tL_messageReactions2.can_see_list = z4;
        }
        g(this.K1, this.k.reactions, i, j, z);
    }

    public final TLObject f1() {
        TLRPC.Message message = this.k;
        if (message != null) {
            TLRPC.Peer peer = message.from_id;
            boolean z = peer instanceof TLRPC.TL_peerChannel_layer131;
            int i = this.K1;
            if (!z && !(peer instanceof TLRPC.TL_peerChannel)) {
                if (!(peer instanceof TLRPC.TL_peerUser_layer131) && !(peer instanceof TLRPC.TL_peerUser)) {
                    if ((peer instanceof TLRPC.TL_peerChat_layer131) || (peer instanceof TLRPC.TL_peerChat)) {
                        return pk7.u1(i).M0(Long.valueOf(this.k.from_id.chat_id));
                    }
                    return null;
                }
                return pk7.u1(i).Z1(Long.valueOf(this.k.from_id.user_id));
            }
            return pk7.u1(i).M0(Long.valueOf(this.k.from_id.channel_id));
        }
        return null;
    }

    public final boolean f4() {
        if (r1(this.k) != null && r1(this.k).nopremium) {
            return false;
        }
        return g4(I0());
    }

    public final boolean f5() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia r1 = r1(this.k);
        if (!(r1 instanceof TLRPC.TL_messageMediaPoll)) {
            return false;
        }
        return g5((TLRPC.TL_messageMediaPoll) r1);
    }

    public final long g1() {
        long j = this.d;
        if (j != 0) {
            return j;
        }
        return h1();
    }

    public final void g6() {
        TLRPC.Message message;
        if (!this.L2 && this.v != null && (message = this.k) != null && message.entities != null) {
            TLRPC.Peer peer = message.from_id;
            if (peer instanceof TLRPC.TL_peerUser) {
                long j = peer.user_id;
                if (j == 777000 || j == 489000) {
                    Pattern pattern = x3;
                    if (pattern == null) {
                        pattern = Pattern.compile("[\\d\\-]{5,8}");
                        x3 = pattern;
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
                        zf4.g(e, false);
                    }
                    this.L2 = true;
                }
            }
        }
    }

    public final Spannable h0(TLRPC.TodoItem todoItem) {
        CharSequence i0 = i0(todoItem.title, Y3());
        if (!(i0 instanceof Spannable)) {
            i0 = new SpannableStringBuilder(i0);
        }
        Spannable spannable = (Spannable) i0;
        spannable.setSpan(new clc("task?" + todoItem.id, 0), 0, i0.length(), 33);
        return spannable;
    }

    public final long h1() {
        long j = this.e;
        if (j != 0) {
            return j;
        }
        return this.k.grouped_id;
    }

    public final TLRPC.User h2(AbstractMap abstractMap, kp6 kp6Var, long j) {
        TLRPC.User user;
        if (abstractMap != null) {
            user = (TLRPC.User) abstractMap.get(Long.valueOf(j));
        } else if (kp6Var != null) {
            user = (TLRPC.User) kp6Var.f(j);
        } else {
            user = null;
        }
        if (user == null) {
            return pk7.u1(this.K1).Z1(Long.valueOf(j));
        }
        return user;
    }

    public final boolean h3() {
        TLRPC.Message message = this.k;
        if (message != null && (message.flags & 32768) != 0 && message.edit_date != 0 && !message.edit_hide) {
            return true;
        }
        return false;
    }

    public final boolean h4() {
        TLRPC.MessageFwdHeader messageFwdHeader = this.k.fwd_from;
        if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.from_name)) {
            return true;
        }
        return false;
    }

    public final boolean h5() {
        if (this.D != 22) {
            TLRPC.Message message = this.k;
            if (message == null || !(message.action instanceof TLRPC.TL_messageActionSetSameChatWallPaper)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final int h6() {
        int i;
        aw9 aw9Var = this.z2;
        if (aw9Var != null) {
            return aw9Var.t();
        }
        if (this.C2 == null) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.C2.size(); i3++) {
            int i4 = ((cc7) this.C2.get(i3)).f;
            cc7 cc7Var = (cc7) this.C2.get(i3);
            if (cc7Var.K && cc7Var.h()) {
                i = cc7Var.G;
            } else {
                i = cc7Var.w;
            }
            i2 += i + i4 + ((cc7) this.C2.get(i3)).h;
        }
        return i2;
    }

    public final boolean i() {
        TLRPC.Peer peer;
        if (!hqa.Q0) {
            return false;
        }
        TLRPC.Message message = this.k;
        if (message != null && (peer = message.peer_id) != null && (peer.channel_id != 0 || peer.chat_id != 0)) {
            pk7 u1 = pk7.u1(this.K1);
            TLRPC.Peer peer2 = this.k.peer_id;
            long j = peer2.channel_id;
            if (j == 0) {
                j = peer2.chat_id;
            }
            TLRPC.Chat M0 = u1.M0(Long.valueOf(j));
            if ((M0 == null || !M0.gigagroup) && M0 != null && ((bf2.C(M0.banned_rights, 8) || bf2.C(M0.default_banned_rights, 8)) && !bf2.N(M0))) {
                return false;
            }
        }
        return true;
    }

    public final int i1() {
        TLRPC.Message message = this.k;
        int i = message.ephemeralAnchorMsgId;
        if (i != 0) {
            return i;
        }
        return message.id;
    }

    public final boolean i3() {
        TLRPC.Message message = this.k;
        if (message.send_state == 3 && message.id > 0) {
            return true;
        }
        return false;
    }

    public final boolean i4() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia r1 = r1(this.k);
        if (!(r1 instanceof TLRPC.TL_messageMediaPoll)) {
            return false;
        }
        return ((TLRPC.TL_messageMediaPoll) r1).poll.public_voters;
    }

    public final boolean i5() {
        TLRPC.Message message;
        if (h5() && (message = this.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if ((messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) && ((TLRPC.TL_messageActionSetChatWallPaper) messageAction).for_both) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int i6(fe2 fe2Var) {
        if (this.C2 == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.C2.size(); i2++) {
            i += ((cc7) this.C2.get(i2)).l(fe2Var) + ((cc7) this.C2.get(i2)).f + ((cc7) this.C2.get(i2)).h;
        }
        return i;
    }

    public final void j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc7.j():void");
    }

    public final boolean j3() {
        boolean z = r1(this.k) instanceof TLRPC.TL_messageMediaPhoto;
        TLRPC.Message message = this.k;
        if (z) {
            if (r1(message).photo.id == 0) {
                return true;
            }
            return false;
        } else if ((r1(message) instanceof TLRPC.TL_messageMediaDocument) && r1(this.k).document.dc_id == 0) {
            return true;
        } else {
            return false;
        }
    }

    public final boolean j4() {
        return k4(this.k);
    }

    public final boolean j5() {
        return r1(this.k) instanceof TLRPC.TL_messageMediaWebPage;
    }

    public final int j6() {
        int i;
        aw9 aw9Var = this.z2;
        if (aw9Var != null) {
            return aw9Var.t();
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
            int i4 = ((cc7) this.C2.get(i3)).f;
            cc7 cc7Var = (cc7) this.C2.get(i3);
            if (cc7Var.K) {
                i = cc7Var.G;
            } else {
                i = cc7Var.w;
            }
            i2 += i4 + i + ((cc7) this.C2.get(i3)).h;
        }
        this.c3 = Integer.valueOf(i2);
        return i2;
    }

    public final void k(CharSequence charSequence) {
        TLRPC.User user;
        TextPaint textPaint;
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        int[] iArr = null;
        if (z3()) {
            user = pk7.u1(this.K1).Z1(Long.valueOf(this.k.from_id.user_id));
        } else {
            user = null;
        }
        this.v = charSequence;
        ArrayList S0 = S0();
        if (r1(this.k) instanceof TLRPC.TL_messageMediaGame) {
            textPaint = p0c.r2;
        } else {
            textPaint = p0c.i2;
        }
        if (i()) {
            iArr = new int[1];
        }
        CharSequence m = sy3.m(this.v, textPaint.getFontMetricsInt(), false, iArr, 0);
        this.v = m;
        Spannable M5 = M5(m, S0, textPaint.getFontMetricsInt(), false);
        this.v = M5;
        if (iArr != null && iArr[0] > 1) {
            O5(M5, iArr);
        }
        I(iArr);
        o0(user);
        X5();
    }

    public final int k2() {
        String str;
        Integer num = this.r3;
        if (num != null) {
            return num.intValue();
        }
        if (!V4(this.k)) {
            this.r3 = -1;
            return -1;
        }
        TLRPC.MessageMedia q1 = q1(this);
        int i = q1.video_timestamp;
        if (i != 0) {
            return i;
        }
        TLRPC.WebPage webPage = q1.webpage;
        if (webPage != null && (str = webPage.url) != null) {
            try {
                int V = LaunchActivity.V(Uri.parse(str));
                this.r3 = Integer.valueOf(V);
                return V;
            } catch (Exception unused) {
            }
        }
        this.r3 = -1;
        return -1;
    }

    public final boolean k3() {
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        TLRPC.MessageMedia messageMedia2;
        Boolean bool = this.W2;
        TLRPC.Message message = this.k;
        boolean z = false;
        if (bool != null) {
            if (message == null || (messageMedia2 = message.media) == null || messageMedia2.webpage == null || !bool.booleanValue()) {
                return false;
            }
            return true;
        }
        if (message != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && !TextUtils.isEmpty(tcd.e(webPage.url))) {
            z = true;
        }
        this.W2 = Boolean.valueOf(z);
        return z;
    }

    public final boolean k5() {
        if (!(r1(this.k) instanceof TLRPC.TL_messageMediaWebPage) || r1(this.k).webpage.document == null || C3(r1(this.k).webpage.document, false)) {
            return false;
        }
        return true;
    }

    public final void k6() {
        boolean z = !this.i1;
        this.i1 = z;
        pk7.u1(this.K1).a4.edit().putBoolean("c" + E0(this.k) + "_rec", z).apply();
    }

    public final void l(int i, String str) {
        TLRPC.Message message = this.k;
        if (message == null) {
            return;
        }
        if (i != 0) {
            message.flags |= 1073741824;
            message.quick_reply_shortcut_id = i;
            TLRPC.TL_inputQuickReplyShortcutId tL_inputQuickReplyShortcutId = new TLRPC.TL_inputQuickReplyShortcutId();
            tL_inputQuickReplyShortcutId.shortcut_id = i;
            this.k.quick_reply_shortcut = tL_inputQuickReplyShortcutId;
        } else if (str != null) {
            TLRPC.TL_inputQuickReplyShortcut tL_inputQuickReplyShortcut = new TLRPC.TL_inputQuickReplyShortcut();
            tL_inputQuickReplyShortcut.shortcut = str;
            this.k.quick_reply_shortcut = tL_inputQuickReplyShortcut;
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
        if (!q4()) {
            if (E2(this.k)) {
                this.z = null;
                return;
            }
            boolean e6 = e6();
            if (this.z != null) {
                if (this.M2) {
                    TLRPC.Message message = this.k;
                    if (message.translatedText != null || (this.N2 && message.translatedSummaryText != null)) {
                        z5 = true;
                        if (z5 == this.S2 && this.N2 == this.U2 && e6 == this.T2) {
                            return;
                        }
                    }
                }
                z5 = false;
                if (z5 == this.S2) {
                    return;
                }
            }
            this.T2 = e6;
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
                        this.U2 = true;
                        this.S2 = true;
                        str = tL_textWithEntities.text;
                        arrayList = tL_textWithEntities.entities;
                    } else {
                        tL_textWithEntities2 = message3.summaryText;
                        if (tL_textWithEntities2 == null && this.N2) {
                            this.U2 = true;
                            this.S2 = false;
                            str = tL_textWithEntities2.text;
                            arrayList = tL_textWithEntities2.entities;
                        } else {
                            tL_textWithEntities3 = message3.translatedText;
                            if (tL_textWithEntities3 == null && this.M2) {
                                this.U2 = false;
                                this.S2 = true;
                                str = tL_textWithEntities3.text;
                                arrayList = tL_textWithEntities3.entities;
                            } else {
                                this.U2 = false;
                                this.S2 = false;
                            }
                        }
                    }
                    if (P3() && !(r1(this.k) instanceof TLRPC.TL_messageMediaGame) && !TextUtils.isEmpty(str)) {
                        CharSequence m = sy3.m(str, p0c.i2.getFontMetricsInt(), false, null, 0);
                        this.z = m;
                        this.z = M5(m, arrayList, p0c.i2.getFontMetricsInt(), false);
                        if (this.k.send_state != 0) {
                            z2 = false;
                        } else {
                            z2 = !arrayList.isEmpty();
                        }
                        if (!z && (z2 || (this.T == 0 && !(r1(this.k) instanceof TLRPC.TL_messageMediaPhoto_old) && !(r1(this.k) instanceof TLRPC.TL_messageMediaPhoto_layer68) && !(r1(this.k) instanceof TLRPC.TL_messageMediaPhoto_layer74) && !(r1(this.k) instanceof TLRPC.TL_messageMediaDocument_old) && !(r1(this.k) instanceof TLRPC.TL_messageMediaDocument_layer68) && !(r1(this.k) instanceof TLRPC.TL_messageMediaDocument_layer74) && ((!X3() || this.k.send_state == 0) && this.k.id >= 0)))) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        if (z4) {
                            if (N(this.z)) {
                                try {
                                    bm.c((Spannable) this.z, 5, false, true);
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                }
                            }
                            h(Y3(), this.z, true, 0, 0, true);
                        }
                        c(this.z, false, z4);
                        this.z = ls4.a(this.z, true);
                        if (V4(this.k)) {
                            h(Y3(), this.z, true, 3, (int) P0(), false);
                        } else if (S3() || b5(this.k)) {
                            h(Y3(), this.z, true, 4, (int) P0(), false);
                        }
                        n(this.z);
                        if (this.T2) {
                            K5(this.z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                arrayList = new ArrayList<>();
                str = "";
            } else if (u2()) {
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
            this.U2 = false;
            this.S2 = false;
            if (P3()) {
            }
        }
    }

    public final TLRPC.InputStickerSet l1() {
        return n1(this.k);
    }

    public final boolean l3() {
        return m3(this.k);
    }

    public final boolean l4() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia r1 = r1(this.k);
        if (!(r1 instanceof TLRPC.TL_messageMediaPoll)) {
            return false;
        }
        return ((TLRPC.TL_messageMediaPoll) r1).poll.quiz;
    }

    public final boolean l5() {
        TLRPC.Message message = this.k;
        if (m3(message) && message.ephemeralAnchorMsgId != 0) {
            return true;
        }
        return false;
    }

    public final void m() {
        n(this.v);
    }

    public final void m0() {
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TLRPC.PollResults pollResults;
        if (this.D != 17) {
            return;
        }
        TLRPC.MessageMedia r1 = r1(this.k);
        if ((r1 instanceof TLRPC.TL_messageMediaPoll) && (pollResults = ((TLRPC.TL_messageMediaPoll) r1).results) != null) {
            str = pollResults.solution;
            arrayList = pollResults.solution_entities;
        } else {
            str = null;
            arrayList = null;
        }
        if (str != null) {
            CharSequence m = sy3.m(str, p0c.V2.getFontMetricsInt(), false, null, 0);
            this.A = m;
            Spannable M5 = M5(m, arrayList, p0c.V2.getFontMetricsInt(), false);
            this.A = M5;
            b(M5, arrayList, Y3(), true, false, false, 0);
            return;
        }
        this.A = null;
    }

    public final CharSequence m2() {
        String str;
        String str2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message = this.k;
        if (message == null || (str = message.voiceTranscription) == null) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            SpannableString spannableString = new SpannableString(wi6.M0(2131747725, null));
            spannableString.setSpan(new za7((byte) 1), 0, spannableString.length(), 33);
            return spannableString;
        }
        if (this.M2 && (tL_textWithEntities = this.k.translatedVoiceTranscription) != null) {
            str2 = tL_textWithEntities.text;
        } else {
            str2 = this.k.voiceTranscription;
        }
        if (!TextUtils.isEmpty(str2)) {
            return sy3.m(str2, p0c.i2.getFontMetricsInt(), false, null, 0);
        }
        return str2;
    }

    public final boolean m4() {
        if (!i3() && !A4() && z4() && !m3(this.k) && !q3() && z()) {
            return true;
        }
        return false;
    }

    public final boolean m5() {
        return n5(this.k);
    }

    public final void m6() {
        int i = this.K1;
        n6(pk7.u1(i).d, pk7.u1(i).b, null, null);
    }

    public final void n(CharSequence charSequence) {
        TLRPC.Message message;
        fc7 fc7Var = this.C;
        if (fc7Var != null) {
            if (fc7Var.o5()) {
                h(Y3(), charSequence, false, 3, Integer.MAX_VALUE, false);
            } else if (V4(fc7Var.k)) {
                h(Y3(), charSequence, false, 3, (int) fc7Var.P0(), false);
            } else {
                if (fc7Var.S3() || b5(fc7Var.k)) {
                    h(Y3(), charSequence, false, 4, (int) fc7Var.P0(), false);
                }
                if (charSequence == this.v && (message = this.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTodoCompletions) || (messageAction instanceof TLRPC.TL_messageActionTodoAppendTasks)) {
                        m6();
                    }
                }
            }
        }
    }

    public final void n0(TLRPC.User user) {
        TLRPC.TL_game tL_game;
        int i = this.K1;
        if (user == null && z3()) {
            user = pk7.u1(i).Z1(Long.valueOf(this.k.from_id.user_id));
        }
        fc7 fc7Var = this.C;
        if (fc7Var != null && q1(fc7Var) != null && q1(this.C).game != null) {
            tL_game = q1(this.C).game;
        } else {
            tL_game = null;
        }
        if (tL_game == null) {
            if (user != null && user.id == znc.h(i).e()) {
                this.v = wi6.a0("ActionYouScored", null, 2131754485, wi6.G(this.k.action.score, "Points", new Object[0]));
                return;
            } else {
                this.v = P5(wi6.a0("ActionUserScored", null, 2131754499, wi6.G(this.k.action.score, "Points", new Object[0])), "un1", user);
                return;
            }
        }
        if (user != null && user.id == znc.h(i).e()) {
            this.v = wi6.a0("ActionYouScoredInGame", null, 2131754484, wi6.G(this.k.action.score, "Points", new Object[0]));
        } else {
            this.v = P5(wi6.a0("ActionUserScoredInGame", null, 2131754498, wi6.G(this.k.action.score, "Points", new Object[0])), "un1", user);
        }
        this.v = P5(this.v, "un2", tL_game);
    }

    public final boolean n3() {
        return o3(this.k);
    }

    public final boolean n4() {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        fc7 fc7Var = this.C;
        if ((fc7Var == null || !(fc7Var.k instanceof TLRPC.TL_messageEmpty)) && (messageReplyHeader = (message = this.k).reply_to) != null) {
            if ((messageReplyHeader.reply_to_msg_id != 0 || messageReplyHeader.reply_to_random_id != 0) && (message.flags & 8) != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void n6(java.util.AbstractMap r38, java.util.AbstractMap r39, defpackage.kp6 r40, defpackage.kp6 r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc7.n6(java.util.AbstractMap, java.util.AbstractMap, kp6, kp6):void");
    }

    public final boolean o() {
        TLRPC.MessageMedia r1 = r1(this.k);
        if ((r1 instanceof TLRPC.TL_messageMediaToDo) && !v3(this.k)) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) r1;
            if (tL_messageMediaToDo.todo.list.size() < pk7.u1(this.K1).n4.M3.f()) {
                if (!Y3()) {
                    TLRPC.TodoList todoList = tL_messageMediaToDo.todo;
                    if (!todoList.others_can_complete || !todoList.others_can_append) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public void o0(org.telegram.tgnet.TLRPC.User r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc7.o0(org.telegram.tgnet.TLRPC$User):void");
    }

    public final int o1() {
        aw9 aw9Var = this.z2;
        if (aw9Var != null) {
            ArrayList arrayList = aw9Var.h;
            ArrayList arrayList2 = aw9Var.g;
            if (!arrayList2.isEmpty() && !aw9Var.d && !aw9Var.H()) {
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        if (((tu9) obj).b >= arrayList2.size() - 1) {
                            return aw9Var.C;
                        }
                    }
                }
                wu9 wu9Var = (wu9) o40.h(1, arrayList2);
                if (wu9Var.w()) {
                    return aw9Var.C;
                }
                return wu9Var.K();
            }
            return aw9Var.C;
        }
        return this.v2;
    }

    public final boolean o4() {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        fc7 fc7Var = this.C;
        if ((fc7Var == null || !(fc7Var.k instanceof TLRPC.TL_messageEmpty)) && (messageReplyHeader = (message = this.k).reply_to) != null && messageReplyHeader.story_id != 0 && (message.flags & 8) != 0) {
            return true;
        }
        return false;
    }

    public final boolean o5() {
        if ((r1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && r1(this.k).webpage != null && !TextUtils.isEmpty(r1(this.k).webpage.embed_url) && "YouTube".equals(r1(this.k).webpage.site_name)) {
            return true;
        }
        return false;
    }

    public final void p0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc7.p0():void");
    }

    public final int p1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc7.p1():int");
    }

    public final ArrayList p2() {
        TLRPC.WebPage webPage;
        TL_iv.Page page;
        ArrayList arrayList = new ArrayList();
        if (r1(this.k) != null && r1(this.k).webpage != null && (page = (webPage = r1(this.k).webpage).cached_page) != null) {
            ArrayList<TL_iv.PageBlock> arrayList2 = page.blocks;
            for (int i = 0; i < arrayList2.size(); i++) {
                TL_iv.PageBlock pageBlock = arrayList2.get(i);
                if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                    TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
                    for (int i2 = 0; i2 < pageblockslideshow.items.size(); i2++) {
                        arrayList.add(v1(webPage, pageblockslideshow.items.get(i2)));
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                    TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
                    for (int i3 = 0; i3 < pageblockcollage.items.size(); i3++) {
                        arrayList.add(v1(webPage, pageblockcollage.items.get(i3)));
                    }
                }
            }
        }
        return arrayList;
    }

    public final boolean p4() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        if (q4() && (message = this.k) != null && (messageMedia = message.media) != null && messageMedia.ttl_seconds == Integer.MAX_VALUE) {
            return true;
        }
        return false;
    }

    public final boolean q() {
        TLRPC.MessageMedia r1 = r1(this.k);
        if (!(r1 instanceof TLRPC.TL_messageMediaToDo) || v3(this.k)) {
            return false;
        }
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) r1;
        if (!Y3() && !tL_messageMediaToDo.todo.others_can_complete) {
            return false;
        }
        return true;
    }

    public final void q0(TLRPC.User user, boolean z) {
        String str;
        String str2;
        String a0;
        if (user == null) {
            user = pk7.u1(this.K1).Z1(Long.valueOf(E0(this.k)));
        }
        if (user != null) {
            str = moc.k(user, true);
        } else {
            str = "";
        }
        try {
            if ("XTR".equals(this.k.action.currency)) {
                str2 = "XTR " + this.k.action.total_amount;
            } else {
                wi6 D0 = wi6.D0();
                TLRPC.MessageAction messageAction = this.k.action;
                str2 = D0.p(messageAction.total_amount, messageAction.currency);
            }
        } catch (Exception e) {
            zf4.g(e, true);
            str2 = "<error>";
        }
        fc7 fc7Var = this.C;
        if (fc7Var != null && (q1(fc7Var) instanceof TLRPC.TL_messageMediaInvoice)) {
            TLRPC.MessageAction messageAction2 = this.k.action;
            if (messageAction2.subscription_until_date != 0) {
                fc7 fc7Var2 = this.C;
                if (z) {
                    a0 = wi6.a0(null, null, 2131746957, str, str2, q1(fc7Var2).title, wi6.x(this.k.action.subscription_until_date, false));
                    this.v = a0;
                } else {
                    a0 = wi6.a0(null, null, 2131746953, str2, str, q1(fc7Var2).title, wi6.x(this.k.action.subscription_until_date, false));
                    this.v = a0;
                }
            } else if (messageAction2.recurring_init && !z) {
                a0 = wi6.a0(null, null, 2131746954, str2, str, q1(this.C).title);
                this.v = a0;
            } else {
                a0 = wi6.a0(null, null, 2131746959, str2, str, q1(this.C).title);
                this.v = a0;
            }
        } else {
            TLRPC.MessageAction messageAction3 = this.k.action;
            int i = messageAction3.subscription_until_date;
            if (i != 0) {
                long j = i;
                if (z) {
                    a0 = wi6.a0(null, null, 2131746958, str, str2, wi6.x(j, false));
                    this.v = a0;
                } else {
                    a0 = wi6.a0(null, null, 2131746952, str2, str, wi6.x(j, false));
                    this.v = a0;
                }
            } else if (messageAction3.recurring_init && !z) {
                a0 = wi6.a0(null, null, 2131746955, str2, str);
                this.v = a0;
            } else {
                a0 = wi6.a0(null, null, 2131746956, str2, str);
                this.v = a0;
            }
        }
        this.v = fbb.U0(a0);
    }

    public final boolean q3() {
        int i = this.D;
        if ((i == 23 || i == 24) && (this.k.media.storyItem instanceof TL_stories.TL_storyItemDeleted)) {
            return true;
        }
        return false;
    }

    public final boolean q4() {
        byte b = this.S;
        if (b == 0) {
            if (this.D != 5 && !s4(this.k)) {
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

    public final void q5() {
        if (this.n == null && this.o != null && !this.t) {
            this.t = true;
            qm.g(this.K1).b(this.o.longValue(), new vb7(this, (byte) 0));
        }
    }

    public final void q6(boolean z) {
        ArrayList arrayList = this.l3;
        if (arrayList == null) {
            this.p3 = null;
            J2(z);
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((zsc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                ((btc) obj2).e(z);
            }
        }
        this.n3 = ctc.a0(this.l3);
        this.o3 = ctc.b0(this.l3);
        this.p3 = ctc.O(this.l3);
    }

    public final void r0(TLRPC.Chat chat, TLRPC.User user) {
        boolean z;
        String r;
        if (user == null && chat == null) {
            boolean z32 = z3();
            int i = this.K1;
            if (z32) {
                user = pk7.u1(i).Z1(Long.valueOf(this.k.from_id.user_id));
            }
            if (user == null) {
                TLRPC.Peer peer = this.k.peer_id;
                if (peer instanceof TLRPC.TL_peerChannel) {
                    chat = pk7.u1(i).M0(Long.valueOf(this.k.peer_id.channel_id));
                } else if (peer instanceof TLRPC.TL_peerChat) {
                    chat = pk7.u1(i).M0(Long.valueOf(this.k.peer_id.chat_id));
                }
            }
        }
        fc7 fc7Var = this.C;
        if (fc7Var != null) {
            TLRPC.Message message = fc7Var.k;
            if (!(message instanceof TLRPC.TL_messageEmpty) && !(message.action instanceof TLRPC.TL_messageActionHistoryClear)) {
                if (fc7Var.S3()) {
                    String M0 = wi6.M0(2131754587, null);
                    if (user != 0) {
                        chat = user;
                    }
                    this.v = P5(M0, "un1", chat);
                    return;
                } else if (V4(this.C.k)) {
                    String M02 = wi6.M0(2131754579, null);
                    if (user != 0) {
                        chat = user;
                    }
                    this.v = P5(M02, "un1", chat);
                    return;
                } else if (D3(this.C.k)) {
                    String M03 = wi6.M0(2131754588, null);
                    if (user != 0) {
                        chat = user;
                    }
                    this.v = P5(M03, "un1", chat);
                    return;
                } else if (b5(this.C.k)) {
                    String M04 = wi6.M0(2131754578, null);
                    if (user != 0) {
                        chat = user;
                    }
                    this.v = P5(M04, "un1", chat);
                    return;
                } else if (this.C.q4()) {
                    String M05 = wi6.M0(2131754582, null);
                    if (user != 0) {
                        chat = user;
                    }
                    this.v = P5(M05, "un1", chat);
                    return;
                } else if ((this.C.C4() || this.C.P2()) && !this.C.M2()) {
                    String M06 = wi6.M0(2131754581, null);
                    if (user != 0) {
                        chat = user;
                    }
                    this.v = P5(M06, "un1", chat);
                    return;
                } else if (q1(this.C) instanceof TLRPC.TL_messageMediaDocument) {
                    String M07 = wi6.M0(2131754592, null);
                    if (user != 0) {
                        chat = user;
                    }
                    this.v = P5(M07, "un1", chat);
                    return;
                } else if (q1(this.C) instanceof TLRPC.TL_messageMediaGeo) {
                    String M08 = wi6.M0(2131754590, null);
                    if (user != 0) {
                        chat = user;
                    }
                    this.v = P5(M08, "un1", chat);
                    return;
                } else if (q1(this.C) instanceof TLRPC.TL_messageMediaGeoLive) {
                    String M09 = wi6.M0(2131754589, null);
                    if (user != 0) {
                        chat = user;
                    }
                    this.v = P5(M09, "un1", chat);
                    return;
                } else if (q1(this.C) instanceof TLRPC.TL_messageMediaContact) {
                    String M010 = wi6.M0(2131754593, null);
                    if (user != 0) {
                        chat = user;
                    }
                    this.v = P5(M010, "un1", chat);
                    return;
                } else {
                    boolean z2 = q1(this.C) instanceof TLRPC.TL_messageMediaPoll;
                    fc7 fc7Var2 = this.C;
                    if (z2) {
                        if (((TLRPC.TL_messageMediaPoll) q1(fc7Var2)).poll.quiz) {
                            String M011 = wi6.M0(2131754583, null);
                            if (user != 0) {
                                chat = user;
                            }
                            this.v = P5(M011, "un1", chat);
                            return;
                        }
                        String M012 = wi6.M0(2131754584, null);
                        if (user != 0) {
                            chat = user;
                        }
                        this.v = P5(M012, "un1", chat);
                        return;
                    } else if (q1(fc7Var2) instanceof TLRPC.TL_messageMediaPhoto) {
                        String M013 = wi6.M0(2131754585, null);
                        if (user != 0) {
                            chat = user;
                        }
                        this.v = P5(M013, "un1", chat);
                        return;
                    } else {
                        boolean z4 = q1(this.C) instanceof TLRPC.TL_messageMediaPaidMedia;
                        fc7 fc7Var3 = this.C;
                        if (z4) {
                            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) q1(fc7Var3);
                            if (chat != null) {
                                r = chat.title;
                            } else {
                                r = moc.r(user);
                            }
                            this.v = wi6.G((int) tL_messageMediaPaidMedia.stars_amount, "NotificationPinnedPaidMedia", r);
                            return;
                        }
                        boolean z5 = q1(fc7Var3) instanceof TLRPC.TL_messageMediaGame;
                        fc7 fc7Var4 = this.C;
                        if (z5) {
                            String a0 = wi6.a0("ActionPinnedGame", null, 2131754591, "🎮 " + q1(fc7Var4).game.title);
                            if (user != 0) {
                                chat = user;
                            }
                            CharSequence P5 = P5(a0, "un1", chat);
                            this.v = P5;
                            this.v = sy3.m(P5, p0c.i2.getFontMetricsInt(), false, null, 0);
                            return;
                        }
                        CharSequence charSequence = fc7Var4.v;
                        if (charSequence != null && charSequence.length() > 0) {
                            CharSequence cloneSpans = bn.cloneSpans(this.C.v);
                            if (cloneSpans.length() > 20) {
                                cloneSpans = cloneSpans.subSequence(0, 20);
                                z = true;
                            } else {
                                z = false;
                            }
                            SpannableStringBuilder m = sy3.m(cloneSpans, p0c.i2.getFontMetricsInt(), true, null, 0);
                            fc7 fc7Var5 = this.C;
                            if (fc7Var5 != null && fc7Var5.k != null) {
                                m = fc7Var5.L5(m, p0c.i2.getFontMetricsInt());
                            }
                            uz6.g(this.C, (Spannable) m);
                            if (z) {
                                if (m instanceof SpannableStringBuilder) {
                                    ((SpannableStringBuilder) m).append((CharSequence) "...");
                                } else if (m != null) {
                                    m = new SpannableStringBuilder(m).append((CharSequence) "...");
                                }
                            }
                            SpannableStringBuilder n0 = bm.n0(wi6.M0(2131754580, null), m);
                            if (user != 0) {
                                chat = user;
                            }
                            this.v = P5(n0, "un1", chat);
                            return;
                        }
                        String M014 = wi6.M0(2131754586, null);
                        if (user != 0) {
                            chat = user;
                        }
                        this.v = P5(M014, "un1", chat);
                        return;
                    }
                }
            }
        }
        String M015 = wi6.M0(2131754586, null);
        if (user != null) {
            chat = user;
        }
        this.v = P5(M015, "un1", chat);
    }

    public final void r2(ArrayList arrayList, String[] strArr, boolean z, boolean z2) {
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
                    Collections.sort(arrayList, new ig6((byte) 13));
                    arrayList.clear();
                    arrayList.add((String) arrayList.get(0));
                }
            }
            this.b2 = arrayList;
            if (this.k.message != null) {
                j();
                if (!TextUtils.isEmpty(this.z)) {
                    charSequence = this.z;
                } else if (E2(this.k)) {
                    charSequence = this.k.message;
                } else {
                    charSequence = this.v;
                }
                CharSequence M2 = bm.M2(charSequence, " ", "\n");
                if (z && (message = this.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.quote_text != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.k.reply_to.quote_text);
                    b(spannableStringBuilder, this.k.reply_to.quote_entities, Y3(), false, false, false, 0);
                    SpannableString spannableString = new SpannableString("q ");
                    gp2 gp2Var = new gp2(2131231979, 0);
                    gp2Var.y = p0c.v0(null, p0c.k6, false);
                    spannableString.setSpan(gp2Var, 0, 1, 33);
                    M2 = new SpannableStringBuilder(spannableString).append((CharSequence) spannableStringBuilder).append('\n').append(M2);
                }
                String charSequence2 = M2.toString();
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
                    M2 = M2.subSequence(max, min);
                    if (max > 0) {
                        M2 = new SpannableStringBuilder("…").append(M2);
                    }
                }
                this.d2 = M2;
                this.c2 = z2;
            }
        }
    }

    public final boolean r3() {
        if (i1() >= 0 && !A4()) {
            int i = this.D;
            if (i == 0 || i == 2 || i == 1 || i == 3 || i == 8 || i == 9) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean s(TLRPC.Chat chat, boolean z) {
        TLRPC.Message message;
        boolean G4 = G4();
        int i = this.K1;
        if (!G4 || (message = this.k) == null || message.dialog_id != znc.h(i).e()) {
            if ((this.T == 0 && this.R0 == null && r(i, z, this.k, chat)) || m3(this.k)) {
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
        TL_iv.RichMessage richMessage;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        ArrayList arrayList11;
        boolean v2 = v2();
        TLRPC.Message message = this.k;
        if (v2) {
            TLRPC.TL_messageExtendedMediaPreview tL_messageExtendedMediaPreview = (TLRPC.TL_messageExtendedMediaPreview) message.media.extended_media.get(0);
            if (!z) {
                this.p0 = new ArrayList(Collections.singletonList(tL_messageExtendedMediaPreview.thumb));
            } else {
                o6(this.p0, Collections.singletonList(tL_messageExtendedMediaPreview.thumb));
            }
            this.n0 = this.k;
            if (this.I1 == null) {
                R();
            }
        } else if (message instanceof TLRPC.TL_messageService) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionChatEditPhoto) {
                TLRPC.Photo photo = messageAction.photo;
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
            TLRPC.MessageMedia r1 = r1(message);
            TLRPC.Photo photo2 = null;
            if (r1 != null && !(r1(this.k) instanceof TLRPC.TL_messageMediaEmpty)) {
                boolean z2 = r1(this.k) instanceof TLRPC.TL_messageMediaPhoto;
                TLRPC.Message message2 = this.k;
                if (z2) {
                    TLRPC.Photo photo3 = r1(message2).photo;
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
                    this.n0 = r1(this.k).photo;
                    return;
                }
                boolean z4 = r1(message2) instanceof TLRPC.TL_messageMediaDocument;
                TLRPC.Message message3 = this.k;
                if (z4) {
                    TLRPC.Photo photo4 = ((TLRPC.TL_messageMediaDocument) r1(message3)).video_cover;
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
                    if (g3(L0)) {
                        if (z && (arrayList8 = this.p0) != null) {
                            if (!arrayList8.isEmpty()) {
                                o6(this.p0, L0.thumbs);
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
                boolean z5 = r1(message3) instanceof TLRPC.TL_messageMediaGame;
                TLRPC.Message message4 = this.k;
                if (z5) {
                    TLRPC.Document document = r1(message4).game.document;
                    if (document != null && g3(document)) {
                        if (!z) {
                            ArrayList arrayList16 = new ArrayList();
                            this.p0 = arrayList16;
                            arrayList16.addAll(document.thumbs);
                        } else {
                            ArrayList arrayList17 = this.p0;
                            if (arrayList17 != null && !arrayList17.isEmpty()) {
                                o6(this.p0, document.thumbs);
                            }
                        }
                        this.n0 = document;
                    }
                    TLRPC.Photo photo5 = r1(this.k).game.photo;
                    if (photo5 != null) {
                        if (z && (arrayList7 = this.q0) != null) {
                            if (!arrayList7.isEmpty()) {
                                o6(this.q0, photo5.sizes);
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
                } else if (r1(message4) instanceof TLRPC.TL_messageMediaWebPage) {
                    TLRPC.Photo photo6 = r1(this.k).webpage.photo;
                    TLRPC.Document document2 = r1(this.k).webpage.document;
                    if (photo6 != null) {
                        if (z && (arrayList5 = this.p0) != null) {
                            if (!arrayList5.isEmpty()) {
                                o6(this.p0, photo6.sizes);
                            }
                        } else {
                            this.p0 = new ArrayList(photo6.sizes);
                        }
                        this.n0 = photo6;
                        return;
                    } else if (document2 != null && g3(document2)) {
                        if (!z) {
                            ArrayList arrayList18 = new ArrayList();
                            this.p0 = arrayList18;
                            arrayList18.addAll(document2.thumbs);
                        } else {
                            ArrayList arrayList19 = this.p0;
                            if (arrayList19 != null && !arrayList19.isEmpty()) {
                                o6(this.p0, document2.thumbs);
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
            if (message5 != null && (richMessage = message5.rich_message) != null) {
                TLRPC.Document b0 = b0(TL_iv.pageBlockGroup.unwrap(richMessage.blocks), richMessage);
                TL_iv.RichMessage richMessage2 = this.k.rich_message;
                if (richMessage2 != null) {
                    photo2 = X(TL_iv.pageBlockGroup.unwrap(richMessage2.blocks), richMessage2);
                }
                if (b0 != null) {
                    if (g3(b0)) {
                        if (!z) {
                            ArrayList arrayList20 = new ArrayList();
                            this.p0 = arrayList20;
                            arrayList20.addAll(b0.thumbs);
                        } else {
                            ArrayList arrayList21 = this.p0;
                            if (arrayList21 != null && !arrayList21.isEmpty()) {
                                o6(this.p0, b0.thumbs);
                            }
                        }
                        this.n0 = b0;
                        return;
                    }
                    return;
                } else if (photo2 != null) {
                    if (z && (arrayList4 = this.p0) != null) {
                        if (!arrayList4.isEmpty()) {
                            o6(this.p0, photo2.sizes);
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
                            o6(this.p0, photo7.sizes);
                        }
                    } else {
                        this.p0 = new ArrayList(photo7.sizes);
                    }
                    this.n0 = photo7;
                } else if (document3 != null && g3(document3)) {
                    if (!z) {
                        ArrayList arrayList22 = new ArrayList();
                        this.p0 = arrayList22;
                        arrayList22.addAll(document3.thumbs);
                    } else {
                        ArrayList arrayList23 = this.p0;
                        if (arrayList23 != null && !arrayList23.isEmpty()) {
                            o6(this.p0, document3.thumbs);
                        }
                    }
                    this.n0 = document3;
                }
            } else if (this.V0 != null) {
                if (z && (arrayList2 = this.p0) != null) {
                    if (!arrayList2.isEmpty()) {
                        o6(this.p0, this.V0.sizes);
                    }
                } else {
                    this.p0 = new ArrayList(this.V0.sizes);
                }
                this.n0 = this.V0;
                if (this.I1 == null) {
                    R();
                }
            }
        } else if (TextUtils.isEmpty(this.u) && g3(this.n)) {
            if (z && (arrayList = this.p0) != null) {
                if (!arrayList.isEmpty()) {
                    o6(this.p0, this.n.thumbs);
                }
            } else {
                ArrayList arrayList24 = new ArrayList();
                this.p0 = arrayList24;
                arrayList24.addAll(this.n.thumbs);
            }
            this.n0 = this.n;
        }
    }

    public final int s1() {
        boolean z = this.y0;
        if (this.z0) {
            return (z ? 1 : 0) | 2;
        }
        return z ? 1 : 0;
    }

    public final boolean s2() {
        boolean z = r1(this.k) instanceof TLRPC.TL_messageMediaPhoto;
        TLRPC.Message message = this.k;
        if (z) {
            if (r1(message).photo == null || !r1(this.k).photo.has_stickers) {
                return false;
            }
            return true;
        } else if (!(r1(message) instanceof TLRPC.TL_messageMediaDocument)) {
            return false;
        } else {
            return f3(r1(this.k).document);
        }
    }

    public final boolean s3() {
        if (this.a != 0) {
            return true;
        }
        return false;
    }

    public final boolean s6(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc7.s6(boolean):boolean");
    }

    public final boolean t() {
        if (!u4() && !o3(this.k)) {
            if (r1(this.k) instanceof TLRPC.TL_messageMediaPhoto) {
                return true;
            }
            if (r1(this.k) instanceof TLRPC.TL_messageMediaDocument) {
                if (b5(this.k) || C4() || P2() || q4()) {
                    return false;
                }
                return true;
            } else if (P3()) {
                return true;
            }
        }
        return false;
    }

    public final android.text.SpannableStringBuilder t0(java.lang.String r18, java.lang.String r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc7.t0(java.lang.String, java.lang.String):android.text.SpannableStringBuilder");
    }

    public final boolean t2() {
        TLRPC.Message message;
        if (Y2() && !Y3() && !this.X2 && this.D != 27 && !A4() && (message = this.k) != null && !message.isThreadMessage && !Z2()) {
            byte b = this.b3;
            if (b == 0) {
                if (x5()) {
                    b = 2;
                } else {
                    b = 1;
                }
                this.b3 = b;
            }
            if ((b == 2 || E0(this.k) > 0) && !X2()) {
                if (this.G != null || d1() != 0 || this.k.post) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean t3() {
        return v3(this.k);
    }

    public final boolean t4() {
        TLRPC.Peer peer;
        TLRPC.MessageFwdHeader messageFwdHeader = this.k.fwd_from;
        if (messageFwdHeader != null && (peer = messageFwdHeader.saved_from_peer) != null && peer.channel_id != 0) {
            return bf2.n0(pk7.u1(this.K1).M0(Long.valueOf(this.k.fwd_from.saved_from_peer.channel_id)));
        }
        return false;
    }

    public final void t5() {
        TLRPC.TL_messageReactions tL_messageReactions = this.k.reactions;
        if (tL_messageReactions != null && tL_messageReactions.recent_reactions != null) {
            boolean z = false;
            for (int i = 0; i < this.k.reactions.recent_reactions.size(); i++) {
                if (this.k.reactions.recent_reactions.get(i).unread) {
                    this.k.reactions.recent_reactions.get(i).unread = false;
                    z = true;
                }
            }
            if (z) {
                int i2 = this.K1;
                en7 a0 = en7.a0(i2);
                TLRPC.Message message = this.k;
                a0.J(new vl7(a0, message.dialog_id, f2(i2, message, false, false), this.k.id, (byte) 7));
            }
        }
    }

    public final boolean u(org.telegram.tgnet.TLRPC.Chat r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc7.u(org.telegram.tgnet.TLRPC$Chat):boolean");
    }

    public final java.lang.CharSequence u1(org.telegram.tgnet.TLRPC.MessageMedia r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc7.u1(org.telegram.tgnet.TLRPC$MessageMedia):java.lang.CharSequence");
    }

    public final boolean u2() {
        TLRPC.MessageMedia messageMedia = this.k.media;
        if (messageMedia != null && !(messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) && !messageMedia.extended_media.isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean u3() {
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Message message = this.k;
        TLRPC.Peer peer = message.from_id;
        if ((peer instanceof TLRPC.TL_peerChannel) && (messageFwdHeader = message.fwd_from) != null && messageFwdHeader.channel_post != 0) {
            TLRPC.Peer peer2 = messageFwdHeader.saved_from_peer;
            if ((peer2 instanceof TLRPC.TL_peerChannel) && peer.channel_id == peer2.channel_id) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean u4() {
        int i;
        TLRPC.Message message = this.k;
        if (message instanceof TLRPC.TL_message_secret) {
            if ((((r1(message) instanceof TLRPC.TL_messageMediaPhoto) || D3(this.k)) && (i = this.k.ttl) > 0 && i <= 60) || b5(this.k) || q4() || V4(this.k)) {
                return true;
            }
            return false;
        } else if ((message instanceof TLRPC.TL_message) && r1(message) != null && r1(this.k).ttl_seconds != 0 && ((r1(this.k) instanceof TLRPC.TL_messageMediaPhoto) || (r1(this.k) instanceof TLRPC.TL_messageMediaDocument))) {
            return true;
        } else {
            return false;
        }
    }

    public final void u5() {
        boolean z;
        int i;
        TLRPC.TL_messageReactions tL_messageReactions;
        CharSequence m;
        boolean z2;
        boolean z4;
        TLRPC.SuggestedPost suggestedPost;
        TLRPC.Message message;
        if (!this.G0) {
            this.x0 = 0;
            this.r2 = null;
            ArrayList arrayList = new ArrayList();
            boolean e6 = e6();
            this.O2 = e6;
            if (!e6 && (message = this.k) != null) {
                TLRPC.ReplyMarkup replyMarkup = message.reply_markup;
                if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                    TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = (TLRPC.TL_replyInlineMarkup) replyMarkup;
                    if (tL_replyInlineMarkup.rows != null) {
                        for (int i2 = 0; i2 < tL_replyInlineMarkup.rows.size(); i2++) {
                            ArrayList<TL_keyboard.KeyboardInlineButton> arrayList2 = tL_replyInlineMarkup.rows.get(i2).buttons;
                            or0[] or0VarArr = new or0[arrayList2.size()];
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                or0VarArr[i3] = new or0(arrayList2.get(i3));
                            }
                            arrayList.add(or0VarArr);
                        }
                    }
                }
            }
            TLRPC.Message message2 = this.k;
            if (message2 != null && (suggestedPost = message2.suggested_post) != null && !suggestedPost.rejected && !suggestedPost.accepted && !w4() && !x4()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                long e = znc.h(this.K1).e();
                long n = qi3.n(this.k.saved_peer_id);
                long n2 = qi3.n(this.k.from_id);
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
                arrayList.add(new nr0[]{new pr0(1, 2131746680, 2131231090), new pr0(2, 2131746681, 2131231089)});
                arrayList.add(new nr0[]{new pr0(3, 2131746679, 2131231091)});
            } else {
                i = 0;
            }
            if (!arrayList.isEmpty()) {
                this.r2 = new qd((nr0[][]) arrayList.toArray(new nr0[arrayList.size()]), i, (byte) 2);
            }
            qd qdVar = this.r2;
            if ((qdVar != null && !u2()) || ((tL_messageReactions = this.k.reactions) != null && !tL_messageReactions.results.isEmpty())) {
                p0c.N();
                StringBuilder sb = this.F0;
                if (sb == null) {
                    this.F0 = new StringBuilder();
                } else {
                    sb.setLength(0);
                }
            }
            if (qdVar != null) {
                nr0[][] nr0VarArr = (nr0[][]) qdVar.c;
                if (!u2()) {
                    for (int i4 = 0; i4 < nr0VarArr.length; i4++) {
                        int length = nr0VarArr[i4].length;
                        int i5 = 0;
                        for (int i6 = 0; i6 < length; i6++) {
                            nr0 nr0Var = nr0VarArr[i4][i6];
                            StringBuilder sb2 = this.F0;
                            sb2.append(i4);
                            sb2.append(i6);
                            if ((nr0Var instanceof or0) && rtb.c(((or0) nr0Var).a, TL_keyboard.TL_inlineButtonTypeBuy.class) && (r1(this.k).flags & 4) != 0) {
                                m = wi6.M0(2131746975, null);
                            } else {
                                String d = nr0Var.d();
                                if (d == null) {
                                    d = "";
                                }
                                m = sy3.m(d, p0c.q2.getFontMetricsInt(), false, null, 0);
                            }
                            StaticLayout staticLayout = new StaticLayout(m, p0c.q2, bm.M(2000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            if (staticLayout.getLineCount() > 0) {
                                float lineWidth = staticLayout.getLineWidth(0);
                                float lineLeft = staticLayout.getLineLeft(0);
                                if (lineLeft < lineWidth) {
                                    lineWidth -= lineLeft;
                                }
                                if (nr0Var.c() != 0) {
                                    lineWidth += bm.M(36.0f);
                                }
                                if (nr0Var.b() != 0) {
                                    lineWidth += bm.M(36.0f);
                                }
                                i5 = j47.e(4.0f, (int) Math.ceil(lineWidth), i5);
                            }
                        }
                        this.x0 = Math.max(this.x0, ((length - 1) * bm.M(5.0f)) + ((bm.M(12.0f) + i5) * length));
                    }
                }
            }
        }
    }

    public final boolean v(TLRPC.Chat chat) {
        TLRPC.Message message = this.k;
        if (!message.video_processing_pending) {
            if (chat != null || message.peer_id.channel_id == 0 || (chat = pk7.u1(this.K1).M0(Long.valueOf(message.peer_id.channel_id))) != null) {
                if (bf2.T(chat) && !chat.megagroup && !chat.creator) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = chat.admin_rights;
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

    public final fc7 v1(TLRPC.WebPage webPage, TL_iv.PageBlock pageBlock) {
        TLRPC.TL_message tL_message = null;
        r2 = null;
        TLRPC.Photo photo = null;
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            long j = ((TL_iv.pageBlockPhoto) pageBlock).photo_id;
            if (webPage.cached_page != null) {
                TLRPC.Photo photo2 = webPage.photo;
                if (photo2 != null && photo2.id == j) {
                    photo = photo2;
                } else {
                    int i = 0;
                    while (true) {
                        if (i >= webPage.cached_page.photos.size()) {
                            break;
                        }
                        TLRPC.Photo photo3 = webPage.cached_page.photos.get(i);
                        if (photo3.id == j) {
                            photo = photo3;
                            break;
                        }
                        i++;
                    }
                }
            }
            if (photo != webPage.photo) {
                TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = new TLRPC.TL_messageMediaPhoto();
                tL_message2.media = tL_messageMediaPhoto;
                tL_messageMediaPhoto.photo = photo;
                tL_message = tL_message2;
                tL_message.message = "";
                tL_message.realId = i1();
                tL_message.id = Utilities.b.nextInt();
                TLRPC.Message message = this.k;
                tL_message.date = message.date;
                tL_message.peer_id = message.peer_id;
                tL_message.out = message.out;
                tL_message.from_id = message.from_id;
                return new fc7(this.K1, tL_message, false, true);
            }
            return this;
        }
        if (pageBlock instanceof TL_iv.pageBlockVideo) {
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            if (O0(webPage, pageblockvideo.video_id) != webPage.document) {
                tL_message = new TLRPC.TL_message();
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.document = O0(webPage, pageblockvideo.video_id);
            }
            return this;
        }
        tL_message.message = "";
        tL_message.realId = i1();
        tL_message.id = Utilities.b.nextInt();
        TLRPC.Message message2 = this.k;
        tL_message.date = message2.date;
        tL_message.peer_id = message2.peer_id;
        tL_message.out = message2.out;
        tL_message.from_id = message2.from_id;
        return new fc7(this.K1, tL_message, false, true);
    }

    public final boolean v2() {
        TLRPC.MessageMedia messageMedia = this.k.media;
        if (messageMedia == null || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || messageMedia.extended_media.isEmpty() || !(this.k.media.extended_media.get(0) instanceof TLRPC.TL_messageExtendedMediaPreview)) {
            return false;
        }
        return true;
    }

    public final boolean v5() {
        btc btcVar;
        if (J2(true) && (btcVar = this.n3) != null) {
            return btcVar.b();
        }
        return this.z0;
    }

    public final boolean w() {
        int i;
        if (k4(this.k) || (i = this.D) == 30 || i == 31 || i == 32 || i == 33 || i == 35 || i == 37 || (this.k instanceof TLRPC.TL_message_secret) || y5() || M3() || this.D == 16 || A4() || this.k.noforwards) {
            return false;
        }
        return true;
    }

    public final CharSequence w1(ac7 ac7Var, int[] iArr) {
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
        CharSequence V6 = zv1.V6(this, ac7Var, iArr);
        if (V6 == null && c4()) {
            try {
                TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) this.k.media).poll;
                StringBuilder sb = new StringBuilder(poll.question.text);
                sb.append("\n");
                ArrayList<TLRPC.PollAnswer> arrayList = poll.answers;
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
                V6 = sb.toString();
            } catch (Exception unused) {
            }
        }
        if (V6 == null && Q3(this.k, true)) {
            V6 = zv1.X6(0L, this, false);
        }
        if (V6 != null && sy3.d(V6)) {
            return null;
        }
        return V6;
    }

    public final boolean w2() {
        ArrayList arrayList = this.b2;
        if (arrayList != null && !arrayList.isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean w4() {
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

    public boolean w5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc7.w5():boolean");
    }

    public final boolean x() {
        return y(I0());
    }

    public final TLRPC.Chat x0(AbstractMap abstractMap, kp6 kp6Var, long j) {
        TLRPC.Chat chat;
        if (abstractMap != null) {
            chat = (TLRPC.Chat) abstractMap.get(Long.valueOf(j));
        } else if (kp6Var != null) {
            chat = (TLRPC.Chat) kp6Var.f(j);
        } else {
            chat = null;
        }
        if (chat == null) {
            return pk7.u1(this.K1).M0(Long.valueOf(j));
        }
        return chat;
    }

    public final String x1() {
        TLRPC.Document L0 = L0();
        if (L0 != null) {
            return L0.mime_type;
        }
        boolean z = r1(this.k) instanceof TLRPC.TL_messageMediaInvoice;
        TLRPC.Message message = this.k;
        if (z) {
            TLRPC.WebDocument webDocument = ((TLRPC.TL_messageMediaInvoice) r1(message)).webPhoto;
            if (webDocument != null) {
                return webDocument.mime_type;
            }
            return "";
        } else if (r1(message) instanceof TLRPC.TL_messageMediaPhoto) {
            return "image/jpeg";
        } else {
            if ((r1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && r1(this.k).webpage.photo != null) {
                return "image/jpeg";
            }
            return "";
        }
    }

    public final boolean x2() {
        TLRPC.Message message;
        if (!this.G0 && !this.k2 && (message = this.k) != null) {
            if (!this.O2) {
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

    public final boolean x3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc7.x3():boolean");
    }

    public final boolean x4() {
        TLRPC.Message message = this.k;
        if (message.send_state == 1 && message.id < 0) {
            return true;
        }
        return false;
    }

    public final boolean x5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc7.x5():boolean");
    }

    public final long y0() {
        TLRPC.Peer peer = this.k.peer_id;
        if (peer instanceof TLRPC.TL_peerChat) {
            return peer.chat_id;
        }
        if (peer instanceof TLRPC.TL_peerChannel) {
            return peer.channel_id;
        }
        return 0L;
    }

    public final boolean y2() {
        TLRPC.MessageMedia messageMedia;
        if ((!this.k2 && (((messageMedia = this.k.media) != null && messageMedia.spoiler) || y5())) || H3()) {
            return true;
        }
        return false;
    }

    public final boolean y3() {
        TLRPC.Message message = this.k;
        if (message == null) {
            return false;
        }
        TLRPC.Peer peer = message.peer_id;
        TLRPC.Chat chat = null;
        if (peer != null) {
            long j = peer.channel_id;
            if (j != 0) {
                chat = x0(null, null, j);
            }
        }
        if (!(this.k.from_id instanceof TLRPC.TL_peerChannel) || !bf2.T(chat) || !chat.megagroup) {
            return false;
        }
        return true;
    }

    public final boolean y4() {
        int i;
        TLRPC.Chat M0;
        Boolean bool = this.u2;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.k != null && (((i = this.D) == 1 || i == 3 || i == 9 || i == 8 || i == 5) && !this.B0 && !this.k2 && !Y3())) {
            TLRPC.Message message = this.k;
            if (message.send_state == 0) {
                if (!message.restriction_reason.isEmpty()) {
                    for (int i2 = 0; i2 < this.k.restriction_reason.size(); i2++) {
                        TLRPC.RestrictionReason restrictionReason = this.k.restriction_reason.get(i2);
                        if ("sensitive".equals(restrictionReason.reason)) {
                            if (!"all".equals(restrictionReason.platform)) {
                                if ("android".equals(restrictionReason.platform) || "android-ios".equals(restrictionReason.platform) || "ios-android".equals(restrictionReason.platform)) {
                                    a.t();
                                    if (!l21.a()) {
                                    }
                                }
                                if ("android-all".equals(restrictionReason.platform)) {
                                }
                            }
                            this.u2 = Boolean.TRUE;
                            return true;
                        }
                    }
                }
                if (E0(this.k) < 0 && (M0 = pk7.u1(this.K1).M0(Long.valueOf(-E0(this.k)))) != null && M0.restriction_reason != null) {
                    for (int i3 = 0; i3 < M0.restriction_reason.size(); i3++) {
                        TLRPC.RestrictionReason restrictionReason2 = M0.restriction_reason.get(i3);
                        if ("sensitive".equals(restrictionReason2.reason)) {
                            if (!"all".equals(restrictionReason2.platform)) {
                                if ("android".equals(restrictionReason2.platform) || "android-ios".equals(restrictionReason2.platform) || "ios-android".equals(restrictionReason2.platform)) {
                                    a.t();
                                    if (!l21.a()) {
                                    }
                                }
                                if ("android-all".equals(restrictionReason2.platform)) {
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

    public final boolean y5() {
        if (!this.k2) {
            if (!v2()) {
                TLRPC.Message message = this.k;
                if (message instanceof TLRPC.TL_message_secret) {
                    int max = Math.max(message.ttl, r1(message).ttl_seconds);
                    if (max > 0) {
                        if ((((r1(this.k) instanceof TLRPC.TL_messageMediaPhoto) || V4(this.k) || D3(this.k)) && max <= 60) || q4()) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                } else if ((message instanceof TLRPC.TL_message) && r1(message) != null && r1(this.k).ttl_seconds != 0) {
                    if ((r1(this.k) instanceof TLRPC.TL_messageMediaPhoto) || (r1(this.k) instanceof TLRPC.TL_messageMediaDocument)) {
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

    public final boolean z() {
        if (m3(this.k)) {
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
                    arrayList.add(vf9.d(this.k.reactions.results.get(i).reaction));
                }
            }
        }
        return arrayList;
    }

    public final boolean z2() {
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

    public final boolean z3() {
        TLRPC.Message message = this.k;
        if ((message.from_id instanceof TLRPC.TL_peerUser) && !message.post) {
            return true;
        }
        return false;
    }

    public final boolean z4() {
        TLRPC.Message message = this.k;
        if (message.send_state != 0 && message.id <= 0) {
            return false;
        }
        return true;
    }

    public boolean z5() {
        TLRPC.MessageFwdHeader messageFwdHeader;
        if (this.D != 23 || q3()) {
            if (E0(this.k) != 489000) {
                boolean z = this.o2;
                TLRPC.Message message = this.k;
                int i = this.K1;
                if (z) {
                    if (message != null && message.fwd_from != null) {
                        long e = znc.h(i).e();
                        long U1 = U1(e, this.k);
                        long n = qi3.n(this.k.fwd_from.saved_from_peer);
                        if (n >= 0) {
                            n = qi3.n(this.k.fwd_from.from_id);
                        }
                        if (n == 0) {
                            if (U1 >= 0 && U1 != 2666000) {
                                return true;
                            }
                            return false;
                        } else if (U1 != n && n != e) {
                            return true;
                        } else {
                            return false;
                        }
                    }
                    return false;
                } else if (((message.flags & 4) != 0 || (q1(this) instanceof TLRPC.TL_messageMediaPaidMedia)) && (messageFwdHeader = this.k.fwd_from) != null && !messageFwdHeader.imported) {
                    TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
                    if (peer != null) {
                        TLRPC.Peer peer2 = messageFwdHeader.from_id;
                        if ((peer2 instanceof TLRPC.TL_peerChannel) && peer.channel_id == peer2.channel_id) {
                            return false;
                        }
                    }
                    if (znc.h(i).e() != E0(this.k)) {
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

    public fc7(int i, TLRPC.Message message, String str, String str2, String str3, boolean z, boolean z2, boolean z4, boolean z5) {
        this.D = 1000;
        this.U = ac2.a;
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

    public fc7(int i, TLRPC.Message message, boolean z, boolean z2) {
        this(i, message, null, null, null, null, null, z, z2, 0L);
    }

    public fc7(int i, TLRPC.Message message, fc7 fc7Var, boolean z, boolean z2) {
        this(i, message, fc7Var, null, null, null, null, z, z2, 0L);
    }

    public fc7(int i, TLRPC.Message message, AbstractMap abstractMap, AbstractMap abstractMap2, boolean z, boolean z2) {
        this(i, message, abstractMap, abstractMap2, z, z2, 0L);
    }

    public fc7(int i, TLRPC.Message message, AbstractMap abstractMap, AbstractMap abstractMap2, boolean z, boolean z2, long j) {
        this(i, message, null, abstractMap, abstractMap2, null, null, z, z2, j);
    }

    public fc7(int i, TLRPC.Message message, kp6 kp6Var, kp6 kp6Var2, boolean z, boolean z2) {
        this(i, message, null, null, null, kp6Var, kp6Var2, z, z2, 0L, false, false, false, 0);
    }

    public fc7(int i, TLRPC.Message message, fc7 fc7Var, AbstractMap abstractMap, AbstractMap abstractMap2, kp6 kp6Var, kp6 kp6Var2, boolean z, boolean z2, long j) {
        this(i, message, fc7Var, abstractMap, abstractMap2, kp6Var, kp6Var2, z, z2, j, false, false, false, 0);
    }

    public fc7(int i, TLRPC.Message message, fc7 fc7Var, AbstractMap abstractMap, AbstractMap abstractMap2, kp6 kp6Var, kp6 kp6Var2, boolean z, boolean z2, long j, boolean z4, boolean z5, boolean z6, int i2) {
        AbstractMap abstractMap3;
        kp6 kp6Var3;
        ?? r5;
        TextPaint textPaint;
        this.D = 1000;
        this.U = ac2.a;
        this.c0 = -1.0f;
        this.J0 = -1L;
        this.e1 = -1;
        this.f1 = -1L;
        this.c2 = true;
        this.j2 = new Drawable[1];
        this.L2 = false;
        this.M2 = false;
        this.N2 = false;
        p0c.N();
        this.k2 = z4;
        this.l2 = z5;
        this.o2 = z6 || E0(message) == znc.h(i).e();
        this.q2 = i2;
        this.K1 = i;
        this.k = message;
        this.C = fc7Var;
        this.T = j;
        this.n1 = !message.out && message.unread;
        TLRPC.Message message2 = message.replyMessage;
        if (message2 != null) {
            abstractMap3 = abstractMap;
            kp6Var3 = kp6Var;
            this.C = new fc7(i, message2, null, abstractMap3, abstractMap2, kp6Var3, kp6Var2, false, z2, j);
        } else {
            abstractMap3 = abstractMap;
            kp6Var3 = kp6Var;
        }
        TLRPC.Peer peer = message.from_id;
        if (peer instanceof TLRPC.TL_peerUser) {
            h2(abstractMap3, kp6Var3, peer.user_id);
        }
        if (E2(message) && (!message.voiceTranscriptionLocal || message.voiceTranscription == null)) {
            if (message.message.equals(message.voiceTranscription) && message.voiceTranscriptionFinal) {
                if (message.voiceTranscriptionWords == null) {
                    message.voiceTranscriptionWords = S5(message);
                }
            } else {
                boolean z7 = message.voiceTranscription == null;
                message.voiceTranscription = message.message;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionRated = true;
                message.voiceTranscriptionWords = S5(message);
                if (z7 && !message.voiceTranscriptionExpanded) {
                    message.voiceTranscriptionOpen = true;
                }
            }
        }
        n6(abstractMap3, abstractMap2, kp6Var3, kp6Var2);
        X5();
        if (z) {
            pk7.u1(i).l4.a(this.k);
            r5 = 0;
            s6(false);
        } else {
            r5 = 0;
        }
        u5();
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(this.k.date * 1000);
        int i3 = gregorianCalendar.get(6);
        int i4 = gregorianCalendar.get(1);
        int i5 = gregorianCalendar.get(2);
        Integer valueOf = Integer.valueOf(i4);
        Integer valueOf2 = Integer.valueOf(i5);
        Integer valueOf3 = Integer.valueOf(i3);
        Object[] objArr = new Object[3];
        objArr[r5] = valueOf;
        objArr[1] = valueOf2;
        objArr[2] = valueOf3;
        this.W = String.format("%d_%02d_%02d", objArr);
        this.X = (i3 * 1000000) + (i5 * 10000) + i4;
        Integer valueOf4 = Integer.valueOf(i4);
        Integer valueOf5 = Integer.valueOf(i5);
        Object[] objArr2 = new Object[2];
        objArr2[r5] = valueOf4;
        objArr2[1] = valueOf5;
        this.Y = String.format("%d_%02d", objArr2);
        Q(r5);
        l0();
        if (z) {
            if (r1(this.k) instanceof TLRPC.TL_messageMediaGame) {
                textPaint = p0c.r2;
            } else {
                textPaint = p0c.i2;
            }
            int[] iArr = i() ? new int[1] : null;
            CharSequence m = sy3.m(this.v, textPaint.getFontMetricsInt(), r5, iArr, r5);
            this.v = m;
            Spannable L5 = L5(m, textPaint.getFontMetricsInt());
            this.v = L5;
            if (iArr != null && iArr[r5] > 1) {
                O5(L5, iArr);
            }
            I(iArr);
            H();
            X5();
            TLRPC.Document L0 = L0();
            if (L0 != null) {
                this.H1 = os3.f(L0, p0c.Wc, 1.0f, null);
            }
        }
        this.S1 = z;
        s0(r5);
        if (z2) {
            L(true);
        }
    }

    public fc7(int i, TL_stories.StoryItem storyItem) {
        this.D = 1000;
        this.U = ac2.a;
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
