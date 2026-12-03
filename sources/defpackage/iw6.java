package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.util.LruCache;
import android.util.SparseArray;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.OpenAttachedMenuBotReceiver;
import org.telegram.messenger.OpenChatReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.WalletEngine2;
public final class iw6 extends pg0 {
    public static final Pattern U1 = Pattern.compile("\\*\\*(.+?)\\*\\*");
    public static final Pattern V1 = Pattern.compile("__(.+?)__");
    public static final Pattern W1 = Pattern.compile("\\|\\|(.+?)\\|\\|");
    public static final Pattern X1 = Pattern.compile("~~(.+?)~~");
    public static final String Y1 = "org.telegram.messenger.SHORTCUT_SHARE";
    public static volatile iw6[] Z1 = new iw6[4];
    public static final Object[] a2 = new Object[4];
    public static Paint b2;
    public static Paint c2;
    public static RectF d2;
    private static Path e2;
    public static final boolean f2;
    public static final ed6 g2;
    public static final Pattern h2;
    public final hs9 A0;
    public final HashMap A1;
    public final ArrayList B0;
    public final bm6 B1;
    public final ArrayList C0;
    public final HashMap C1;
    public boolean D0;
    public final HashSet D1;
    public TLRPC.TL_help_premiumPromo E;
    public final long[] E0;
    public boolean E1;
    public boolean F;
    public final ArrayList[] F0;
    public final ArrayList F1;
    public int G;
    public final Long[] G0;
    public final ArrayList G1;
    public final ArrayList[] H;
    public final boolean[] H0;
    public final ArrayList H1;
    public final bm6[] I;
    public final boolean[] I0;
    public boolean I1;
    public final bm6 J;
    public final HashSet J0;
    public boolean J1;
    public final bm6 K;
    public boolean K0;
    public boolean K1;
    public final ArrayList L;
    public final HashMap L0;
    public boolean L1;
    public final ArrayList M;
    public int M0;
    public TLRPC.TL_emojiList M1;
    public final bm6 N;
    public int N0;
    public TLRPC.TL_emojiList N1;
    public final ConcurrentHashMap O;
    public long O0;
    public TLRPC.TL_emojiList O1;
    public TLRPC.TL_messages_stickerSet P;
    public long P0;
    public TLRPC.TL_emojiList P1;
    public TLRPC.TL_messages_stickerSet Q;
    public long Q0;
    public boolean Q1;
    public final HashMap R;
    public ga9 R0;
    public final bm6 R1;
    public final bm6 S;
    public int S0;
    public final HashMap S1;
    public final HashSet T;
    public int T0;
    public final LruCache T1;
    public final bm6 U;
    public TLRPC.User U0;
    public final Runnable[] V;
    public TLRPC.Chat V0;
    public final boolean[] W;
    public int W0;
    public final boolean[] X;
    public final int[] X0;
    public final long[] Y;
    public final boolean[] Y0;
    public final int[] Z;
    public final ArrayList Z0;
    public long a;
    public final HashMap a0;
    public final ArrayList a1;
    public TLRPC.TL_attachMenuBots b;
    public final HashMap b0;
    public ArrayList b1;
    public boolean c;
    public final int[] c0;
    public final SparseArray[] c1;
    public boolean d;
    public bm6 d0;
    public final ArrayList d1;
    public int e;
    public HashMap e0;
    public String e1;
    public int f;
    public HashMap f0;
    public int f1;
    public final ArrayList[] g0;
    public boolean g1;
    public final ArrayList h;
    public final boolean[] h0;
    public boolean h1;
    public final boolean[] i0;
    public boolean i1;
    public ArrayList j0;
    public ArrayList j1;
    public boolean k0;
    public ArrayList k1;
    public boolean l0;
    public ArrayList l1;
    public boolean m0;
    public ArrayList m1;
    public final ArrayList n;
    public boolean n0;
    public boolean n1;
    public boolean o0;
    public boolean o1;
    public boolean p0;
    public final HashMap p1;
    public final long[] q0;
    public final bm6 q1;
    public final HashMap r;
    public final int[] r0;
    public final bm6 r1;
    public String s;
    public boolean s0;
    public SharedPreferences s1;
    public final ArrayList[] t0;
    public final bm6 t1;
    public final bm6[] u0;
    public final bm6 u1;
    public final ArrayList[] v0;
    public final bm6 v1;
    public boolean w;
    public final ArrayList[] w0;
    public final SharedPreferences w1;
    public int x;
    public final boolean[] x0;
    public boolean x1;
    public boolean y;
    public final boolean[] y0;
    public final HashMap y1;
    public TLRPC.Document z0;
    public final bm6 z1;

    static {
        for (int i = 0; i < 4; i++) {
            a2[i] = new Object();
        }
        f2 = true;
        g2 = new ed6((byte) 9);
        h2 = Pattern.compile("(?<![A-Za-z0-9_+/=:-])(?:-?[0-9]{1,10}:[0-9a-fA-F]{64}|[A-Za-z0-9_+/-]{48})(?![A-Za-z0-9_+/=:-])");
    }

    public iw6(int i) {
        super(i);
        SharedPreferences l;
        String key;
        long longValue;
        SerializedData serializedData;
        boolean z;
        int i2;
        long j;
        this.b = new TLRPC.TL_attachMenuBots();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.H = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(0), new ArrayList(), new ArrayList(), new ArrayList()};
        this.I = new bm6[]{new bm6(), new bm6(), new bm6(), new bm6(), new bm6(), new bm6()};
        this.J = new bm6();
        this.K = new bm6();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.N = new bm6();
        this.O = new ConcurrentHashMap(100, 1.0f, 1);
        this.P = null;
        this.Q = null;
        this.R = new HashMap();
        this.S = new bm6();
        this.T = new HashSet();
        this.U = new bm6();
        this.V = new Runnable[7];
        this.W = new boolean[7];
        this.X = new boolean[7];
        this.Y = new long[7];
        this.Z = new int[7];
        this.a0 = new HashMap();
        this.b0 = new HashMap();
        this.c0 = new int[7];
        this.d0 = new bm6();
        this.e0 = new HashMap();
        this.f0 = new HashMap();
        this.g0 = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList()};
        this.h0 = new boolean[9];
        this.i0 = new boolean[9];
        this.j0 = new ArrayList();
        this.q0 = new long[2];
        this.r0 = new int[2];
        this.t0 = new ArrayList[]{new ArrayList(), new ArrayList()};
        this.u0 = new bm6[]{new bm6(), new bm6()};
        this.v0 = new ArrayList[]{new ArrayList(), new ArrayList()};
        this.w0 = new ArrayList[]{new ArrayList(), new ArrayList()};
        this.x0 = new boolean[2];
        this.y0 = new boolean[2];
        this.B0 = new ArrayList();
        this.C0 = new ArrayList();
        this.E0 = new long[4];
        this.F0 = new ArrayList[4];
        this.G0 = new Long[4];
        this.H0 = new boolean[4];
        this.I0 = new boolean[4];
        this.J0 = new HashSet();
        this.L0 = new HashMap();
        this.X0 = new int[]{0, 0};
        this.Y0 = new boolean[]{false, false};
        this.Z0 = new ArrayList();
        this.a1 = new ArrayList();
        this.b1 = new ArrayList();
        this.c1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.d1 = new ArrayList();
        this.j1 = new ArrayList();
        this.k1 = new ArrayList();
        this.l1 = new ArrayList();
        this.m1 = new ArrayList();
        this.p1 = new HashMap();
        this.q1 = new bm6();
        this.r1 = new bm6();
        this.t1 = new bm6();
        this.u1 = new bm6();
        this.v1 = new bm6();
        this.y1 = new HashMap();
        this.z1 = new bm6();
        this.A1 = new HashMap();
        this.B1 = new bm6();
        this.C1 = new HashMap();
        this.D1 = new HashSet();
        this.E1 = false;
        this.F1 = new ArrayList();
        this.G1 = new ArrayList();
        this.H1 = new ArrayList();
        this.Q1 = false;
        this.R1 = new bm6();
        this.S1 = new HashMap();
        this.T1 = new LruCache(25);
        if (this.currentAccount == 0) {
            l = a.b.getSharedPreferences("drafts", 0);
            this.w1 = l;
        } else {
            l = dq1.l(new StringBuilder("drafts"), this.currentAccount, a.b, 0);
            this.w1 = l;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ?> entry : l.getAll().entrySet()) {
            try {
                key = entry.getKey();
                longValue = Utilities.A(key).longValue();
                serializedData = new SerializedData(Utilities.v((String) entry.getValue()));
            } catch (Exception unused) {
            }
            if (!key.startsWith("r_")) {
                z = key.startsWith("rt_");
                if (!z) {
                    TLRPC.DraftMessage TLdeserialize = TLRPC.DraftMessage.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                    if (TLdeserialize != null) {
                        bm6 bm6Var = (bm6) this.u1.f(longValue);
                        if (bm6Var == null) {
                            bm6Var = new bm6();
                            this.u1.k(longValue, bm6Var);
                        }
                        if (key.startsWith("t_")) {
                            j = Utilities.A(key.substring(key.lastIndexOf(95) + 1)).longValue();
                        } else {
                            j = 0;
                        }
                        bm6Var.k(j, TLdeserialize);
                    }
                    serializedData.cleanup();
                }
            } else {
                z = false;
            }
            TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            if (TLdeserialize2 != null) {
                TLdeserialize2.readAttachPath(serializedData, getUserConfig().n);
                bm6 bm6Var2 = (bm6) this.v1.f(longValue);
                if (bm6Var2 == null) {
                    bm6Var2 = new bm6();
                    this.v1.k(longValue, bm6Var2);
                }
                if (z) {
                    i2 = Utilities.z(key.substring(key.lastIndexOf(95) + 1)).intValue();
                } else {
                    i2 = 0;
                }
                bm6Var2.k(i2, TLdeserialize2);
                if (TLdeserialize2.reply_to != null) {
                    arrayList.add(TLdeserialize2);
                }
            }
            serializedData.cleanup();
        }
        if (!arrayList.isEmpty()) {
            getMessagesStorage().a.b(new xu6(this, arrayList, (byte) 1));
        }
        e1("tg_placeholders_android", false, true);
        SharedPreferences l2 = dq1.l(new StringBuilder("emojithemes_config_"), this.currentAccount, a.b, 0);
        int i3 = l2.getInt("count", 0);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new eg2(i14.b(this.currentAccount)));
        for (int i4 = 0; i4 < i3; i4++) {
            SerializedData serializedData2 = new SerializedData(Utilities.v(l2.getString("theme_" + i4, "")));
            try {
                i14 c = i14.c(this.currentAccount, TLRPC.Theme.TLdeserialize(serializedData2, serializedData2.readInt32(true), true));
                if (c.f.size() >= 4) {
                    arrayList2.add(new eg2(c));
                }
                rg2.s.b(new qv4(this, arrayList2, false, (byte) 9));
            } catch (Throwable th) {
                ve4.g(th, true);
            }
        }
        X0(false);
        I0(false);
        I0(true);
        this.A0 = new hs9(this.currentAccount);
        this.e = getMessagesController().a4.getInt("menuBotsUpdateDate", 0);
    }

    public static boolean A(int r5, java.util.ArrayList r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw6.A(int, java.util.ArrayList, boolean):boolean");
    }

    public static boolean A0(TL_aicompose.inputAiComposeStyle inputaicomposestyle) {
        if (inputaicomposestyle != null) {
            if (inputaicomposestyle.tone != null || !TextUtils.isEmpty(inputaicomposestyle.to_lang) || inputaicomposestyle.emojify) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean B0(int i, long j) {
        String str;
        if (Build.VERSION.SDK_INT >= 26) {
            if (i == 0) {
                str = "sdid_";
            } else {
                str = "bdid_";
            }
            String n = x07.n(j, str);
            List k = dqa.k(a.b);
            for (int i2 = 0; i2 < k.size(); i2++) {
                if (((xpa) k.get(i2)).b.equals(n)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharacterStyle L(CharacterStyle characterStyle, psb psbVar, psb psbVar2, boolean z) {
        psb psbVar3 = new psb(psbVar);
        if (psbVar2 != null) {
            if (z) {
                psbVar3.c(psbVar2);
            } else {
                psbVar3.a = psbVar2.a;
                psbVar3.d = psbVar2.d;
            }
        }
        if (characterStyle instanceof qsb) {
            return new qsb(psbVar3, 0);
        }
        if (characterStyle instanceof iec) {
            return new iec(((iec) characterStyle).getURL(), psbVar3);
        }
        return null;
    }

    public static boolean M(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.size() != arrayList2.size()) {
            return false;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i);
            TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList2.get(i);
            if (messageEntity.getClass() != messageEntity2.getClass() || messageEntity.offset != messageEntity2.offset || messageEntity.length != messageEntity2.length || !TextUtils.equals(messageEntity.url, messageEntity2.url) || !TextUtils.equals(messageEntity.language, messageEntity2.language) || (((messageEntity instanceof TLRPC.TL_inputMessageEntityMentionName) && ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id != ((TLRPC.TL_inputMessageEntityMentionName) messageEntity2).user_id) || (((messageEntity instanceof TLRPC.TL_messageEntityMentionName) && ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id != ((TLRPC.TL_messageEntityMentionName) messageEntity2).user_id) || ((messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) && ((TLRPC.TL_messageEntityCustomEmoji) messageEntity).document_id != ((TLRPC.TL_messageEntityCustomEmoji) messageEntity2).document_id)))) {
                return false;
            }
        }
        return true;
    }

    public static void O1(ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            if (message == null || (message instanceof TLRPC.TL_messageEmpty) || (message.action instanceof TLRPC.TL_messageActionHistoryClear)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
    }

    public static ArrayList W0(SharedPreferences sharedPreferences) {
        int i = sharedPreferences.getInt("count", 0);
        ArrayList arrayList = new ArrayList(i);
        if (i > 0) {
            for (int i2 = 0; i2 < i; i2++) {
                SerializedData serializedData = new SerializedData(Utilities.v(sharedPreferences.getString("object_" + i2, "")));
                try {
                    arrayList.add(TLRPC.Reaction.TLdeserialize(serializedData, serializedData.readInt32(true), true));
                } catch (Throwable th) {
                    ve4.g(th, true);
                }
            }
        }
        return arrayList;
    }

    public static void W1(SharedPreferences sharedPreferences, long j, ArrayList arrayList) {
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", arrayList.size());
        edit.putLong("hash", j);
        for (int i = 0; i < arrayList.size(); i++) {
            TLObject tLObject = (TLObject) arrayList.get(i);
            SerializedData serializedData = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData);
            edit.putString("object_" + i, Utilities.f(serializedData.toByteArray()));
        }
        edit.apply();
    }

    public static void a(Paint.FontMetricsInt fontMetricsInt, CharSequence charSequence, ArrayList arrayList) {
        pm[] pmVarArr;
        pm pmVar;
        if (arrayList != null) {
            Spannable spannable = (Spannable) charSequence;
            for (pm pmVar2 : (pm[]) spannable.getSpans(0, spannable.length(), pm.class)) {
                if (pmVar2 != null) {
                    spannable.removeSpan(pmVar2);
                }
            }
            for (int i = 0; i < arrayList.size(); i++) {
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i);
                if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                    int i2 = messageEntity.offset;
                    int i3 = messageEntity.length + i2;
                    if (i2 < i3 && i3 <= spannable.length()) {
                        if (tL_messageEntityCustomEmoji.document != null) {
                            pmVar = new pm(tL_messageEntityCustomEmoji.document, fontMetricsInt);
                        } else {
                            pmVar = new pm(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                        }
                        spannable.setSpan(pmVar, i2, i3, 33);
                    }
                }
            }
        }
    }

    public static TLRPC.TL_inputStickerSetID b0(TLRPC.StickerSet stickerSet) {
        if (stickerSet != null) {
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            tL_inputStickerSetID.id = stickerSet.id;
            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
            return tL_inputStickerSetID;
        }
        return null;
    }

    public static TLRPC.TL_inputStickerSetItem c0(TLRPC.Document document, String str) {
        TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
        tL_inputStickerSetItem.document = tL_inputDocument;
        tL_inputDocument.id = document.id;
        tL_inputDocument.access_hash = document.access_hash;
        tL_inputDocument.file_reference = document.file_reference;
        tL_inputStickerSetItem.emoji = str;
        return tL_inputStickerSetItem;
    }

    public static iw6 d0(int i) {
        iw6 iw6Var;
        iw6 iw6Var2 = Z1[i];
        if (iw6Var2 == null) {
            synchronized (a2) {
                iw6Var = Z1[i];
                if (iw6Var == null) {
                    iw6[] iw6VarArr = Z1;
                    iw6 iw6Var3 = new iw6(i);
                    iw6VarArr[i] = iw6Var3;
                    iw6Var = iw6Var3;
                }
            }
            return iw6Var;
        }
        return iw6Var2;
    }

    public static void e(int i, int i2, int i3, ArrayList arrayList) {
        if ((i & 256) != 0) {
            TLRPC.TL_messageEntitySpoiler tL_messageEntitySpoiler = new TLRPC.TL_messageEntitySpoiler();
            tL_messageEntitySpoiler.offset = i2;
            tL_messageEntitySpoiler.length = i3 - i2;
            arrayList.add(tL_messageEntitySpoiler);
        }
        if ((i & 1) != 0) {
            TLRPC.TL_messageEntityBold tL_messageEntityBold = new TLRPC.TL_messageEntityBold();
            tL_messageEntityBold.offset = i2;
            tL_messageEntityBold.length = i3 - i2;
            arrayList.add(tL_messageEntityBold);
        }
        if ((i & 2) != 0) {
            TLRPC.TL_messageEntityItalic tL_messageEntityItalic = new TLRPC.TL_messageEntityItalic();
            tL_messageEntityItalic.offset = i2;
            tL_messageEntityItalic.length = i3 - i2;
            arrayList.add(tL_messageEntityItalic);
        }
        if ((i & 4) != 0) {
            TLRPC.TL_messageEntityCode tL_messageEntityCode = new TLRPC.TL_messageEntityCode();
            tL_messageEntityCode.offset = i2;
            tL_messageEntityCode.length = i3 - i2;
            arrayList.add(tL_messageEntityCode);
        }
        if ((i & 8) != 0) {
            TLRPC.TL_messageEntityStrike tL_messageEntityStrike = new TLRPC.TL_messageEntityStrike();
            tL_messageEntityStrike.offset = i2;
            tL_messageEntityStrike.length = i3 - i2;
            arrayList.add(tL_messageEntityStrike);
        }
        if ((i & 16) != 0) {
            TLRPC.TL_messageEntityUnderline tL_messageEntityUnderline = new TLRPC.TL_messageEntityUnderline();
            tL_messageEntityUnderline.offset = i2;
            tL_messageEntityUnderline.length = i3 - i2;
            arrayList.add(tL_messageEntityUnderline);
        }
    }

    public static void f(defpackage.qsb r16, int r17, int r18, android.text.Spannable r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw6.f(qsb, int, int, android.text.Spannable, boolean):void");
    }

    public static void g(u87 u87Var, Spannable spannable) {
        h(u87Var.k.entities, u87Var.v, spannable, -1);
    }

    public static CharSequence g2(int i, int i2, CharSequence charSequence) {
        if (charSequence instanceof SpannableStringBuilder) {
            return charSequence.subSequence(i, i2);
        }
        if (charSequence instanceof SpannedString) {
            return ((SpannedString) charSequence).subSequence(i, i2);
        }
        return TextUtils.substring(charSequence, i, i2);
    }

    public static void h(java.util.ArrayList r19, java.lang.CharSequence r20, android.text.Spannable r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw6.h(java.util.ArrayList, java.lang.CharSequence, android.text.Spannable, int):void");
    }

    public static int h0(TLRPC.Message message) {
        if (message == null) {
            return -1;
        }
        TLRPC.MessageMedia o1 = u87.o1(message);
        if (o1 instanceof TLRPC.TL_messageMediaPoll) {
            return 8;
        }
        if (o1 instanceof TLRPC.TL_messageMediaPhoto) {
            return 0;
        }
        if (o1 instanceof TLRPC.TL_messageMediaDocument) {
            TLRPC.Document document = o1.document;
            if (document == null) {
                return -1;
            }
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            boolean z5 = false;
            boolean z6 = false;
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    z = documentAttribute.round_message;
                    z3 = !z;
                    z2 = z;
                } else if (documentAttribute instanceof TLRPC.TL_documentAttributeAnimated) {
                    z4 = true;
                } else if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    z = documentAttribute.voice;
                    z6 = !z;
                } else if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                    z5 = true;
                }
            }
            if (!z && !z2) {
                if (z3 && !z4 && !z5) {
                    return 0;
                }
                if (z5) {
                    return -1;
                }
                if (z4) {
                    return 5;
                }
                if (!z6) {
                    return 1;
                }
                return 4;
            }
            return 2;
        }
        if (!message.entities.isEmpty()) {
            for (int i2 = 0; i2 < message.entities.size(); i2++) {
                TLRPC.MessageEntity messageEntity = message.entities.get(i2);
                if ((messageEntity instanceof TLRPC.TL_messageEntityUrl) || (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) || (messageEntity instanceof TLRPC.TL_messageEntityEmail)) {
                    return 3;
                }
            }
        }
        return -1;
    }

    public static void i(TLRPC.DraftMessage draftMessage, SpannableString spannableString) {
        h(draftMessage.entities, draftMessage.message, spannableString, 264);
    }

    public static boolean j(TL_aicompose.inputAiComposeStyle inputaicomposestyle, TL_aicompose.inputAiComposeStyle inputaicomposestyle2) {
        if (!A0(inputaicomposestyle) && !A0(inputaicomposestyle2)) {
            if (inputaicomposestyle.emojify != inputaicomposestyle2.emojify || !TextUtils.equals(inputaicomposestyle.to_lang, inputaicomposestyle2.to_lang) || !TL_aicompose.InputAiComposeTone.equals(inputaicomposestyle.tone, inputaicomposestyle2.tone)) {
                return false;
            }
            return true;
        } else if (A0(inputaicomposestyle) != A0(inputaicomposestyle2)) {
            return false;
        } else {
            return true;
        }
    }

    public static TLRPC.TL_attachMenuBotIcon l0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        ArrayList<TLRPC.TL_attachMenuBotIcon> arrayList = tL_attachMenuBot.icons;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon = arrayList.get(i);
            i++;
            TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon2 = tL_attachMenuBotIcon;
            if (tL_attachMenuBotIcon2.name.equals("default_static")) {
                return tL_attachMenuBotIcon2;
            }
        }
        return null;
    }

    public static CharSequence l1(CharSequence charSequence, Pattern pattern, ArrayList arrayList, xx4 xx4Var) {
        boolean z;
        TLRPC.MessageEntity messageEntity;
        URLSpan[] uRLSpanArr;
        String str = charSequence;
        Matcher matcher = pattern.matcher(str);
        int i = 0;
        int i2 = 0;
        while (i <= matcher.regionEnd() && matcher.find(i)) {
            String group = matcher.group(1);
            if ((str instanceof Spannable) && (uRLSpanArr = (URLSpan[]) ((Spannable) str).getSpans(matcher.start() - i2, matcher.end() - i2, URLSpan.class)) != null && uRLSpanArr.length > 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                messageEntity = null;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList.get(i3);
                    if (!(messageEntity2 instanceof TLRPC.TL_messageEntityPre) && !(messageEntity2 instanceof TLRPC.TL_messageEntityCode)) {
                        if ((messageEntity2 instanceof TLRPC.TL_messageEntityUrl) || (messageEntity2 instanceof TLRPC.TL_messageEntityTonAddress)) {
                            int i4 = messageEntity2.offset + messageEntity2.length;
                            if (!pl.B1(matcher.start() - i2, matcher.start(1) - i2, messageEntity2.offset, i4)) {
                                if (!pl.B1(matcher.end(1) - i2, matcher.end() - i2, messageEntity2.offset, i4)) {
                                    continue;
                                } else if ((messageEntity2 instanceof TLRPC.TL_messageEntityUrl) && i4 == matcher.end() - i2 && matcher.end(1) - i2 > messageEntity2.offset) {
                                    messageEntity = messageEntity2;
                                }
                            }
                            z = false;
                            break;
                        }
                    } else {
                        int i5 = messageEntity2.offset;
                        if (pl.B1(matcher.start() - i2, matcher.end() - i2, i5, messageEntity2.length + i5)) {
                            z = false;
                            break;
                        }
                    }
                }
            } else {
                messageEntity = null;
            }
            if (z) {
                str = ((Object) str.subSequence(0, matcher.start() - i2)) + group + ((Object) str.subSequence(matcher.end() - i2, str.length()));
                TLRPC.MessageEntity messageEntity3 = (TLRPC.MessageEntity) xx4Var.j(null);
                messageEntity3.offset = matcher.start() - i2;
                int length = group.length();
                messageEntity3.length = length;
                int i6 = messageEntity3.offset;
                int i7 = length + i6;
                int size = arrayList.size();
                for (int i8 = 0; i8 < size; i8++) {
                    TLRPC.MessageEntity messageEntity4 = (TLRPC.MessageEntity) arrayList.get(i8);
                    int i9 = messageEntity4.offset;
                    if (i9 > i7) {
                        messageEntity4.offset = i9 - 4;
                    } else if (i9 > i6) {
                        messageEntity4.offset = i9 - 2;
                    }
                }
                if (messageEntity != null) {
                    messageEntity.length -= matcher.end() - matcher.end(1);
                    String substring = matcher.group().substring(matcher.end(1) - matcher.start());
                    String str2 = messageEntity.url;
                    if (str2 != null && str2.endsWith(substring)) {
                        String str3 = messageEntity.url;
                        messageEntity.url = str3.substring(0, str3.length() - substring.length());
                    }
                }
                arrayList.add(messageEntity3);
                i2 += (matcher.end() - matcher.start()) - group.length();
                i = matcher.end();
            } else {
                i = matcher.start() + 1;
            }
        }
        return str;
    }

    public static void o1(ImageReceiver imageReceiver, er5 er5Var, String str) {
        if (!hc6.e(8200)) {
            return;
        }
        imageReceiver.w1 = "preload";
        imageReceiver.T(0);
        imageReceiver.d0(er5Var, str, null, null, 0, 11);
    }

    public static long p(int i, ArrayList arrayList) {
        long j = 0;
        if (arrayList == null) {
            return 0L;
        }
        int min = Math.min(i, arrayList.size());
        for (int i2 = 0; i2 < min; i2++) {
            TLRPC.Document document = (TLRPC.Document) arrayList.get(i2);
            if (document != null) {
                j = r(j, document.id);
            }
        }
        return j;
    }

    public static long r(long j, long j2) {
        long j3 = j ^ (j >>> 21);
        long j4 = j3 ^ (j3 << 35);
        return (j4 ^ (j4 >>> 4)) + j2;
    }

    public static long r0(TLRPC.Document document) {
        if (document == null) {
            return -1L;
        }
        for (int i = 0; i < document.attributes.size(); i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) || (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji)) {
                TLRPC.InputStickerSet inputStickerSet = documentAttribute.stickerset;
                if (!(inputStickerSet instanceof TLRPC.TL_inputStickerSetID)) {
                    return -1L;
                }
                return inputStickerSet.id;
            }
        }
        return -1L;
    }

    public static long s(ArrayList arrayList) {
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null) {
                TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) arrayList.get(i)).set;
                if (!stickerSet.archived) {
                    j = r(j, stickerSet.hash);
                }
            }
        }
        return j;
    }

    public static boolean t(TLRPC.Message message) {
        boolean z = message instanceof TLRPC.TL_message_secret;
        if (z && (((u87.o1(message) instanceof TLRPC.TL_messageMediaPhoto) || u87.L4(message) || u87.u3(message)) && u87.o1(message).ttl_seconds != 0 && u87.o1(message).ttl_seconds <= 60)) {
            return false;
        }
        if ((!z && (message instanceof TLRPC.TL_message) && (((u87.o1(message) instanceof TLRPC.TL_messageMediaPhoto) || (u87.o1(message) instanceof TLRPC.TL_messageMediaDocument)) && u87.o1(message).ttl_seconds != 0)) || h0(message) == -1) {
            return false;
        }
        return true;
    }

    public static ArrayList u0(ArrayList arrayList, CharSequence charSequence, int i) {
        int i2;
        int i3;
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null && !arrayList.isEmpty() && charSequence != null && charSequence.length() != 0 && arrayList.size() <= 1000) {
            ArrayList arrayList3 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i5);
                if (messageEntity != null) {
                    arrayList3.add(messageEntity);
                }
            }
            Collections.sort(arrayList3, new ed6((byte) 7));
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int[] iArr = new int[arrayList3.size() << 1];
            int size2 = arrayList3.size();
            int i6 = 0;
            for (int i7 = 0; i7 < size2; i7++) {
                TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList3.get(i7);
                if (messageEntity2.length > 0 && (i2 = messageEntity2.offset) >= 0 && i2 < charSequence.length()) {
                    int i8 = messageEntity2.offset;
                    int min = Math.min(messageEntity2.length, charSequence.length() - i8) + i8;
                    if (!(messageEntity2 instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                        ?? obj = new Object();
                        obj.b = i8;
                        obj.c = min;
                        if (messageEntity2 instanceof TLRPC.TL_messageEntitySpoiler) {
                            i3 = 256;
                            obj.a = 256;
                        } else if (messageEntity2 instanceof TLRPC.TL_messageEntityStrike) {
                            i3 = 8;
                            obj.a = 8;
                        } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUnderline) {
                            i3 = 16;
                            obj.a = 16;
                        } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBold) {
                            obj.a = 1;
                            i3 = 1;
                        } else if (messageEntity2 instanceof TLRPC.TL_messageEntityItalic) {
                            i3 = 2;
                            obj.a = 2;
                        } else if (!(messageEntity2 instanceof TLRPC.TL_messageEntityCode) && !(messageEntity2 instanceof TLRPC.TL_messageEntityPre)) {
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                obj.a = 64;
                                obj.d = messageEntity2;
                            } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                obj.a = 64;
                                obj.d = messageEntity2;
                            } else {
                                i3 = 128;
                                obj.a = 128;
                                obj.d = messageEntity2;
                            }
                            i3 = 64;
                        } else {
                            i3 = 4;
                            obj.a = 4;
                        }
                        if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                            i3 |= 1024;
                            obj.a = i3;
                        }
                        obj.a = i3 & i;
                        arrayList4.add(obj);
                        int i9 = i6 + 1;
                        iArr[i6] = i8;
                        i6 += 2;
                        iArr[i9] = min;
                    }
                }
            }
            if (i6 != 0) {
                Arrays.sort(iArr, 0, i6);
                int i10 = 0;
                loop2: while (i10 < i6) {
                    int i11 = iArr[i10];
                    while (i10 < i6) {
                        int i12 = iArr[i10];
                        if (i12 == i11) {
                            i10++;
                        } else {
                            int size3 = arrayList4.size();
                            psb psbVar = null;
                            int i13 = Integer.MIN_VALUE;
                            int i14 = i4;
                            while (i14 < size3) {
                                psb psbVar2 = (psb) arrayList4.get(i14);
                                if (psbVar2.b <= i11) {
                                    psbVar = psbVar;
                                    if (psbVar2.c >= i12) {
                                        if (psbVar == null) {
                                            ?? obj2 = new Object();
                                            obj2.b = i11;
                                            obj2.c = i12;
                                            psbVar = obj2;
                                        }
                                        psbVar.a |= psbVar2.a;
                                        TLRPC.MessageEntity messageEntity3 = psbVar2.d;
                                        if (messageEntity3 != null && (psbVar.d == null || psbVar2.b > i13)) {
                                            psbVar.d = messageEntity3;
                                            i13 = psbVar2.b;
                                        }
                                    }
                                }
                                i14++;
                                psbVar = psbVar;
                            }
                            if (psbVar != null) {
                                if (!arrayList2.isEmpty()) {
                                    psb psbVar3 = (psb) a10.g(1, arrayList2);
                                    if (psbVar3.c == psbVar.b && psbVar3.a == psbVar.a && psbVar3.d == psbVar.d) {
                                        psbVar3.c = psbVar.c;
                                    }
                                }
                                if (arrayList2.size() >= 1000) {
                                    arrayList2.clear();
                                    return arrayList2;
                                }
                                arrayList2.add(psbVar);
                            }
                            i4 = 0;
                        }
                    }
                    break loop2;
                }
            }
        }
        return arrayList2;
    }

    public static boolean v(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLObject tLObject) {
        TLRPC.User user;
        TLRPC.Chat chat = null;
        if (tLObject instanceof TLRPC.User) {
            user = (TLRPC.User) tLObject;
        } else {
            user = null;
        }
        if (tLObject instanceof TLRPC.Chat) {
            chat = (TLRPC.Chat) tLObject;
        }
        ArrayList<TLRPC.AttachMenuPeerType> arrayList = tL_attachMenuBot.peer_types;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.AttachMenuPeerType attachMenuPeerType = arrayList.get(i);
            i++;
            TLRPC.AttachMenuPeerType attachMenuPeerType2 = attachMenuPeerType;
            if (!(attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypeSameBotPM) || user == null || !user.bot || user.id != tL_attachMenuBot.bot_id) {
                if (!(attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypeBotPM) || user == null || !user.bot || user.id == tL_attachMenuBot.bot_id) {
                    if (!(attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypePM) || user == null || user.bot) {
                        if (!(attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypeChat) || chat == null || oe2.V(chat)) {
                            if ((attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypeBroadcast) && chat != null && oe2.V(chat)) {
                                return true;
                            }
                        } else {
                            return true;
                        }
                    } else {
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

    public static String y0(TLRPC.InputStickerSet inputStickerSet) {
        if (inputStickerSet instanceof TLRPC.TL_inputStickerSetID) {
            return "id" + inputStickerSet.id + "access_hash" + inputStickerSet.access_hash;
        } else if (inputStickerSet instanceof TLRPC.TL_inputStickerSetShortName) {
            return "short" + inputStickerSet.short_name;
        } else if (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty) {
            return "empty";
        } else {
            if (inputStickerSet instanceof TLRPC.TL_inputStickerSetAnimatedEmoji) {
                return "animatedEmoji";
            }
            if (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmojiGenericAnimations) {
                return "emojiGenericAnimations";
            }
            if (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmojiChannelDefaultStatuses) {
                return "emojiChannelDefaultStatuses";
            }
            if (inputStickerSet instanceof TLRPC.TL_inputStickerSetDice) {
                return "dice" + ((TLRPC.TL_inputStickerSetDice) inputStickerSet).emoticon;
            } else if (inputStickerSet instanceof TLRPC.TL_inputStickerSetPremiumGifts) {
                return "premiumGifts";
            } else {
                if (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmojiDefaultTopicIcons) {
                    return "defaultTopicIcons";
                }
                if (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmojiDefaultStatuses) {
                    return "emojiDefaultStatuses";
                }
                if (inputStickerSet instanceof TLRPC.TL_inputStickerSetTonGifts) {
                    return "tonGifts";
                }
                return "null";
            }
        }
    }

    public final void A1(int i, ArrayList arrayList, boolean z, int i2, final boolean z2) {
        final iw6 iw6Var;
        final int i3;
        final ArrayList arrayList2;
        final boolean z3;
        final int i4;
        if (arrayList != null) {
            iw6Var = this;
            i3 = i;
            arrayList2 = arrayList;
            z3 = z;
            i4 = i2;
            getMessagesStorage().a.b(new Runnable() {
                @Override
                public final void run() {
                    int i5;
                    int i6;
                    iw6 iw6Var2 = iw6.this;
                    ArrayList arrayList3 = arrayList2;
                    try {
                        SQLiteDatabase sQLiteDatabase = iw6Var2.getMessagesStorage().b;
                        boolean z4 = z3;
                        byte b = i3;
                        if (z4) {
                            i5 = iw6Var2.getMessagesController().a3;
                        } else if (b != 3 && b != 7) {
                            if (b == 2) {
                                i5 = iw6Var2.getMessagesController().Z2;
                            } else {
                                i5 = iw6Var2.getMessagesController().Y2;
                            }
                        } else {
                            i5 = 200;
                        }
                        sQLiteDatabase.beginTransaction();
                        SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO web_recent_v3 VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        int size = arrayList3.size();
                        if (z4) {
                            i6 = 2;
                        } else if (b == 0) {
                            i6 = 3;
                        } else if (b == 1) {
                            i6 = 4;
                        } else if (b == 3) {
                            i6 = 6;
                        } else if (b == 5) {
                            i6 = 7;
                        } else if (b == 7) {
                            i6 = 8;
                        } else {
                            i6 = 5;
                        }
                        boolean z5 = z2;
                        if (z5) {
                            sQLiteDatabase.executeFast("DELETE FROM web_recent_v3 WHERE type = " + i6).stepThis().dispose();
                        }
                        int i7 = 0;
                        while (i7 < size && i7 != i5) {
                            TLRPC.Document document = (TLRPC.Document) arrayList3.get(i7);
                            executeFast.requery();
                            StringBuilder sb = new StringBuilder();
                            sb.append("");
                            int i8 = i7;
                            sb.append(document.id);
                            executeFast.bindString(1, sb.toString());
                            executeFast.bindInteger(2, i6);
                            executeFast.bindString(3, "");
                            executeFast.bindString(4, "");
                            executeFast.bindString(5, "");
                            executeFast.bindInteger(6, 0);
                            executeFast.bindInteger(7, 0);
                            executeFast.bindInteger(8, 0);
                            int i9 = i4;
                            if (i9 == 0) {
                                i9 = size - i8;
                            }
                            executeFast.bindInteger(9, i9);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(document.getObjectSize());
                            document.serializeToStream(nativeByteBuffer);
                            executeFast.bindByteBuffer(10, nativeByteBuffer);
                            executeFast.step();
                            nativeByteBuffer.reuse();
                            i7 = i8 + 1;
                        }
                        executeFast.dispose();
                        sQLiteDatabase.commitTransaction();
                        if (!z5 && arrayList3.size() >= i5) {
                            sQLiteDatabase.beginTransaction();
                            while (i5 < arrayList3.size()) {
                                sQLiteDatabase.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + ((TLRPC.Document) arrayList3.get(i5)).id + "' AND type = " + i6).stepThis().dispose();
                                i5++;
                            }
                            sQLiteDatabase.commitTransaction();
                        }
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                }
            });
        } else {
            iw6Var = this;
            i3 = i;
            arrayList2 = arrayList;
            z3 = z;
            i4 = i2;
        }
        if (i4 == 0) {
            pl.e3(new aw6(iw6Var, z3, i3, arrayList2));
        }
    }

    public final void B() {
        if (getUserConfig().c0 != null) {
            String str = getUserConfig().c0;
            TLRPC.TL_messages_stickerSet q0 = q0(str);
            if (q0 == null) {
                q0 = o0(str);
            }
            if (q0 == null) {
                d0(this.currentAccount).e1(str, false, true);
            }
        }
        if (!this.m0 && System.currentTimeMillis() - getUserConfig().g0 >= 86400000) {
            this.m0 = true;
            TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
            tL_messages_getStickerSet.stickerset = new TLRPC.TL_inputStickerSetPremiumGifts();
            getConnectionsManager().sendRequest(tL_messages_getStickerSet, new et6(this, (byte) 5));
        }
    }

    public final void B1(int i, ArrayList arrayList, boolean z, int i2, long j, Runnable runnable) {
        pl.e3(new fn3(this, i, (byte) 24));
        Utilities.d.b(new tl2(this, z, arrayList, i2, j, i, runnable));
    }

    public final void C() {
        if (!this.w && Math.abs((System.currentTimeMillis() / 1000) - this.x) >= 3600) {
            V0(true, null);
        }
    }

    public final boolean C0(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList[] arrayListArr = this.g0;
            if (i >= arrayListArr[2].size()) {
                return false;
            }
            TLRPC.Document document2 = (TLRPC.Document) arrayListArr[2].get(i);
            if (document2.id == document.id && document2.dc_id == document.dc_id) {
                return true;
            }
            i++;
        }
    }

    public final void C1(long j, long j2, TLRPC.DraftMessage draftMessage) {
        TL_aicompose.inputAiComposeStyle inputaicomposestyle;
        if (draftMessage != null && (inputaicomposestyle = draftMessage.ai_style) != null) {
            G1(j, inputaicomposestyle);
        } else if (j2 == 0) {
            G1(j, null);
        }
    }

    public final void D(int i) {
        if (!this.W[i]) {
            if (!this.X[i] || Math.abs((System.currentTimeMillis() / 1000) - this.Z[i]) >= 3600) {
                c1(i, true, false);
            }
        }
    }

    public final boolean D0(long j, boolean z) {
        if (this.K.h(j) >= 0 || (z && this.L.contains(Long.valueOf(j)))) {
            if (z && this.M.contains(Long.valueOf(j))) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final void D1(e eVar, boolean z, int i, TLRPC.TL_messages_stickerSetInstallResultArchive tL_messages_stickerSetInstallResultArchive) {
        e eVar2;
        int size = tL_messages_stickerSetInstallResultArchive.sets.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.K.l(tL_messages_stickerSetInstallResultArchive.sets.get(i2).set.id);
        }
        F0(i, false);
        getNotificationCenter().k(es7.Y0, tL_messages_stickerSetInstallResultArchive.sets);
        if (eVar != null && eVar.getParentActivity() != null) {
            Activity parentActivity = eVar.getParentActivity();
            if (z) {
                eVar2 = eVar;
            } else {
                eVar2 = null;
            }
            ArrayList<TLRPC.StickerSetCovered> arrayList = tL_messages_stickerSetInstallResultArchive.sets;
            ?? alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            TLRPC.StickerSetCovered stickerSetCovered = arrayList.get(0);
            boolean z2 = stickerSetCovered.set.masks;
            qd qdVar = alertDialog$Builder.a;
            if (z2) {
                alertDialog$Builder.d = true;
                qdVar.S = qf6.M0(2131754116, null);
            } else {
                alertDialog$Builder.d = false;
                qdVar.S = qf6.M0(2131754111, null);
            }
            alertDialog$Builder.c = new ArrayList(arrayList);
            alertDialog$Builder.e = eVar2;
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(parentActivity);
            uub.X(textView, wtb.G6, null);
            textView.setGravity(sye.y());
            textView.setTextSize(1, 16.0f);
            textView.setPadding(pl.M(23.0f), pl.M(10.0f), pl.M(23.0f), 0);
            if (stickerSetCovered.set.masks) {
                textView.setText(qf6.M0(2131754117, null));
            } else {
                textView.setText(qf6.M0(2131754112, null));
            }
            linearLayout.addView(textView, sye.o(-2, -2));
            mc9 mc9Var = new mc9(parentActivity, null);
            qdVar.getContext();
            mc9Var.setLayoutManager(new w86(1, false));
            mc9Var.setAdapter(new oab(alertDialog$Builder, parentActivity));
            mc9Var.setVerticalScrollBarEnabled(false);
            mc9Var.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
            mc9Var.setGlowColor(-657673);
            linearLayout.addView(mc9Var, sye.k(0.0f, 10.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(qf6.M0(2131751998, null), new cqa((byte) 12));
            if (eVar2 != null) {
                alertDialog$Builder.j(qf6.M0(2131745207, null), new xoa(alertDialog$Builder, (byte) 15));
            }
            eVar.showDialog(qdVar);
        }
    }

    public final void E() {
        if (getUserConfig().d0 != null) {
            String str = getUserConfig().d0;
            TLRPC.TL_messages_stickerSet q0 = q0(str);
            if (q0 == null) {
                q0 = o0(str);
            }
            if (q0 == null) {
                d0(this.currentAccount).e1(str, false, true);
            }
        }
        if (!this.n0 && System.currentTimeMillis() - getUserConfig().h0 >= 86400000) {
            this.n0 = true;
            TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
            tL_messages_getStickerSet.stickerset = new TLRPC.TL_inputStickerSetTonGifts();
            getConnectionsManager().sendRequest(tL_messages_getStickerSet, new et6(this, (byte) 9));
        }
    }

    public final void E0(java.util.ArrayList r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw6.E0(java.util.ArrayList, boolean):void");
    }

    public final void E1(long j, long j2, dw6 dw6Var) {
        SharedPreferences l = dq1.l(new StringBuilder("2voicedrafts_"), this.currentAccount, a.b, 0);
        long hash = Objects.hash(Long.valueOf(j), Long.valueOf(j2));
        String str = hash + "";
        if (dw6Var == null) {
            l.edit().remove(str).apply();
            this.R1.l(hash);
            return;
        }
        l.edit().putString(str, dw6Var.toString()).apply();
        this.R1.k(hash, dw6Var);
    }

    public final void F(long j, long j2, boolean z) {
        TLRPC.DraftMessage draftMessage;
        bm6 bm6Var = this.u1;
        bm6 bm6Var2 = (bm6) bm6Var.f(j);
        if (bm6Var2 != null) {
            draftMessage = (TLRPC.DraftMessage) bm6Var2.f(j2);
        } else {
            draftMessage = null;
        }
        if (draftMessage != null) {
            if (!z) {
                bm6 bm6Var3 = (bm6) bm6Var.f(j);
                if (bm6Var3 != null) {
                    bm6Var3.l(j2);
                    if (bm6Var3.m() == 0) {
                        bm6Var.l(j);
                    }
                }
                bm6 bm6Var4 = this.v1;
                bm6 bm6Var5 = (bm6) bm6Var4.f(j);
                if (bm6Var5 != null) {
                    bm6Var5.l(j2);
                    if (bm6Var5.m() == 0) {
                        bm6Var4.l(j);
                    }
                }
                int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                SharedPreferences sharedPreferences = this.w1;
                if (i == 0) {
                    sharedPreferences.edit().remove(String.valueOf(j)).remove("r_" + j).commit();
                    getMessagesController().i5(null);
                    getNotificationCenter().k(es7.r, new Object[0]);
                    return;
                }
                SharedPreferences.Editor edit = sharedPreferences.edit();
                StringBuilder o = op8.o(j, "t_", "_");
                o.append(j2);
                SharedPreferences.Editor remove = edit.remove(o.toString());
                StringBuilder o2 = op8.o(j, "rt_", "_");
                o2.append(j2);
                remove.remove(o2.toString()).commit();
                return;
            }
            TLRPC.InputReplyTo inputReplyTo = draftMessage.reply_to;
            if (inputReplyTo != null) {
                if (inputReplyTo.reply_to_msg_id != 0) {
                    inputReplyTo.reply_to_msg_id = 0;
                } else {
                    return;
                }
            }
            draftMessage.flags &= -2;
            U1(j, j2, draftMessage.message, draftMessage.entities, null, null, null, 0L, draftMessage.no_webpage, true, null);
        }
    }

    public final void F0(int i, boolean z) {
        boolean z2;
        boolean z3 = true;
        if (z) {
            int i2 = ah7.s1(this.currentAccount).Z3.getInt("archivedStickersCount" + i, -1);
            if (i2 == -1) {
                F0(i, false);
                return;
            }
            this.c0[i] = i2;
            getNotificationCenter().k(es7.Z0, Integer.valueOf(i));
            return;
        }
        TLRPC.TL_messages_getArchivedStickers tL_messages_getArchivedStickers = new TLRPC.TL_messages_getArchivedStickers();
        tL_messages_getArchivedStickers.limit = 0;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        tL_messages_getArchivedStickers.masks = z2;
        if (i != 5) {
            z3 = false;
        }
        tL_messages_getArchivedStickers.emojis = z3;
        getConnectionsManager().sendRequest(tL_messages_getArchivedStickers, new k32(this, i, (byte) 2));
    }

    public final void F1(TLRPC.TL_emojiStatus tL_emojiStatus) {
        ArrayList<TLRPC.EmojiStatus>[] arrayListArr = this.F0;
        if (arrayListArr[0] != null) {
            long j = tL_emojiStatus.document_id;
            int i = 0;
            while (i < arrayListArr[0].size()) {
                if ((arrayListArr[0].get(i) instanceof TLRPC.TL_emojiStatus) && ((TLRPC.TL_emojiStatus) arrayListArr[0].get(i)).document_id == j) {
                    arrayListArr[0].remove(i);
                    i--;
                }
                i++;
            }
            arrayListArr[0].add(0, tL_emojiStatus);
            while (arrayListArr[0].size() > 50) {
                en4.v(1, arrayListArr[0]);
            }
            TL_account.TL_emojiStatuses tL_emojiStatuses = new TL_account.TL_emojiStatuses();
            tL_emojiStatuses.hash = this.E0[0];
            tL_emojiStatuses.statuses = arrayListArr[0];
            getMessagesStorage().a.b(new le4(this, 0, tL_emojiStatuses, (byte) 7));
        }
    }

    public final void G(boolean z) {
        this.u1.b();
        this.v1.b();
        this.t1.b();
        this.w1.edit().clear().commit();
        if (z) {
            getMessagesController().i5(null);
            getNotificationCenter().k(es7.r, new Object[0]);
        }
    }

    public final void G0() {
        H0(false, true, null);
    }

    public final void G1(long j, TL_aicompose.inputAiComposeStyle inputaicomposestyle) {
        k();
        if (A0(inputaicomposestyle)) {
            inputaicomposestyle = null;
        }
        bm6 bm6Var = this.r1;
        if (j((TL_aicompose.inputAiComposeStyle) bm6Var.f(j), inputaicomposestyle)) {
            return;
        }
        SharedPreferences.Editor edit = k().edit();
        if (inputaicomposestyle == null) {
            bm6Var.l(j);
            edit.remove(String.valueOf(j));
        } else {
            bm6Var.k(j, inputaicomposestyle);
            try {
                SerializedData serializedData = new SerializedData(inputaicomposestyle.getObjectSize());
                inputaicomposestyle.serializeToStream(serializedData);
                edit.putString(String.valueOf(j), Utilities.f(serializedData.toByteArray()));
                serializedData.cleanup();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        edit.apply();
        getNotificationCenter().k(es7.X5, Long.valueOf(j));
    }

    public final void H() {
        this.j1.clear();
        this.k1.clear();
        this.l1.clear();
        this.m1.clear();
        getNotificationCenter().k(es7.S0, new Object[0]);
        getNotificationCenter().k(es7.T0, new Object[0]);
        getNotificationCenter().k(es7.U0, new Object[0]);
        getNotificationCenter().k(es7.V0, new Object[0]);
        getMessagesStorage().a.b(new ht6(this, (byte) 17));
        o();
    }

    public final void H0(boolean z, boolean z2, d05 d05Var) {
        long j;
        this.c = true;
        if (z) {
            getMessagesStorage().a.b(new ht6(this, (byte) 16));
            return;
        }
        TLRPC.TL_messages_getAttachMenuBots tL_messages_getAttachMenuBots = new TLRPC.TL_messages_getAttachMenuBots();
        if (z2) {
            j = 0;
        } else {
            j = this.a;
        }
        tL_messages_getAttachMenuBots.hash = j;
        getConnectionsManager().sendRequest(tL_messages_getAttachMenuBots, new qy3(this, d05Var, (byte) 26));
    }

    public final void H1(long j, TL_bots.BotInfo botInfo) {
        if (botInfo == null) {
            return;
        }
        this.y1.put(botInfo.user_id + "_" + j, botInfo);
        getMessagesStorage().a.b(new lg2(this, botInfo, j, (byte) 29));
    }

    public final boolean I(long j) {
        for (int i = 0; i < this.j1.size(); i++) {
            if (vh3.n(((TLRPC.TL_topPeer) this.j1.get(i)).peer) == j) {
                return true;
            }
        }
        return false;
    }

    public final void I0(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw6.I0(boolean):void");
    }

    public final void I1(oj7 oj7Var, TLRPC.Message message) {
        SQLiteCursor queryFinalized;
        SQLitePreparedStatement executeFast;
        if (oj7Var != null) {
            try {
                int i = 0;
                if (oj7Var.b != 0) {
                    SQLiteDatabase sQLiteDatabase = getMessagesStorage().b;
                    Locale locale = Locale.US;
                    long j = oj7Var.a;
                    long j2 = oj7Var.b;
                    queryFinalized = sQLiteDatabase.queryFinalized("SELECT mid FROM bot_keyboard_topics WHERE uid = " + j + " AND tid = " + j2, new Object[0]);
                } else {
                    SQLiteDatabase sQLiteDatabase2 = getMessagesStorage().b;
                    Locale locale2 = Locale.US;
                    long j3 = oj7Var.a;
                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT mid FROM bot_keyboard WHERE uid = " + j3, new Object[0]);
                }
                if (queryFinalized.next()) {
                    i = queryFinalized.intValue(0);
                }
                queryFinalized.dispose();
                if (i >= message.id && !u87.g3(i) && !u87.g3(message.id)) {
                    return;
                }
                if (oj7Var.b != 0) {
                    executeFast = getMessagesStorage().b.executeFast("REPLACE INTO bot_keyboard_topics VALUES(?, ?, ?, ?)");
                } else {
                    executeFast = getMessagesStorage().b.executeFast("REPLACE INTO bot_keyboard VALUES(?, ?, ?)");
                }
                executeFast.requery();
                u87.r5(message);
                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message.getObjectSize());
                message.serializeToStream(nativeByteBuffer);
                int i2 = (oj7Var.b > 0L ? 1 : (oj7Var.b == 0L ? 0 : -1));
                long j4 = oj7Var.a;
                if (i2 != 0) {
                    executeFast.bindLong(1, j4);
                    executeFast.bindLong(2, oj7Var.b);
                    executeFast.bindInteger(3, message.id);
                    executeFast.bindByteBuffer(4, nativeByteBuffer);
                } else {
                    executeFast.bindLong(1, j4);
                    executeFast.bindInteger(2, message.id);
                    executeFast.bindByteBuffer(3, nativeByteBuffer);
                }
                executeFast.step();
                nativeByteBuffer.reuse();
                executeFast.dispose();
                pl.e3(new vt6(this, oj7Var, message));
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public final Intent J(long j) {
        if (j != 0) {
            Intent intent = new Intent(a.b, OpenAttachedMenuBotReceiver.class);
            if (vh3.D(j)) {
                intent.putExtra("botId", j);
                intent.putExtra("currentAccount", this.currentAccount);
                StringBuilder sb = new StringBuilder("com.tmessages.openshortcutbot");
                int i = OpenAttachedMenuBotReceiver.a;
                sb.append(j);
                intent.setAction(sb.toString());
                intent.addFlags(67108864);
                return intent;
            }
            return null;
        }
        return null;
    }

    public final void J0(long j, long j2, boolean z, int i, bd7 bd7Var) {
        if (z) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) this.y1.get(j + "_" + j2);
            if (botInfo != null) {
                getNotificationCenter().k(es7.D0, botInfo, Integer.valueOf(i));
                return;
            }
        }
        getMessagesStorage().a.b(new zd2(this, j, j2, bd7Var, i, (byte) 1));
    }

    public final void J1(String str, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        getMessagesStorage().a.b(new w76(this, tL_messages_stickerSet, str, i, (byte) 3));
    }

    public final Intent K(long j) {
        Intent intent = new Intent(a.b, OpenChatReceiver.class);
        if (vh3.B(j)) {
            int i = (int) (4294967295L & j);
            intent.putExtra("encId", i);
            if (getMessagesController().a1(Integer.valueOf(i)) == null) {
                return null;
            }
        } else if (vh3.D(j)) {
            intent.putExtra("userId", j);
        } else if (!vh3.y(j)) {
            return null;
        } else {
            intent.putExtra("chatId", -j);
        }
        intent.putExtra("currentAccount", this.currentAccount);
        intent.setAction("com.tmessages.openchat" + j);
        intent.addFlags(67108864);
        return intent;
    }

    public final TL_bots.BotInfo K0(long j, long j2) {
        TL_bots.BotInfo botInfo;
        NativeByteBuffer byteBufferValue;
        SQLiteDatabase sQLiteDatabase = getMessagesStorage().b;
        Locale locale = Locale.US;
        StringBuilder o = op8.o(j, "SELECT info FROM bot_info_v2 WHERE uid = ", " AND dialogId = ");
        o.append(j2);
        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized(o.toString(), new Object[0]);
        if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
            botInfo = TL_bots.BotInfo.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
            byteBufferValue.reuse();
        } else {
            botInfo = null;
        }
        queryFinalized.dispose();
        return botInfo;
    }

    public final void K1(final boolean z, ArrayList arrayList, final ArrayList arrayList2, final int i, final long j, final boolean z2) {
        ArrayList arrayList3;
        if (arrayList != null) {
            arrayList3 = new ArrayList(arrayList);
        } else {
            arrayList3 = null;
        }
        final ArrayList arrayList4 = arrayList3;
        getMessagesStorage().a.b(new Runnable() {
            @Override
            public final void run() {
                int i2;
                int i3;
                ArrayList arrayList5 = arrayList2;
                long j2 = j;
                boolean z3 = z2;
                iw6 iw6Var = iw6.this;
                ArrayList arrayList6 = arrayList4;
                boolean z4 = z;
                int i4 = i;
                try {
                    if (arrayList6 != null) {
                        SQLitePreparedStatement executeFast = iw6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_featured VALUES(?, ?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        int i5 = 4;
                        for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                            i5 += ((TLRPC.StickerSetCovered) arrayList6.get(i6)).getObjectSize();
                        }
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(i5);
                        NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer((arrayList5.size() << 3) + 4);
                        nativeByteBuffer.writeInt32(arrayList6.size());
                        for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                            ((TLRPC.StickerSetCovered) arrayList6.get(i7)).serializeToStream(nativeByteBuffer);
                        }
                        nativeByteBuffer2.writeInt32(arrayList5.size());
                        for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                            nativeByteBuffer2.writeInt64(((Long) arrayList5.get(i8)).longValue());
                        }
                        if (z4) {
                            i3 = 2;
                        } else {
                            i3 = 1;
                        }
                        executeFast.bindInteger(1, i3);
                        executeFast.bindByteBuffer(2, nativeByteBuffer);
                        executeFast.bindByteBuffer(3, nativeByteBuffer2);
                        executeFast.bindInteger(4, i4);
                        executeFast.bindLong(5, j2);
                        executeFast.bindInteger(6, z3 ? 1 : 0);
                        executeFast.bindInteger(7, z4 ? 1 : 0);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        nativeByteBuffer2.reuse();
                        executeFast.dispose();
                        return;
                    }
                    SQLitePreparedStatement executeFast2 = iw6Var.getMessagesStorage().b.executeFast("UPDATE stickers_featured SET date = ? WHERE id = ? AND emoji = ?");
                    executeFast2.requery();
                    executeFast2.bindInteger(1, i4);
                    if (z4) {
                        i2 = 2;
                    } else {
                        i2 = 1;
                    }
                    executeFast2.bindInteger(2, i2);
                    executeFast2.bindInteger(3, z4 ? 1 : 0);
                    executeFast2.step();
                    executeFast2.dispose();
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
        });
    }

    public final void L0(oj7 oj7Var, boolean z) {
        TLRPC.Message message = (TLRPC.Message) this.A1.get(oj7Var);
        if (message != null) {
            getNotificationCenter().k(es7.G0, message, oj7Var);
        } else {
            getMessagesStorage().a.b(new tv6(this, oj7Var, z, (byte) 0));
        }
    }

    public final void L1(int i, int i2, long j, long j2) {
        getMessagesStorage().a.b(new i55(this, j2, j, i, i2, (byte) 1));
    }

    public final void M0() {
        if (!getUserConfig().w && !this.x1) {
            this.x1 = true;
            getConnectionsManager().sendRequest(new TLRPC.TL_messages_getAllDrafts(), new et6(this, (byte) 1));
        }
    }

    public final void M1(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z) {
        TLRPC.StickerSet stickerSet;
        int i;
        TLRPC.StickerSet stickerSet2;
        if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null) {
            this.J.k(stickerSet.id, tL_messages_stickerSet);
            if (!TextUtils.isEmpty(tL_messages_stickerSet.set.short_name)) {
                this.O.put(tL_messages_stickerSet.set.short_name.toLowerCase(), tL_messages_stickerSet);
            }
            int i2 = 0;
            while (true) {
                ArrayList[] arrayListArr = this.H;
                if (i2 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList = arrayListArr[i2];
                if (arrayList != null) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.id == tL_messages_stickerSet.set.id) {
                            arrayList.set(i3, tL_messages_stickerSet);
                        }
                    }
                }
                i2++;
            }
            long j = tL_messages_stickerSet.set.id;
            bm6 bm6Var = this.N;
            if (bm6Var.d(j)) {
                bm6Var.k(tL_messages_stickerSet.set.id, tL_messages_stickerSet);
            }
            Y1(tL_messages_stickerSet);
            TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet.set;
            if (stickerSet3.masks) {
                i = 1;
            } else if (stickerSet3.emojis) {
                i = 5;
            } else {
                i = 0;
            }
            if (z) {
                getNotificationCenter().k(es7.x0, Integer.valueOf(i), Boolean.TRUE);
            }
        }
    }

    public final void N(int i, boolean z) {
        TL_account.getChannelDefaultEmojiStatuses getchanneldefaultemojistatuses;
        boolean[] zArr = this.I0;
        if (zArr[i]) {
            return;
        }
        zArr[i] = true;
        if (z) {
            getMessagesStorage().a.b(new jx1(this, i, (byte) 5));
            return;
        }
        long[] jArr = this.E0;
        if (i == 0) {
            TL_account.getRecentEmojiStatuses getrecentemojistatuses = new TL_account.getRecentEmojiStatuses();
            getrecentemojistatuses.hash = jArr[i];
            getchanneldefaultemojistatuses = getrecentemojistatuses;
        } else if (i == 1) {
            TL_account.getDefaultEmojiStatuses getdefaultemojistatuses = new TL_account.getDefaultEmojiStatuses();
            getdefaultemojistatuses.hash = jArr[i];
            getchanneldefaultemojistatuses = getdefaultemojistatuses;
        } else {
            TL_account.getChannelDefaultEmojiStatuses getchanneldefaultemojistatuses2 = new TL_account.getChannelDefaultEmojiStatuses();
            getchanneldefaultemojistatuses2.hash = jArr[i];
            getchanneldefaultemojistatuses = getchanneldefaultemojistatuses2;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(getchanneldefaultemojistatuses, new hv6(this, i, (byte) 0));
    }

    public final void N0(boolean z, boolean z2) {
        long j;
        TLRPC.TL_messages_getFeaturedStickers tL_messages_getFeaturedStickers;
        boolean[] zArr = this.x0;
        if (zArr[z ? 1 : 0]) {
            return;
        }
        zArr[z ? 1 : 0] = true;
        if (z2) {
            getMessagesStorage().a.b(new iv6(this, z, (byte) 1));
            return;
        }
        long[] jArr = this.q0;
        if (z) {
            TLRPC.TL_messages_getFeaturedEmojiStickers tL_messages_getFeaturedEmojiStickers = new TLRPC.TL_messages_getFeaturedEmojiStickers();
            j = jArr[1];
            tL_messages_getFeaturedEmojiStickers.hash = j;
            tL_messages_getFeaturedStickers = tL_messages_getFeaturedEmojiStickers;
        } else {
            TLRPC.TL_messages_getFeaturedStickers tL_messages_getFeaturedStickers2 = new TLRPC.TL_messages_getFeaturedStickers();
            j = jArr[0];
            tL_messages_getFeaturedStickers2.hash = j;
            tL_messages_getFeaturedStickers = tL_messages_getFeaturedStickers2;
        }
        getConnectionsManager().sendRequest(tL_messages_getFeaturedStickers, new zv6(this, z, j, (byte) 0));
    }

    public final void N1(int i, int i2, long j, ArrayList arrayList) {
        ArrayList arrayList2;
        if (arrayList != null) {
            arrayList2 = new ArrayList(arrayList);
        } else {
            arrayList2 = null;
        }
        getMessagesStorage().a.b(new a80(this, arrayList2, i, i2, j));
    }

    public final void O(String[] strArr, boolean z) {
        if (strArr != null) {
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    HashMap hashMap = this.C1;
                    if (hashMap.get(str) == null) {
                        if (!z || !this.D1.contains(str)) {
                            hashMap.put(str, Boolean.TRUE);
                            getMessagesStorage().a.b(new yt6(this, str, (byte) 0));
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final void O0(TLRPC.StickerSet stickerSet, boolean z) {
        if (z) {
            getMessagesStorage().a.b(new nr6(this, stickerSet, (byte) 7));
            return;
        }
        TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_messages_getStickerSet.stickerset = tL_inputStickerSetID;
        tL_inputStickerSetID.id = stickerSet.id;
        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
        getConnectionsManager().sendRequest(tL_messages_getStickerSet, new et6(this, (byte) 7));
    }

    public final void P(TLRPC.InputStickerSet inputStickerSet, jic jicVar) {
        String y0 = y0(inputStickerSet);
        HashMap hashMap = this.L0;
        ArrayList arrayList = (ArrayList) hashMap.get(y0);
        if (arrayList != null) {
            if (arrayList.size() > 0) {
                arrayList.add(jicVar);
                return;
            }
        } else {
            arrayList = new ArrayList();
            hashMap.put(y0, arrayList);
        }
        arrayList.add(jicVar);
        TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
        tL_messages_getStickerSet.stickerset = inputStickerSet;
        getConnectionsManager().sendRequest(tL_messages_getStickerSet, new zt6(this, y0, (byte) 1));
    }

    public final void P0(boolean z) {
        if (!this.o1 && getUserConfig().W) {
            if (z) {
                if (!this.n1) {
                    this.o1 = true;
                    getMessagesStorage().a.b(new ht6(this, (byte) 14));
                    this.n1 = true;
                    return;
                }
                return;
            }
            this.o1 = true;
            TLRPC.TL_contacts_getTopPeers tL_contacts_getTopPeers = new TLRPC.TL_contacts_getTopPeers();
            tL_contacts_getTopPeers.hash = 0L;
            tL_contacts_getTopPeers.bots_pm = false;
            tL_contacts_getTopPeers.correspondents = true;
            tL_contacts_getTopPeers.groups = false;
            tL_contacts_getTopPeers.channels = false;
            tL_contacts_getTopPeers.bots_inline = true;
            tL_contacts_getTopPeers.bots_guestchat = true;
            tL_contacts_getTopPeers.bots_app = true;
            tL_contacts_getTopPeers.offset = 0;
            tL_contacts_getTopPeers.limit = 20;
            getConnectionsManager().sendRequestTyped(tL_contacts_getTopPeers, new qc((byte) 0), new ax4(this, (byte) 17));
        }
    }

    public final void P1(long j) {
        ArrayList arrayList = this.k1;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((TLRPC.TL_topPeer) arrayList.get(i)).peer.user_id == j) {
                arrayList.remove(i);
                TLRPC.TL_contacts_resetTopPeerRating tL_contacts_resetTopPeerRating = new TLRPC.TL_contacts_resetTopPeerRating();
                tL_contacts_resetTopPeerRating.category = new TLRPC.TL_topPeerCategoryBotsInline();
                tL_contacts_resetTopPeerRating.peer = getMessagesController().j1(j);
                getConnectionsManager().sendRequest(tL_contacts_resetTopPeerRating, new og2((byte) 0));
                getMessagesStorage().a.b(new dv6(this, j, 1));
                getNotificationCenter().k(es7.T0, new Object[0]);
                return;
            }
        }
    }

    public final void Q(ArrayList arrayList, Integer num, boolean z, boolean z2, Runnable runnable) {
        if (arrayList.isEmpty()) {
            runnable.run();
            return;
        }
        ArrayList[] arrayListArr = {t0(5)};
        cv6 cv6Var = new cv6(this, num, arrayList, z2, z, arrayListArr, runnable);
        ArrayList arrayList2 = arrayListArr[0];
        if ((arrayList2 == null || arrayList2.isEmpty()) && !this.E1) {
            this.E1 = true;
            boolean[] zArr = new boolean[1];
            pl.e3(new aa5(this, zArr, arrayListArr, cv6Var, (byte) 26));
            pl.f3(new nr6(zArr, cv6Var, (byte) 6), 900L);
            return;
        }
        cv6Var.run();
    }

    public final void Q0(final long r17, final int r19, final int r20, final int r21, final int r22, final long r23, int r25, final int r26, final int r27, defpackage.ga9 r28, java.lang.String r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw6.Q0(long, int, int, int, int, long, int, int, int, ga9, java.lang.String):void");
    }

    public final void Q1(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.Z0;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (i == ((u87) arrayList.get(i3)).f1()) {
                this.d1.add((u87) arrayList.remove(i3));
                i3--;
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            ArrayList arrayList2 = this.a1;
            if (i4 >= arrayList2.size()) {
                break;
            }
            if (i == ((u87) arrayList2.get(i4)).f1()) {
                arrayList2.remove(i4);
                i4--;
            }
            i4++;
        }
        while (i2 < this.b1.size()) {
            if (i == ((u87) this.b1.get(i2)).f1()) {
                this.b1.remove(i2);
                i2--;
            }
            i2++;
        }
    }

    public final java.util.ArrayList R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw6.R():java.util.ArrayList");
    }

    public final void R0() {
        if (!this.g1 && this.M0 == 0) {
            boolean[] zArr = this.Y0;
            if (!zArr[0] || this.O0 != 0 || !zArr[1]) {
                int i = this.f1;
                this.f1 = this.Z0.size();
                this.g1 = true;
                a2(null, this.Q0, this.O0, this.T0, 1, this.P0, false, this.U0, this.V0, false, this.R0);
                this.f1 = i;
            }
        }
    }

    public final void R1(long j) {
        for (int i = 0; i < this.j1.size(); i++) {
            if (((TLRPC.TL_topPeer) this.j1.get(i)).peer.user_id == j) {
                this.j1.remove(i);
                getNotificationCenter().k(es7.S0, new Object[0]);
                TLRPC.TL_contacts_resetTopPeerRating tL_contacts_resetTopPeerRating = new TLRPC.TL_contacts_resetTopPeerRating();
                tL_contacts_resetTopPeerRating.category = new TLRPC.TL_topPeerCategoryCorrespondents();
                tL_contacts_resetTopPeerRating.peer = getMessagesController().j1(j);
                getMessagesStorage().a.b(new dv6(this, j, 0));
                getConnectionsManager().sendRequest(tL_contacts_resetTopPeerRating, new og2((byte) 0));
                return;
            }
        }
    }

    public final String S() {
        String str = this.s;
        if (str != null) {
            return str;
        }
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            return null;
        }
        String string = ah7.s1(this.currentAccount).b4.getString("reaction_on_double_tap", null);
        if (string != null && (this.r.get(string) != null || string.startsWith("animated_"))) {
            this.s = string;
            return string;
        }
        return ((TLRPC.TL_availableReaction) arrayList.get(0)).reaction;
    }

    public final ArrayList S0(long j, long j2, ArrayList arrayList, boolean z) {
        ?? join;
        CharSequence charSequence;
        ArrayList arrayList2;
        ArrayList arrayList3;
        try {
            ArrayList<Integer> arrayList4 = new ArrayList<>(arrayList);
            int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i != 0) {
                join = new StringBuilder();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    Integer num = (Integer) arrayList.get(i2);
                    if (join.length() != 0) {
                        join.append(",");
                    }
                    join.append(num);
                }
            } else {
                join = TextUtils.join(",", arrayList);
            }
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            ArrayList arrayList9 = new ArrayList();
            int i3 = 1;
            long j3 = getUserConfig().n;
            ?? r10 = 0;
            SQLiteCursor queryFinalized = getMessagesStorage().b.queryFinalized(String.format(Locale.US, "SELECT data, mid, date FROM messages_v2 WHERE mid IN (%s) AND uid = %d", join, Long.valueOf(j)), new Object[0]);
            while (queryFinalized.next()) {
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(r10);
                if (byteBufferValue != null) {
                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r10), r10);
                    if (!(TLdeserialize.action instanceof TLRPC.TL_messageActionHistoryClear)) {
                        TLdeserialize.readAttachPath(byteBufferValue, j3);
                        TLdeserialize.id = queryFinalized.intValue(i3);
                        TLdeserialize.date = queryFinalized.intValue(2);
                        TLdeserialize.dialog_id = j;
                        pj7.d(TLdeserialize, arrayList8, arrayList9, null);
                        arrayList5.add(TLdeserialize);
                        arrayList4.remove(Integer.valueOf(TLdeserialize.id));
                    }
                    byteBufferValue.reuse();
                }
                r10 = 0;
                i3 = 1;
            }
            queryFinalized.dispose();
            if (arrayList4.isEmpty()) {
                charSequence = ",";
            } else {
                SQLiteDatabase sQLiteDatabase = getMessagesStorage().b;
                Locale locale = Locale.US;
                charSequence = ",";
                ?? r11 = 0;
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT data FROM chat_pinned_v2 WHERE uid = " + j + " AND mid IN (" + TextUtils.join(charSequence, arrayList4) + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    NativeByteBuffer byteBufferValue2 = queryFinalized2.byteBufferValue(r11);
                    if (byteBufferValue2 != null) {
                        TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(r11), r11);
                        if (!(TLdeserialize2.action instanceof TLRPC.TL_messageActionHistoryClear)) {
                            TLdeserialize2.readAttachPath(byteBufferValue2, j3);
                            TLdeserialize2.dialog_id = j;
                            pj7.d(TLdeserialize2, arrayList8, arrayList9, null);
                            arrayList5.add(TLdeserialize2);
                            arrayList4.remove(Integer.valueOf(TLdeserialize2.id));
                        }
                        byteBufferValue2.reuse();
                    }
                    r11 = 0;
                }
                queryFinalized2.dispose();
            }
            if (!arrayList4.isEmpty()) {
                if (i != 0) {
                    TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
                    tL_channels_getMessages.channel = getMessagesController().h1(j2);
                    tL_channels_getMessages.id = arrayList4;
                    arrayList2 = arrayList9;
                    getConnectionsManager().sendRequest(tL_channels_getMessages, new nt6(this, j2, j, tL_channels_getMessages));
                } else {
                    arrayList2 = arrayList9;
                    TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                    tL_messages_getMessages.id = arrayList4;
                    getConnectionsManager().sendRequest(tL_messages_getMessages, new qc7(this, j, tL_messages_getMessages, (byte) 4));
                }
            } else {
                arrayList2 = arrayList9;
            }
            if (!arrayList5.isEmpty()) {
                if (!arrayList8.isEmpty()) {
                    getMessagesStorage().m0(arrayList8, arrayList6, false);
                }
                if (!arrayList2.isEmpty()) {
                    arrayList3 = arrayList7;
                    getMessagesStorage().R(TextUtils.join(charSequence, arrayList2), arrayList3);
                } else {
                    arrayList3 = arrayList7;
                }
                if (z) {
                    return m(arrayList5, arrayList6, arrayList3, true, true);
                }
                m(arrayList5, arrayList6, arrayList3, true, false);
                return null;
            }
            return null;
        } catch (Exception e) {
            ve4.g(e, true);
            return null;
        }
    }

    public final void S1(int i, ArrayList arrayList) {
        ArrayList[] arrayListArr = this.H;
        Collections.sort(arrayListArr[i], new hw4(arrayList, (byte) 1));
        this.Y[i] = s(arrayListArr[i]);
        getNotificationCenter().k(es7.x0, Integer.valueOf(i), Boolean.FALSE);
    }

    public final TLRPC.DraftMessage T(long j, long j2) {
        bm6 bm6Var = (bm6) this.u1.f(j);
        if (bm6Var == null) {
            return null;
        }
        return (TLRPC.DraftMessage) bm6Var.f(j2);
    }

    public final void T0(final int i, final int i2, final long j) {
        bm6 bm6Var = this.q1;
        if (bm6Var.h(j) >= 0) {
            return;
        }
        bm6Var.k(j, Boolean.TRUE);
        final TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        tL_messages_search.peer = getMessagesController().j1(j);
        tL_messages_search.limit = 40;
        tL_messages_search.offset_id = i;
        tL_messages_search.q = "";
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterPinned();
        getConnectionsManager().sendRequest(tL_messages_search, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                int i3;
                boolean z;
                bm6 bm6Var2;
                iw6 iw6Var = iw6.this;
                iw6Var.getClass();
                ArrayList arrayList = new ArrayList();
                HashMap hashMap = new HashMap();
                boolean z2 = tLObject instanceof TLRPC.messages_Messages;
                int i4 = i2;
                int i5 = 1;
                if (z2) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    bm6 bm6Var3 = new bm6();
                    for (int i6 = 0; i6 < messages_messages.users.size(); i6++) {
                        TLRPC.User user = messages_messages.users.get(i6);
                        bm6Var3.k(user.id, user);
                    }
                    bm6 bm6Var4 = new bm6();
                    for (int i7 = 0; i7 < messages_messages.chats.size(); i7++) {
                        TLRPC.Chat chat = messages_messages.chats.get(i7);
                        bm6Var4.k(chat.id, chat);
                    }
                    iw6Var.getMessagesStorage().o1(messages_messages.users, messages_messages.chats, true, true);
                    iw6Var.getMessagesController().k4(messages_messages.users, false);
                    iw6Var.getMessagesController().d4(messages_messages.chats, false);
                    int size = messages_messages.messages.size();
                    int i8 = 0;
                    while (i8 < size) {
                        TLRPC.Message message = messages_messages.messages.get(i8);
                        if (!(message instanceof TLRPC.TL_messageService) && !(message instanceof TLRPC.TL_messageEmpty)) {
                            arrayList.add(Integer.valueOf(message.id));
                            bm6Var2 = bm6Var4;
                            hashMap.put(Integer.valueOf(message.id), new u87(iw6Var.currentAccount, message, bm6Var3, bm6Var2, false, false));
                        } else {
                            bm6Var2 = bm6Var4;
                        }
                        i8++;
                        bm6Var4 = bm6Var2;
                    }
                    if (i4 != 0 && arrayList.isEmpty()) {
                        arrayList.add(Integer.valueOf(i4));
                    }
                    if (messages_messages.messages.size() >= tL_messages_search.limit) {
                        i5 = 0;
                    }
                    i3 = Math.max(messages_messages.count, messages_messages.messages.size());
                    z = i5;
                } else {
                    if (i4 != 0) {
                        arrayList.add(Integer.valueOf(i4));
                    } else {
                        i5 = 0;
                    }
                    i3 = i5;
                    z = false;
                }
                pj7 messagesStorage = iw6Var.getMessagesStorage();
                long j2 = j;
                messagesStorage.f2(j2, arrayList, true, i3, i, z, hashMap);
                pl.e3(new ju6(iw6Var, j2, (byte) 3));
            }
        });
    }

    public final void T1(org.telegram.tgnet.TLRPC.TL_messages_stickerSet r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw6.T1(org.telegram.tgnet.TLRPC$TL_messages_stickerSet):void");
    }

    public final dw6 U(long j, long j2) {
        boolean z;
        boolean z2;
        if (!this.Q1) {
            Set<Map.Entry<String, ?>> entrySet = a.b.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).getAll().entrySet();
            this.R1.b();
            for (Map.Entry<String, ?> entry : entrySet) {
                String key = entry.getKey();
                String str = (String) entry.getValue();
                dw6 dw6Var = null;
                if (str != null) {
                    try {
                        if (str.startsWith("@")) {
                            String[] split = str.substring(1).split("\n");
                            if (split.length >= 6) {
                                dw6 dw6Var2 = new dw6();
                                dw6Var2.a = split[0];
                                dw6Var2.b = Long.parseLong(split[1]);
                                dw6Var2.c = Integer.parseInt(split[2]);
                                dw6Var2.d = Long.parseLong(split[3]);
                                if (split[4].contains(";")) {
                                    String[] split2 = split[4].split(";");
                                    if (Integer.parseInt(split2[0]) != 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    dw6Var2.g = z2;
                                    dw6Var2.h = Float.parseFloat(split2[1]);
                                    dw6Var2.i = Float.parseFloat(split2[2]);
                                } else {
                                    if (Integer.parseInt(split[4]) != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    dw6Var2.g = z;
                                    dw6Var2.h = 0.0f;
                                    dw6Var2.i = 1.0f;
                                }
                                int length = split.length - 5;
                                String[] strArr = new String[length];
                                for (int i = 0; i < length; i++) {
                                    strArr[i] = split[i + 5];
                                }
                                String join = TextUtils.join("\n", strArr);
                                dw6Var2.f = new short[join.length()];
                                int i2 = 0;
                                while (true) {
                                    short[] sArr = dw6Var2.f;
                                    if (i2 >= sArr.length) {
                                        break;
                                    }
                                    sArr[i2] = (short) join.charAt(i2);
                                    i2++;
                                }
                                dw6Var = dw6Var2;
                            }
                        }
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                }
                if (dw6Var != null) {
                    this.R1.k(Long.parseLong(key), dw6Var);
                }
            }
            this.Q1 = true;
        }
        return (dw6) this.R1.f(Objects.hash(Long.valueOf(j), Long.valueOf(j2)));
    }

    public final void U0(boolean z) {
        this.F = true;
        if (z) {
            getMessagesStorage().a.b(new ht6(this, (byte) 18));
            return;
        }
        getConnectionsManager().sendRequest(new TLRPC.TL_help_getPremiumPromo(), new et6(this, (byte) 8));
    }

    public final void U1(long r23, long r25, java.lang.CharSequence r27, java.util.ArrayList r28, org.telegram.tgnet.TLRPC.Message r29, defpackage.rv1 r30, org.telegram.tgnet.TLRPC.SuggestedPost r31, long r32, boolean r34, boolean r35, org.telegram.tgnet.tl.TL_iv.RichMessage r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw6.U1(long, long, java.lang.CharSequence, java.util.ArrayList, org.telegram.tgnet.TLRPC$Message, rv1, org.telegram.tgnet.TLRPC$SuggestedPost, long, boolean, boolean, org.telegram.tgnet.tl.TL_iv$RichMessage):void");
    }

    public final TLRPC.Document V(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String replace = charSequence.toString().replace("️", "");
        ArrayList t0 = t0(4);
        int size = t0.size();
        for (int i = 0; i < size; i++) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i);
            int size2 = tL_messages_stickerSet.packs.size();
            for (int i2 = 0; i2 < size2; i2++) {
                TLRPC.TL_stickerPack tL_stickerPack = tL_messages_stickerSet.packs.get(i2);
                if (!tL_stickerPack.documents.isEmpty() && TextUtils.equals(tL_stickerPack.emoticon, replace)) {
                    return (TLRPC.Document) this.I[4].f(tL_stickerPack.documents.get(0).longValue());
                }
            }
        }
        return null;
    }

    public final void V0(boolean z, Integer num) {
        int i;
        this.w = true;
        if (z) {
            getMessagesStorage().a.b(new ht6(this, (byte) 15));
            return;
        }
        TLRPC.TL_messages_getAvailableReactions tL_messages_getAvailableReactions = new TLRPC.TL_messages_getAvailableReactions();
        if (num != null) {
            i = num.intValue();
        } else {
            i = this.f;
        }
        tL_messages_getAvailableReactions.hash = i;
        getConnectionsManager().sendRequest(tL_messages_getAvailableReactions, new et6(this, (byte) 4));
    }

    public final void V1(final long j, final long j2, TLRPC.DraftMessage draftMessage, TLRPC.Message message, boolean z) {
        TLRPC.Message message2;
        String str;
        TLRPC.InputReplyTo inputReplyTo;
        final long j3;
        TLRPC.Chat M0;
        final long j4;
        String str2;
        if (getMessagesController().v2(j) && j2 == 0 && TextUtils.isEmpty(draftMessage.message)) {
            TLRPC.InputReplyTo inputReplyTo2 = draftMessage.reply_to;
            if (inputReplyTo2 instanceof TLRPC.TL_inputReplyToMessage) {
                ((TLRPC.TL_inputReplyToMessage) inputReplyTo2).reply_to_msg_id = 0;
            }
        }
        SharedPreferences sharedPreferences = this.w1;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        ah7 messagesController = getMessagesController();
        bm6 bm6Var = this.u1;
        bm6 bm6Var2 = this.v1;
        if (draftMessage != null && !(draftMessage instanceof TLRPC.TL_draftMessageEmpty)) {
            bm6 bm6Var3 = (bm6) bm6Var.f(j);
            if (bm6Var3 == null) {
                bm6Var3 = new bm6();
                bm6Var.k(j, bm6Var3);
            }
            bm6Var3.k(j2, draftMessage);
            int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i == 0) {
                messagesController.f4(j, draftMessage);
            }
            try {
                SerializedData serializedData = new SerializedData(draftMessage.getObjectSize());
                draftMessage.serializeToStream(serializedData);
                if (i == 0) {
                    str2 = String.valueOf(j);
                } else {
                    str2 = "t_" + j + "_" + j2;
                }
                edit.putString(str2, Utilities.f(serializedData.toByteArray()));
                serializedData.cleanup();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        } else {
            bm6 bm6Var4 = (bm6) bm6Var.f(j);
            if (bm6Var4 != null) {
                bm6Var4.l(j2);
                if (bm6Var4.m() == 0) {
                    bm6Var.l(j);
                }
            }
            bm6 bm6Var5 = (bm6) bm6Var2.f(j);
            if (bm6Var5 != null) {
                bm6Var5.l(j2);
                if (bm6Var5.m() == 0) {
                    bm6Var2.l(j);
                }
            }
            if (j2 == 0) {
                sharedPreferences.edit().remove(String.valueOf(j)).remove("r_" + j).commit();
            } else {
                SharedPreferences.Editor edit2 = sharedPreferences.edit();
                StringBuilder o = op8.o(j, "t_", "_");
                o.append(j2);
                SharedPreferences.Editor remove = edit2.remove(o.toString());
                StringBuilder o2 = op8.o(j, "rt_", "_");
                o2.append(j2);
                remove.remove(o2.toString()).commit();
            }
            bm6 bm6Var6 = messagesController.T;
            TLRPC.Dialog dialog = (TLRPC.Dialog) bm6Var6.f(j);
            if (dialog != null && dialog.top_message == 0) {
                bm6Var6.l(dialog.id);
                messagesController.y.remove(dialog);
            }
        }
        bm6 bm6Var7 = (bm6) bm6Var2.f(j);
        TLRPC.User user = null;
        if (message == null && draftMessage != null && draftMessage.reply_to != null) {
            if (bm6Var7 != null) {
                message2 = (TLRPC.Message) bm6Var7.f(j2);
            }
            message2 = message;
        } else {
            if (draftMessage != null && draftMessage.reply_to == null) {
                message2 = null;
            }
            message2 = message;
        }
        if (message2 == null) {
            if (bm6Var7 != null) {
                bm6Var7.l(j2);
                if (bm6Var7.m() == 0) {
                    bm6Var2.l(j);
                }
            }
            if (j2 == 0) {
                edit.remove("r_" + j);
            } else {
                StringBuilder o3 = op8.o(j, "rt_", "_");
                o3.append(j2);
                edit.remove(o3.toString());
            }
        } else {
            if (bm6Var7 == null) {
                bm6Var7 = new bm6();
                bm6Var2.k(j, bm6Var7);
            }
            bm6Var7.k(j2, message2);
            try {
                SerializedData serializedData2 = new SerializedData(message2.getObjectSize());
                message2.serializeToStream(serializedData2);
                if (j2 == 0) {
                    str = "r_" + j;
                } else {
                    str = "rt_" + j + "_" + j2;
                }
                edit.putString(str, Utilities.f(serializedData2.toByteArray()));
                serializedData2.cleanup();
            } catch (Exception e3) {
                ve4.g(e3, true);
            }
        }
        edit.commit();
        if (z) {
            if (j2 == 0 || getMessagesController().v2(j)) {
                if (draftMessage != null && (inputReplyTo = draftMessage.reply_to) != null && inputReplyTo.reply_to_msg_id != 0 && (message2 == 0 || ((message2.reply_to instanceof TLRPC.TL_messageReplyHeader) && message2.replyMessage == null))) {
                    if ((inputReplyTo.flags & 2) != 0) {
                        j3 = vh3.m(inputReplyTo.reply_to_peer_id);
                    } else {
                        j3 = j;
                    }
                    if (vh3.D(j3)) {
                        user = getMessagesController().X1(Long.valueOf(j3));
                        M0 = null;
                    } else {
                        M0 = getMessagesController().M0(Long.valueOf(-j3));
                    }
                    if (user != null || M0 != null) {
                        if (oe2.T(M0)) {
                            j4 = M0.id;
                        } else {
                            j4 = 0;
                        }
                        final int i2 = draftMessage.reply_to.reply_to_msg_id;
                        getMessagesStorage().a.b(new Runnable() {
                            @Override
                            public final void run() {
                                TLRPC.Message message3;
                                NativeByteBuffer byteBufferValue;
                                final iw6 iw6Var = iw6.this;
                                int i3 = i2;
                                long j5 = j3;
                                try {
                                    SQLiteDatabase sQLiteDatabase = iw6Var.getMessagesStorage().b;
                                    Locale locale = Locale.US;
                                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, replydata FROM messages_v2 WHERE mid = " + i3 + " and uid = " + j5, new Object[0]);
                                    TLRPC.Message message4 = null;
                                    if (queryFinalized.next()) {
                                        NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                        if (byteBufferValue2 != null) {
                                            message3 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                            message3.readAttachPath(byteBufferValue2, iw6Var.getUserConfig().n);
                                            byteBufferValue2.reuse();
                                        } else {
                                            message3 = null;
                                        }
                                        if (message3 != null) {
                                            ArrayList arrayList = new ArrayList();
                                            ArrayList arrayList2 = new ArrayList();
                                            bm6 bm6Var8 = new bm6();
                                            bm6 bm6Var9 = new bm6();
                                            try {
                                                TLRPC.MessageReplyHeader messageReplyHeader = message3.reply_to;
                                                if (messageReplyHeader != null && messageReplyHeader.reply_to_msg_id != 0) {
                                                    if (!queryFinalized.isNull(1) && (byteBufferValue = queryFinalized.byteBufferValue(1)) != null) {
                                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                        message3.replyMessage = TLdeserialize;
                                                        TLdeserialize.readAttachPath(byteBufferValue, iw6Var.getUserConfig().n);
                                                        byteBufferValue.reuse();
                                                        TLRPC.Message message5 = message3.replyMessage;
                                                        if (message5 != null) {
                                                            pj7.d(message5, arrayList, arrayList2, null);
                                                        }
                                                    }
                                                    if (message3.replyMessage == null) {
                                                        pj7.c(message3, bm6Var8, bm6Var9);
                                                    }
                                                }
                                            } catch (Exception e4) {
                                                iw6Var.getMessagesStorage().p(e4, true);
                                            }
                                            iw6Var.getMessagesStorage().L0(bm6Var8, bm6Var9, arrayList, arrayList2, 0);
                                        }
                                        message4 = message3;
                                    }
                                    queryFinalized.dispose();
                                    final long j6 = j;
                                    final long j7 = j2;
                                    if (message4 == null) {
                                        long j8 = j4;
                                        if (j8 != 0) {
                                            TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
                                            tL_channels_getMessages.channel = iw6Var.getMessagesController().h1(j8);
                                            tL_channels_getMessages.id.add(Integer.valueOf(i3));
                                            iw6Var.getConnectionsManager().sendRequest(tL_channels_getMessages, new RequestDelegate() {
                                                @Override
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    TLRPC.Message message6;
                                                    TLRPC.Message message7;
                                                    switch (r6) {
                                                        case 0:
                                                            if (tL_error == null) {
                                                                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                                                                if (!messages_messages.messages.isEmpty() && (message6 = messages_messages.messages.get(0)) != null) {
                                                                    pl.e3(new l40(iw6Var, j6, j7, message6, (byte) 7));
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            return;
                                                        default:
                                                            if (tL_error == null) {
                                                                TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                                                                if (!messages_messages2.messages.isEmpty() && (message7 = messages_messages2.messages.get(0)) != null) {
                                                                    pl.e3(new l40(iw6Var, j6, j7, message7, (byte) 7));
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            return;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                                        tL_messages_getMessages.id.add(Integer.valueOf(i3));
                                        iw6Var.getConnectionsManager().sendRequest(tL_messages_getMessages, new RequestDelegate() {
                                            @Override
                                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                TLRPC.Message message6;
                                                TLRPC.Message message7;
                                                switch (r6) {
                                                    case 0:
                                                        if (tL_error == null) {
                                                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                                                            if (!messages_messages.messages.isEmpty() && (message6 = messages_messages.messages.get(0)) != null) {
                                                                pl.e3(new l40(iw6Var, j6, j7, message6, (byte) 7));
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (tL_error == null) {
                                                            TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                                                            if (!messages_messages2.messages.isEmpty() && (message7 = messages_messages2.messages.get(0)) != null) {
                                                                pl.e3(new l40(iw6Var, j6, j7, message7, (byte) 7));
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    }
                                    pl.e3(new l40(iw6Var, j6, j7, message4, (byte) 7));
                                } catch (Exception e5) {
                                    ve4.g(e5, true);
                                }
                            }
                        });
                    }
                }
                getNotificationCenter().k(es7.W0, Long.valueOf(j));
            }
        }
    }

    public final void W(String[] strArr, String str, boolean z, fw6 fw6Var, boolean z2) {
        X(strArr, str, z, fw6Var, z2, false, false, false, null);
    }

    public final void X(final String[] strArr, final String str, final boolean z, final fw6 fw6Var, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final Integer num) {
        if (!TextUtils.isEmpty(str) && strArr != null) {
            final ArrayList arrayList = new ArrayList(tx3.i);
            getMessagesStorage().a.b(new Runnable() {
                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.tu6.run():void");
                }
            });
            return;
        }
        fw6Var.b(null, new ArrayList());
    }

    public final void X0(boolean z) {
        if (!this.I1) {
            if (!this.J1 || z) {
                final SharedPreferences l = dq1.l(new StringBuilder("recent_reactions_"), this.currentAccount, a.b, 0);
                final SharedPreferences l2 = dq1.l(new StringBuilder("top_reactions_"), this.currentAccount, a.b, 0);
                this.F1.clear();
                this.G1.clear();
                this.F1.addAll(W0(l));
                this.G1.addAll(W0(l2));
                this.I1 = true;
                this.J1 = true;
                final boolean[] zArr = new boolean[2];
                TLRPC.TL_messages_getRecentReactions tL_messages_getRecentReactions = new TLRPC.TL_messages_getRecentReactions();
                tL_messages_getRecentReactions.hash = l.getLong("hash", 0L);
                tL_messages_getRecentReactions.limit = 50;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getRecentReactions, new RequestDelegate(this) {
                    public final iw6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final iw6 iw6Var = this.b;
                                final SharedPreferences sharedPreferences = l;
                                final boolean[] zArr2 = zArr;
                                pl.e3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        boolean[] zArr3 = zArr2;
                                        SharedPreferences sharedPreferences2 = sharedPreferences;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        iw6 iw6Var2 = iw6Var;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = iw6Var2.F1;
                                                if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                    TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject2;
                                                    arrayList.clear();
                                                    arrayList.addAll(tL_messages_reactions.reactions);
                                                    iw6.W1(sharedPreferences2, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                                                }
                                                zArr3[0] = true;
                                                if (zArr3[1]) {
                                                    iw6Var2.I1 = false;
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList2 = iw6Var2.G1;
                                                if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                    TLRPC.TL_messages_reactions tL_messages_reactions2 = (TLRPC.TL_messages_reactions) tLObject2;
                                                    arrayList2.clear();
                                                    arrayList2.addAll(tL_messages_reactions2.reactions);
                                                    iw6.W1(sharedPreferences2, tL_messages_reactions2.hash, tL_messages_reactions2.reactions);
                                                }
                                                zArr3[1] = true;
                                                if (zArr3[0]) {
                                                    iw6Var2.I1 = false;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final iw6 iw6Var2 = this.b;
                                final SharedPreferences sharedPreferences2 = l;
                                final boolean[] zArr3 = zArr;
                                pl.e3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        boolean[] zArr32 = zArr3;
                                        SharedPreferences sharedPreferences22 = sharedPreferences2;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        iw6 iw6Var22 = iw6Var2;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = iw6Var22.F1;
                                                if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                    TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject2;
                                                    arrayList.clear();
                                                    arrayList.addAll(tL_messages_reactions.reactions);
                                                    iw6.W1(sharedPreferences22, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                                                }
                                                zArr32[0] = true;
                                                if (zArr32[1]) {
                                                    iw6Var22.I1 = false;
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList2 = iw6Var22.G1;
                                                if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                    TLRPC.TL_messages_reactions tL_messages_reactions2 = (TLRPC.TL_messages_reactions) tLObject2;
                                                    arrayList2.clear();
                                                    arrayList2.addAll(tL_messages_reactions2.reactions);
                                                    iw6.W1(sharedPreferences22, tL_messages_reactions2.hash, tL_messages_reactions2.reactions);
                                                }
                                                zArr32[1] = true;
                                                if (zArr32[0]) {
                                                    iw6Var22.I1 = false;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                        }
                    }
                });
                TLRPC.TL_messages_getTopReactions tL_messages_getTopReactions = new TLRPC.TL_messages_getTopReactions();
                tL_messages_getTopReactions.hash = l2.getLong("hash", 0L);
                tL_messages_getTopReactions.limit = 100;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getTopReactions, new RequestDelegate(this) {
                    public final iw6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final iw6 iw6Var = this.b;
                                final SharedPreferences sharedPreferences = l2;
                                final boolean[] zArr2 = zArr;
                                pl.e3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        boolean[] zArr32 = zArr2;
                                        SharedPreferences sharedPreferences22 = sharedPreferences;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        iw6 iw6Var22 = iw6Var;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = iw6Var22.F1;
                                                if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                    TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject2;
                                                    arrayList.clear();
                                                    arrayList.addAll(tL_messages_reactions.reactions);
                                                    iw6.W1(sharedPreferences22, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                                                }
                                                zArr32[0] = true;
                                                if (zArr32[1]) {
                                                    iw6Var22.I1 = false;
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList2 = iw6Var22.G1;
                                                if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                    TLRPC.TL_messages_reactions tL_messages_reactions2 = (TLRPC.TL_messages_reactions) tLObject2;
                                                    arrayList2.clear();
                                                    arrayList2.addAll(tL_messages_reactions2.reactions);
                                                    iw6.W1(sharedPreferences22, tL_messages_reactions2.hash, tL_messages_reactions2.reactions);
                                                }
                                                zArr32[1] = true;
                                                if (zArr32[0]) {
                                                    iw6Var22.I1 = false;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final iw6 iw6Var2 = this.b;
                                final SharedPreferences sharedPreferences2 = l2;
                                final boolean[] zArr3 = zArr;
                                pl.e3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        boolean[] zArr32 = zArr3;
                                        SharedPreferences sharedPreferences22 = sharedPreferences2;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        iw6 iw6Var22 = iw6Var2;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = iw6Var22.F1;
                                                if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                    TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject2;
                                                    arrayList.clear();
                                                    arrayList.addAll(tL_messages_reactions.reactions);
                                                    iw6.W1(sharedPreferences22, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                                                }
                                                zArr32[0] = true;
                                                if (zArr32[1]) {
                                                    iw6Var22.I1 = false;
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList2 = iw6Var22.G1;
                                                if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                    TLRPC.TL_messages_reactions tL_messages_reactions2 = (TLRPC.TL_messages_reactions) tLObject2;
                                                    arrayList2.clear();
                                                    arrayList2.addAll(tL_messages_reactions2.reactions);
                                                    iw6.W1(sharedPreferences22, tL_messages_reactions2.hash, tL_messages_reactions2.reactions);
                                                }
                                                zArr32[1] = true;
                                                if (zArr32[0]) {
                                                    iw6Var22.I1 = false;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                        }
                    }
                });
            }
        }
    }

    public final void X1(bm6 bm6Var, ArrayList arrayList, boolean z) {
        getMessagesStorage().a.b(new tg(this, z, arrayList, bm6Var, (byte) 26));
    }

    public final ArrayList Y(CharSequence[] charSequenceArr, boolean z, boolean z2) {
        boolean z3;
        int i;
        int min;
        String str;
        int i2;
        int i3;
        char c;
        int i4;
        String str2;
        char c3;
        int i5;
        int i6;
        ArrayList arrayList = null;
        if (charSequenceArr[0] == null) {
            return null;
        }
        int i7 = -1;
        int i8 = -1;
        boolean z4 = false;
        int i9 = 0;
        while (true) {
            int i10 = 1;
            if (!z2) {
                break;
            }
            CharSequence charSequence = charSequenceArr[0];
            if (!z4) {
                str = "`";
            } else {
                str = "```";
            }
            int indexOf = TextUtils.indexOf(charSequence, str, i9);
            if (indexOf == i7) {
                break;
            } else if (i8 == i7) {
                if (charSequenceArr[0].length() - indexOf > 2 && charSequenceArr[0].charAt(indexOf + 1) == '`' && charSequenceArr[0].charAt(indexOf + 2) == '`') {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    i10 = 3;
                }
                i8 = indexOf;
                i9 = indexOf + i10;
            } else {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                if (z4) {
                    i2 = 3;
                } else {
                    i2 = 1;
                }
                for (int i11 = i2 + indexOf; i11 < charSequenceArr[0].length() && charSequenceArr[0].charAt(i11) == '`'; i11++) {
                    indexOf++;
                }
                if (z4) {
                    i3 = 3;
                } else {
                    i3 = 1;
                }
                int i12 = i3 + indexOf;
                if (z4) {
                    if (i8 > 0) {
                        c = charSequenceArr[0].charAt(i8 - 1);
                    } else {
                        c = 0;
                    }
                    if (c != ' ' && c != '\n') {
                        i4 = 0;
                    } else {
                        i4 = 1;
                    }
                    int i13 = i8 + 3;
                    int indexOf2 = TextUtils.indexOf(charSequenceArr[0], '\n', i13);
                    String str3 = "";
                    if (indexOf2 < 0 || indexOf2 - i13 <= 0) {
                        str2 = "";
                    } else {
                        str2 = charSequenceArr[0].toString().substring(i13, indexOf2);
                    }
                    CharSequence g22 = g2(0, i8 - i4, charSequenceArr[0]);
                    int length = str2.length() + i13 + (!str2.isEmpty());
                    if (length >= 0 && length < charSequenceArr[0].length() && length <= indexOf) {
                        CharSequence g23 = g2(length, indexOf, charSequenceArr[0]);
                        int i14 = indexOf + 3;
                        if (i14 < charSequenceArr[0].length()) {
                            c3 = charSequenceArr[0].charAt(i14);
                        } else {
                            c3 = 0;
                        }
                        CharSequence charSequence2 = charSequenceArr[0];
                        if (c3 != ' ' && c3 != '\n') {
                            i5 = 0;
                        } else {
                            i5 = 1;
                        }
                        CharSequence g24 = g2(i14 + i5, charSequence2.length(), charSequence2);
                        if (g22.length() != 0) {
                            g22 = pl.C(g22, "\n");
                        } else {
                            i4 = 1;
                        }
                        if (g24.length() > 0 && g24.charAt(0) != '\n') {
                            g24 = pl.C("\n", g24);
                        }
                        if (g23.length() > 0 && g23.charAt(g23.length() - 1) == '\n') {
                            g23 = g2(0, g23.length() - 1, g23);
                            i6 = 1;
                        } else {
                            i6 = 0;
                        }
                        if (!TextUtils.isEmpty(g23)) {
                            if (g23.length() > 1 && g23.charAt(0) == '\n') {
                                g23 = g23.subSequence(1, g23.length());
                                indexOf--;
                            }
                            charSequenceArr[0] = pl.C(g22, g23, g24);
                            TLRPC.TL_messageEntityPre tL_messageEntityPre = new TLRPC.TL_messageEntityPre();
                            int i15 = i4 ^ 1;
                            tL_messageEntityPre.offset = i8 + i15;
                            tL_messageEntityPre.length = ((((indexOf - i8) - 3) - (str2.length() + (!str2.isEmpty()))) + i15) - i6;
                            if (!TextUtils.isEmpty(str2) && str2.trim().length() != 0) {
                                str3 = str2;
                            }
                            tL_messageEntityPre.language = str3;
                            arrayList.add(tL_messageEntityPre);
                            i12 -= 6;
                        }
                        i9 = i12;
                        z4 = false;
                        i7 = -1;
                        i8 = -1;
                    }
                    i9 = i12;
                    i7 = -1;
                } else {
                    int i16 = i8 + 1;
                    if (i16 != indexOf) {
                        CharSequence charSequence3 = charSequenceArr[0];
                        if ((charSequence3 instanceof Spanned) && ((am2[]) ((Spanned) charSequence3).getSpans(Utilities.j(i8, charSequence3.length(), 0), Utilities.j(i16, charSequenceArr[0].length(), 0), am2.class)).length > 0) {
                            i9 = i12;
                            i7 = -1;
                        } else {
                            CharSequence g25 = g2(0, i8, charSequenceArr[0]);
                            CharSequence g26 = g2(i16, indexOf, charSequenceArr[0]);
                            CharSequence charSequence4 = charSequenceArr[0];
                            charSequenceArr[0] = pl.C(g25, g26, g2(indexOf + 1, charSequence4.length(), charSequence4));
                            TLRPC.TL_messageEntityCode tL_messageEntityCode = new TLRPC.TL_messageEntityCode();
                            tL_messageEntityCode.offset = i8;
                            tL_messageEntityCode.length = (indexOf - i8) - 1;
                            arrayList.add(tL_messageEntityCode);
                            i12 -= 2;
                        }
                    }
                    i9 = i12;
                    z4 = false;
                    i7 = -1;
                    i8 = -1;
                }
            }
        }
        if (i8 != i7 && z4) {
            CharSequence g27 = g2(0, i8, charSequenceArr[0]);
            CharSequence charSequence5 = charSequenceArr[0];
            charSequenceArr[0] = pl.C(g27, g2(i8 + 2, charSequence5.length(), charSequence5));
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            TLRPC.TL_messageEntityCode tL_messageEntityCode2 = new TLRPC.TL_messageEntityCode();
            tL_messageEntityCode2.offset = i8;
            tL_messageEntityCode2.length = 1;
            arrayList.add(tL_messageEntityCode2);
        }
        CharSequence charSequence6 = charSequenceArr[0];
        if (charSequence6 instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence6;
            qsb[] qsbVarArr = (qsb[]) spanned.getSpans(0, charSequence6.length(), qsb.class);
            if (qsbVarArr != null && qsbVarArr.length > 0) {
                for (qsb qsbVar : qsbVarArr) {
                    int spanStart = spanned.getSpanStart(qsbVar);
                    int spanEnd = spanned.getSpanEnd(qsbVar);
                    if (!A(spanStart, arrayList, false) && !A(spanEnd, arrayList, true)) {
                        if (arrayList != null && !arrayList.isEmpty()) {
                            int size = arrayList.size();
                            for (int i17 = 0; i17 < size; i17++) {
                                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i17);
                                int i18 = messageEntity.offset;
                                if (i18 <= spanStart || i18 + messageEntity.length > spanEnd) {
                                }
                            }
                        }
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        e(qsbVar.b.a, spanStart, spanEnd, arrayList);
                    }
                }
            }
            jec[] jecVarArr = (jec[]) spanned.getSpans(0, charSequenceArr[0].length(), jec.class);
            if (jecVarArr != null && jecVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (int i19 = 0; i19 < jecVarArr.length; i19++) {
                    TLRPC.TL_inputMessageEntityMentionName tL_inputMessageEntityMentionName = new TLRPC.TL_inputMessageEntityMentionName();
                    ah7 messagesController = getMessagesController();
                    tL_inputMessageEntityMentionName.user_id = messagesController.q1(messagesController.X1(Utilities.A(jecVarArr[i19].getURL())));
                    tL_inputMessageEntityMentionName.offset = spanned.getSpanStart(jecVarArr[i19]);
                    tL_inputMessageEntityMentionName.length = Math.min(spanned.getSpanEnd(jecVarArr[i19]), charSequenceArr[0].length()) - tL_inputMessageEntityMentionName.offset;
                    if (charSequenceArr[0].charAt((i + min) - 1) == ' ') {
                        tL_inputMessageEntityMentionName.length--;
                    }
                    arrayList.add(tL_inputMessageEntityMentionName);
                }
            }
            iec[] iecVarArr = (iec[]) spanned.getSpans(0, charSequenceArr[0].length(), iec.class);
            if (iecVarArr != null && iecVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (int i20 = 0; i20 < iecVarArr.length; i20++) {
                    TLRPC.TL_messageEntityTextUrl tL_messageEntityTextUrl = new TLRPC.TL_messageEntityTextUrl();
                    tL_messageEntityTextUrl.offset = spanned.getSpanStart(iecVarArr[i20]);
                    tL_messageEntityTextUrl.length = Math.min(spanned.getSpanEnd(iecVarArr[i20]), charSequenceArr[0].length()) - tL_messageEntityTextUrl.offset;
                    tL_messageEntityTextUrl.url = iecVarArr[i20].getURL();
                    arrayList.add(tL_messageEntityTextUrl);
                    psb psbVar = iecVarArr[i20].a;
                    if (psbVar != null) {
                        int i21 = psbVar.a;
                        int i22 = tL_messageEntityTextUrl.offset;
                        e(i21, i22, tL_messageEntityTextUrl.length + i22, arrayList);
                    }
                }
            }
            pm[] pmVarArr = (pm[]) spanned.getSpans(0, charSequenceArr[0].length(), pm.class);
            if (pmVarArr != null && pmVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (pm pmVar : pmVarArr) {
                    if (pmVar != null) {
                        try {
                            TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                            tL_messageEntityCustomEmoji.offset = spanned.getSpanStart(pmVar);
                            tL_messageEntityCustomEmoji.length = Math.min(spanned.getSpanEnd(pmVar), charSequenceArr[0].length()) - tL_messageEntityCustomEmoji.offset;
                            tL_messageEntityCustomEmoji.document_id = pmVar.getDocumentId();
                            tL_messageEntityCustomEmoji.document = pmVar.document;
                            arrayList.add(tL_messageEntityCustomEmoji);
                        } catch (Exception e) {
                            ve4.g(e, true);
                        }
                    }
                }
            }
            am2[] am2VarArr = (am2[]) spanned.getSpans(0, charSequenceArr[0].length(), am2.class);
            if (am2VarArr != null && am2VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (am2 am2Var : am2VarArr) {
                    if (am2Var != null) {
                        try {
                            TLRPC.TL_messageEntityPre tL_messageEntityPre2 = new TLRPC.TL_messageEntityPre();
                            tL_messageEntityPre2.offset = spanned.getSpanStart(am2Var);
                            tL_messageEntityPre2.length = Math.min(spanned.getSpanEnd(am2Var), charSequenceArr[0].length()) - tL_messageEntityPre2.offset;
                            tL_messageEntityPre2.language = am2Var.a;
                            arrayList.add(tL_messageEntityPre2);
                        } catch (Exception e3) {
                            ve4.g(e3, true);
                        }
                    }
                }
            }
            b79[] b79VarArr = (b79[]) spanned.getSpans(0, charSequenceArr[0].length(), b79.class);
            if (b79VarArr != null && b79VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (b79 b79Var : b79VarArr) {
                    if (b79Var != null) {
                        try {
                            TLRPC.TL_messageEntityBlockquote tL_messageEntityBlockquote = new TLRPC.TL_messageEntityBlockquote();
                            tL_messageEntityBlockquote.offset = spanned.getSpanStart(b79Var);
                            tL_messageEntityBlockquote.length = Math.min(spanned.getSpanEnd(b79Var), charSequenceArr[0].length()) - tL_messageEntityBlockquote.offset;
                            tL_messageEntityBlockquote.collapsed = b79Var.e;
                            arrayList.add(tL_messageEntityBlockquote);
                        } catch (Exception e4) {
                            ve4.g(e4, true);
                        }
                    }
                }
            }
            hr4[] hr4VarArr = (hr4[]) spanned.getSpans(0, charSequenceArr[0].length(), hr4.class);
            if (hr4VarArr != null && hr4VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (hr4 hr4Var : hr4VarArr) {
                    if (hr4Var != null) {
                        try {
                            TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                            tL_messageEntityFormattedDate.offset = spanned.getSpanStart(hr4Var);
                            tL_messageEntityFormattedDate.length = Math.min(spanned.getSpanEnd(hr4Var), charSequenceArr[0].length()) - tL_messageEntityFormattedDate.offset;
                            TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate2 = hr4Var.b;
                            tL_messageEntityFormattedDate.relative = tL_messageEntityFormattedDate2.relative;
                            tL_messageEntityFormattedDate.short_time = tL_messageEntityFormattedDate2.short_time;
                            tL_messageEntityFormattedDate.long_time = tL_messageEntityFormattedDate2.long_time;
                            tL_messageEntityFormattedDate.long_date = tL_messageEntityFormattedDate2.long_date;
                            tL_messageEntityFormattedDate.short_date = tL_messageEntityFormattedDate2.short_date;
                            tL_messageEntityFormattedDate.day_of_week = tL_messageEntityFormattedDate2.day_of_week;
                            tL_messageEntityFormattedDate.date = tL_messageEntityFormattedDate2.date;
                            arrayList.add(tL_messageEntityFormattedDate);
                        } catch (Exception e5) {
                            ve4.g(e5, true);
                        }
                    }
                }
            }
            if (spanned instanceof Spannable) {
                Spannable spannable = (Spannable) spanned;
                pl.c(spannable, 1, false, false);
                URLSpan[] uRLSpanArr = (URLSpan[]) spannable.getSpans(0, charSequenceArr[0].length(), URLSpan.class);
                if (uRLSpanArr != null && uRLSpanArr.length > 0) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    for (int i23 = 0; i23 < uRLSpanArr.length; i23++) {
                        URLSpan uRLSpan = uRLSpanArr[i23];
                        if (!(uRLSpan instanceof iec) && !(uRLSpan instanceof jec) && !(uRLSpan instanceof hr4)) {
                            TLRPC.TL_messageEntityUrl tL_messageEntityUrl = new TLRPC.TL_messageEntityUrl();
                            tL_messageEntityUrl.offset = spanned.getSpanStart(uRLSpanArr[i23]);
                            tL_messageEntityUrl.length = Math.min(spanned.getSpanEnd(uRLSpanArr[i23]), charSequenceArr[0].length()) - tL_messageEntityUrl.offset;
                            tL_messageEntityUrl.url = uRLSpanArr[i23].getURL();
                            arrayList.add(tL_messageEntityUrl);
                            spannable.removeSpan(uRLSpanArr[i23]);
                        }
                    }
                }
            }
        }
        CharSequence charSequence7 = charSequenceArr[0];
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (charSequence7 != null && charSequence7.length() >= 48) {
            Matcher matcher = h2.matcher(charSequence7);
            while (matcher.find()) {
                int start = matcher.start();
                int end = matcher.end();
                int i24 = 0;
                while (true) {
                    if (i24 < arrayList.size()) {
                        TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList.get(i24);
                        int i25 = messageEntity2.offset;
                        if (!pl.B1(start, end, i25, messageEntity2.length + i25) || (!(messageEntity2 instanceof TLRPC.TL_messageEntityPre) && !(messageEntity2 instanceof TLRPC.TL_messageEntityCode) && !(messageEntity2 instanceof TLRPC.TL_messageEntityUrl) && !(messageEntity2 instanceof TLRPC.TL_messageEntityTonAddress) && !(messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl))) {
                            i24++;
                        }
                    } else {
                        try {
                            z3 = WalletEngine2.isValidAddress(matcher.group());
                        } catch (Throwable th) {
                            ve4.g(th, true);
                            z3 = false;
                        }
                        if (z3) {
                            TLRPC.TL_messageEntityTonAddress tL_messageEntityTonAddress = new TLRPC.TL_messageEntityTonAddress();
                            tL_messageEntityTonAddress.offset = start;
                            tL_messageEntityTonAddress.length = end - start;
                            arrayList.add(tL_messageEntityTonAddress);
                        }
                    }
                }
            }
        }
        if (z2) {
            charSequence7 = l1(l1(l1(charSequence7, U1, arrayList, new pf6((byte) 8)), V1, arrayList, new pf6((byte) 9)), W1, arrayList, new pf6((byte) 10));
            if (z) {
                charSequence7 = l1(charSequence7, X1, arrayList, new pf6((byte) 11));
            }
        }
        while (charSequence7.length() > 0 && (charSequence7.charAt(0) == '\n' || charSequence7.charAt(0) == ' ')) {
            int i26 = 1;
            charSequence7 = charSequence7.subSequence(1, charSequence7.length());
            int i27 = 0;
            while (i27 < arrayList.size()) {
                TLRPC.MessageEntity messageEntity3 = (TLRPC.MessageEntity) arrayList.get(i27);
                int i28 = messageEntity3.offset;
                if (i28 == 0) {
                    messageEntity3.length -= i26;
                }
                messageEntity3.offset = Math.max(0, i28 - 1);
                i27++;
                i26 = 1;
            }
        }
        while (charSequence7.length() > 0 && (charSequence7.charAt(charSequence7.length() - 1) == '\n' || charSequence7.charAt(charSequence7.length() - 1) == ' ')) {
            charSequence7 = charSequence7.subSequence(0, charSequence7.length() - 1);
            for (int i29 = 0; i29 < arrayList.size(); i29++) {
                TLRPC.MessageEntity messageEntity4 = (TLRPC.MessageEntity) arrayList.get(i29);
                if (messageEntity4.offset + messageEntity4.length > charSequence7.length()) {
                    messageEntity4.length--;
                }
            }
        }
        charSequenceArr[0] = charSequence7;
        return arrayList;
    }

    public final void Y0(boolean r8, boolean r9, boolean r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw6.Y0(boolean, boolean, boolean, int):void");
    }

    public final void Y1(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
            getMessagesStorage().a.b(new lt6(this, tL_messages_stickerSet, (byte) 3));
            if (!this.K0) {
                this.K0 = true;
                getMessagesStorage().a.b(new ht6(this, (byte) 4));
            }
        }
    }

    public final long Z() {
        long j = 0;
        int i = 0;
        while (true) {
            ArrayList[] arrayListArr = this.t0;
            if (i < arrayListArr[0].size()) {
                TLRPC.StickerSet stickerSet = ((TLRPC.StickerSetCovered) arrayListArr[0].get(i)).set;
                if (!stickerSet.archived) {
                    j = r(j, stickerSet.id);
                }
                i++;
            } else {
                return j;
            }
        }
    }

    public final void Z0(java.util.ArrayList r21, long r22, int r24, long r25, java.lang.Runnable r27, int r28, defpackage.nyb r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw6.Z0(java.util.ArrayList, long, int, long, java.lang.Runnable, int, nyb):void");
    }

    public final boolean Z1() {
        boolean[] zArr = this.Y0;
        if ((!zArr[0] || this.O0 != 0 || !zArr[1]) && !this.h1 && !this.i1) {
            return false;
        }
        return true;
    }

    public final TLRPC.TL_messages_stickerSet a0(TLRPC.StickerSet stickerSet) {
        TLRPC.StickerSet stickerSet2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.J.f(stickerSet.id);
        if (tL_messages_stickerSet == null) {
            tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.N.f(stickerSet.id);
            if (tL_messages_stickerSet != null && (stickerSet2 = tL_messages_stickerSet.set) != null) {
                if (stickerSet2.hash != stickerSet.hash) {
                    O0(stickerSet, false);
                }
                return tL_messages_stickerSet;
            }
            O0(stickerSet, true);
        }
        return tL_messages_stickerSet;
    }

    public final void a1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw6.a1():void");
    }

    public final void a2(java.lang.String r37, final long r38, final long r40, final int r42, final int r43, final long r44, boolean r46, final org.telegram.tgnet.TLRPC.User r47, final org.telegram.tgnet.TLRPC.Chat r48, final boolean r49, final defpackage.ga9 r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw6.a2(java.lang.String, long, long, int, int, long, boolean, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, boolean, ga9):void");
    }

    public final void b(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        int i;
        long j = tL_messages_stickerSet.set.id;
        bm6 bm6Var = this.J;
        if (bm6Var.h(j) < 0) {
            String str = tL_messages_stickerSet.set.short_name;
            ConcurrentHashMap concurrentHashMap = this.O;
            if (!concurrentHashMap.containsKey(str)) {
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                if (stickerSet.masks) {
                    i = 1;
                } else if (stickerSet.emojis) {
                    i = 5;
                } else {
                    i = 0;
                }
                ArrayList[] arrayListArr = this.H;
                arrayListArr[i].add(0, tL_messages_stickerSet);
                bm6Var.k(tL_messages_stickerSet.set.id, tL_messages_stickerSet);
                this.K.k(tL_messages_stickerSet.set.id, tL_messages_stickerSet);
                concurrentHashMap.put(tL_messages_stickerSet.set.short_name, tL_messages_stickerSet);
                bm6 bm6Var2 = new bm6();
                for (int i2 = 0; i2 < tL_messages_stickerSet.documents.size(); i2++) {
                    TLRPC.Document document = tL_messages_stickerSet.documents.get(i2);
                    bm6Var2.k(document.id, document);
                }
                for (int i3 = 0; i3 < tL_messages_stickerSet.packs.size(); i3++) {
                    TLRPC.TL_stickerPack tL_stickerPack = tL_messages_stickerSet.packs.get(i3);
                    String replace = tL_stickerPack.emoticon.replace("️", "");
                    tL_stickerPack.emoticon = replace;
                    ArrayList arrayList = (ArrayList) this.e0.get(replace);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        this.e0.put(tL_stickerPack.emoticon, arrayList);
                    }
                    for (int i4 = 0; i4 < tL_stickerPack.documents.size(); i4++) {
                        Long l = tL_stickerPack.documents.get(i4);
                        if (this.d0.h(l.longValue()) < 0) {
                            this.d0.k(l.longValue(), tL_stickerPack.emoticon);
                        }
                        TLRPC.Document document2 = (TLRPC.Document) bm6Var2.f(l.longValue());
                        if (document2 != null) {
                            arrayList.add(document2);
                        }
                    }
                }
                this.Y[i] = s(arrayListArr[i]);
                getNotificationCenter().k(es7.x0, Integer.valueOf(i), Boolean.TRUE);
                c1(i, false, true);
            }
        }
    }

    public final void b1(boolean z) {
        if (!this.K1) {
            if (!this.L1 || z) {
                SharedPreferences l = dq1.l(new StringBuilder("saved_reactions_"), this.currentAccount, a.b, 0);
                this.H1.clear();
                this.H1.addAll(W0(l));
                this.K1 = true;
                this.L1 = true;
                TLRPC.TL_messages_getDefaultTagReactions tL_messages_getDefaultTagReactions = new TLRPC.TL_messages_getDefaultTagReactions();
                tL_messages_getDefaultTagReactions.hash = l.getLong("hash", 0L);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getDefaultTagReactions, new gt6(this, l, (byte) 0));
            }
        }
    }

    public final void b2(boolean z, String str, qic qicVar) {
        TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets;
        if (z) {
            TLRPC.TL_messages_searchEmojiStickerSets tL_messages_searchEmojiStickerSets = new TLRPC.TL_messages_searchEmojiStickerSets();
            tL_messages_searchEmojiStickerSets.q = str;
            tL_messages_searchStickerSets = tL_messages_searchEmojiStickerSets;
        } else {
            TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets2 = new TLRPC.TL_messages_searchStickerSets();
            tL_messages_searchStickerSets2.q = str;
            tL_messages_searchStickerSets = tL_messages_searchStickerSets2;
        }
        getConnectionsManager().sendRequestTyped(tL_messages_searchStickerSets, new qc((byte) 0), new ty4(qicVar, (byte) 1));
    }

    public final void c(TLRPC.Document document, int i, boolean z) {
        if (document == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            int size = this.j0.size();
            ArrayList arrayList = this.j0;
            if (i2 < size) {
                TLRPC.Document document2 = (TLRPC.Document) arrayList.get(i2);
                if (document2.id == document.id) {
                    this.j0.remove(i2);
                    this.j0.add(0, document2);
                    break;
                }
                i2++;
            } else {
                arrayList.add(0, document);
                break;
            }
        }
        if ((this.j0.size() > getMessagesController().n4.d1.f() && !ygc.h(this.currentAccount).p()) || this.j0.size() > getMessagesController().n4.e1.f()) {
            getMessagesStorage().a.b(new kt6(this, (TLRPC.Document) en4.l(1, this.j0), (byte) 1));
            if (z) {
                pl.e3(new rc6(document, (byte) 21));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(document);
        A1(0, arrayList2, true, i, false);
    }

    public final void c1(int i, boolean z, boolean z2) {
        d1(i, z, z2, false, null);
    }

    public final gw6 c2(boolean z, String str, String str2, qic qicVar, boolean z2) {
        gw6 gw6Var = new gw6(str, str2, z);
        hw6 hw6Var = (hw6) this.T1.get(gw6Var);
        if (hw6Var == null || (hw6Var.b != null && z2)) {
            HashMap hashMap = this.S1;
            if (!hashMap.containsKey(gw6Var)) {
                hashMap.put(gw6Var, 0);
                d0(this.currentAccount).W(new String[]{str}, str2, true, new bu(this, gw6Var, hw6Var, qicVar, (byte) 15), false);
                return gw6Var;
            }
        }
        if (hw6Var != null) {
            qicVar.a(hw6Var.a);
            return gw6Var;
        }
        qicVar.a(new ArrayList());
        return gw6Var;
    }

    public final void d(int i, Object obj, TLRPC.Document document, int i2, boolean z) {
        ArrayList[] arrayListArr;
        int i3;
        TLRPC.Document document2;
        boolean z2;
        int i4;
        if (i != 3) {
            if (u87.u4(document) || u87.L2(document, true)) {
                int i5 = 0;
                while (true) {
                    arrayListArr = this.g0;
                    if (i5 < arrayListArr[i].size()) {
                        TLRPC.Document document3 = (TLRPC.Document) arrayListArr[i].get(i5);
                        if (document3.id == document.id) {
                            arrayListArr[i].remove(i5);
                            if (!z) {
                                arrayListArr[i].add(0, document3);
                            }
                        } else {
                            i5++;
                        }
                    } else if (!z) {
                        arrayListArr[i].add(0, document);
                    }
                }
                int i6 = es7.S4;
                if (i == 2) {
                    if (z) {
                        es7.e().k(i6, 0, document, 4);
                    } else {
                        if (arrayListArr[i].size() > getMessagesController().Z2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        es7 e = es7.e();
                        if (z2) {
                            i4 = 6;
                        } else {
                            i4 = 5;
                        }
                        e.k(i6, 0, document, Integer.valueOf(i4));
                    }
                    TLRPC.TL_messages_faveSticker tL_messages_faveSticker = new TLRPC.TL_messages_faveSticker();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_messages_faveSticker.id = tL_inputDocument;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    byte[] bArr = document.file_reference;
                    tL_inputDocument.file_reference = bArr;
                    if (bArr == null) {
                        tL_inputDocument.file_reference = new byte[0];
                    }
                    tL_messages_faveSticker.unfave = z;
                    getConnectionsManager().sendRequest(tL_messages_faveSticker, new ga5(this, obj, tL_messages_faveSticker, (byte) 11));
                    i3 = getMessagesController().Z2;
                } else {
                    if (i == 0 && z) {
                        es7.e().k(i6, 0, document, 3);
                        TLRPC.TL_messages_saveRecentSticker tL_messages_saveRecentSticker = new TLRPC.TL_messages_saveRecentSticker();
                        TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
                        tL_messages_saveRecentSticker.id = tL_inputDocument2;
                        tL_inputDocument2.id = document.id;
                        tL_inputDocument2.access_hash = document.access_hash;
                        byte[] bArr2 = document.file_reference;
                        tL_inputDocument2.file_reference = bArr2;
                        if (bArr2 == null) {
                            tL_inputDocument2.file_reference = new byte[0];
                        }
                        tL_messages_saveRecentSticker.unsave = true;
                        getConnectionsManager().sendRequest(tL_messages_saveRecentSticker, new ga5(this, obj, tL_messages_saveRecentSticker, (byte) 12));
                    }
                    i3 = getMessagesController().Y2;
                }
                if (arrayListArr[i].size() > i3 || z) {
                    if (z) {
                        document2 = document;
                    } else {
                        document2 = (TLRPC.Document) en4.l(1, arrayListArr[i]);
                    }
                    getMessagesStorage().a.b(new le4(this, i, document2, (byte) 6));
                }
                if (!z) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(document);
                    A1(i, arrayList, false, i2, false);
                }
                if (i == 2 || (i == 0 && z)) {
                    getNotificationCenter().k(es7.X0, Boolean.FALSE, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d1(int i, boolean z, boolean z2, boolean z3, qic qicVar) {
        TLRPC.TL_messages_getMaskStickers tL_messages_getMaskStickers;
        boolean[] zArr = this.W;
        if (zArr[i]) {
            if (z3) {
                this.V[i] = new rt1(this, i, z2, qicVar);
                return;
            } else if (qicVar != null) {
                qicVar.a(null);
                return;
            } else {
                return;
            }
        }
        char c = 1;
        ArrayList[] arrayListArr = this.t0;
        if (i == 3) {
            if (arrayListArr[0].isEmpty() || !getMessagesController().o3) {
                if (qicVar != null) {
                    qicVar.a(null);
                    return;
                }
                return;
            }
        } else if (i == 6) {
            if (arrayListArr[1].isEmpty() || !getMessagesController().o3) {
                if (qicVar != null) {
                    qicVar.a(null);
                    return;
                }
                return;
            }
        } else if (i != 4) {
            F0(i, z);
        }
        zArr[i] = true;
        if (z) {
            getMessagesStorage().a.b(new fa5(this, i, qicVar, (byte) 6));
        } else if (i != 3 && i != 6) {
            if (i == 4) {
                TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                tL_messages_getStickerSet.stickerset = new TLRPC.TL_inputStickerSetAnimatedEmoji();
                getConnectionsManager().sendRequest(tL_messages_getStickerSet, new mf7(this, i, qicVar, (byte) 9));
                return;
            }
            long[] jArr = this.Y;
            long j = 0;
            if (i == 0) {
                TLRPC.TL_messages_getAllStickers tL_messages_getAllStickers = new TLRPC.TL_messages_getAllStickers();
                if (!z2) {
                    j = jArr[i];
                }
                tL_messages_getAllStickers.hash = j;
                tL_messages_getMaskStickers = tL_messages_getAllStickers;
            } else if (i == 5) {
                TLRPC.TL_messages_getEmojiStickers tL_messages_getEmojiStickers = new TLRPC.TL_messages_getEmojiStickers();
                if (!z2) {
                    j = jArr[i];
                }
                tL_messages_getEmojiStickers.hash = j;
                tL_messages_getMaskStickers = tL_messages_getEmojiStickers;
            } else {
                TLRPC.TL_messages_getMaskStickers tL_messages_getMaskStickers2 = new TLRPC.TL_messages_getMaskStickers();
                if (!z2) {
                    j = jArr[i];
                }
                tL_messages_getMaskStickers2.hash = j;
                tL_messages_getMaskStickers = tL_messages_getMaskStickers2;
            }
            getConnectionsManager().sendRequest(tL_messages_getMaskStickers, new og(this, i, qicVar, j, (byte) 3));
        } else {
            if (i != 6) {
                c = 0;
            }
            TLRPC.TL_messages_allStickers tL_messages_allStickers = new TLRPC.TL_messages_allStickers();
            tL_messages_allStickers.hash2 = this.q0[c];
            int size = arrayListArr[c].size();
            for (int i2 = 0; i2 < size; i2++) {
                tL_messages_allStickers.sets.add(((TLRPC.StickerSetCovered) arrayListArr[c].get(i2)).set);
            }
            t1(i, tL_messages_allStickers, new ho0(qicVar, (byte) 6));
        }
    }

    public final void d2(String str) {
        ah7.s1(this.currentAccount).b4.edit().putString("reaction_on_double_tap", str).apply();
        this.s = str;
    }

    public final int e0() {
        int i = 1;
        if (this.f1 >= this.Z0.size() - 1) {
            boolean[] zArr = this.Y0;
            if (zArr[0] && zArr[1]) {
                i = 0;
            }
        }
        if (this.f1 > 0) {
            return i | 2;
        }
        return i;
    }

    public final void e1(String str, boolean z, boolean z2) {
        HashSet hashSet = this.T;
        if (!hashSet.contains(str)) {
            if (!z || this.R.get(str) == null) {
                hashSet.add(str);
                if (z2) {
                    getMessagesStorage().a.b(new qt6(this, str, z, (byte) 1));
                    return;
                }
                TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                if (Objects.equals(getUserConfig().c0, str)) {
                    tL_messages_getStickerSet.stickerset = new TLRPC.TL_inputStickerSetPremiumGifts();
                } else if (z) {
                    TLRPC.TL_inputStickerSetDice tL_inputStickerSetDice = new TLRPC.TL_inputStickerSetDice();
                    tL_inputStickerSetDice.emoticon = str;
                    tL_messages_getStickerSet.stickerset = tL_inputStickerSetDice;
                } else {
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_inputStickerSetShortName.short_name = str;
                    tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                }
                getConnectionsManager().sendRequest(tL_messages_getStickerSet, new xj1(this, str, z, (byte) 6));
            }
        }
    }

    public final void e2(long j, long j2, float f, float f3) {
        dw6 U = U(j, j2);
        if (U != null) {
            if (Math.abs(U.h - f) >= 0.001f || Math.abs(U.i - f3) >= 0.001f) {
                U.h = f;
                U.i = f3;
                Context context = a.b;
                SharedPreferences.Editor edit = context.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).edit();
                edit.putString(Objects.hash(Long.valueOf(j), Long.valueOf(j2)) + "", U.toString()).apply();
            }
        }
    }

    public final void f0(final int i, final int i2, final long j, final long j2, boolean z) {
        if (!z && !vh3.B(j)) {
            TLRPC.TL_messages_getSearchCounters tL_messages_getSearchCounters = new TLRPC.TL_messages_getSearchCounters();
            if (i == 0) {
                tL_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterPhotoVideo());
            } else if (i == 1) {
                tL_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterDocument());
            } else if (i == 2) {
                tL_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterRoundVoice());
            } else if (i == 3) {
                tL_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterUrl());
            } else if (i == 4) {
                tL_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterMusic());
            } else if (i == 5) {
                tL_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterGif());
            } else if (i == 8) {
                tL_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterPoll());
            }
            if (j2 != 0) {
                if (j == getUserConfig().e()) {
                    tL_messages_getSearchCounters.saved_peer_id = getMessagesController().j1(j2);
                    tL_messages_getSearchCounters.flags |= 4;
                } else {
                    tL_messages_getSearchCounters.top_msg_id = (int) j2;
                    tL_messages_getSearchCounters.flags |= 1;
                }
            }
            tL_messages_getSearchCounters.peer = getMessagesController().j1(j);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getSearchCounters, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    if (tLObject instanceof Vector) {
                        Vector vector = (Vector) tLObject;
                        if (!vector.objects.isEmpty()) {
                            pl.e3(new eu6(iw6.this, j, false, ((TLRPC.TL_messages_searchCounter) vector.objects.get(0)).count, i, 0, j2, i2));
                        }
                    }
                }
            }), i2);
            return;
        }
        getMessagesStorage().a.b(new Runnable() {
            @Override
            public final void run() {
                boolean z2;
                SQLiteCursor queryFinalized;
                int i3;
                int i4;
                long j3;
                iw6 iw6Var;
                int i5 = i2;
                long j4 = j2;
                int i6 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                iw6 iw6Var2 = iw6.this;
                long j5 = j;
                byte b = i;
                try {
                    if (i6 != 0) {
                        SQLiteDatabase sQLiteDatabase = iw6Var2.getMessagesStorage().b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT count, old FROM media_counts_topics WHERE uid = " + j5 + " AND topic_id = " + j4 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = iw6Var2.getMessagesStorage().b;
                        Locale locale2 = Locale.US;
                        queryFinalized = sQLiteDatabase2.queryFinalized("SELECT count, old FROM media_counts_v2 WHERE uid = " + j5 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                    }
                    if (queryFinalized.next()) {
                        i3 = queryFinalized.intValue(0);
                        i4 = queryFinalized.intValue(1);
                    } else {
                        i3 = -1;
                        i4 = 0;
                    }
                    queryFinalized.dispose();
                    if (i3 == -1 && vh3.B(j5)) {
                        SQLiteCursor queryFinalized2 = iw6Var2.getMessagesStorage().b.queryFinalized("SELECT COUNT(mid) FROM media_v4 WHERE uid = " + j5 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                        if (queryFinalized2.next()) {
                            i3 = queryFinalized2.intValue(0);
                        }
                        int i7 = i3;
                        queryFinalized2.dispose();
                        if (i7 != -1) {
                            j3 = j4;
                            iw6Var2.L1(b, i7, j5, j3);
                            iw6Var = iw6Var2;
                        } else {
                            j3 = j4;
                            iw6Var = iw6Var2;
                        }
                        i3 = i7;
                    } else {
                        j3 = j4;
                        iw6Var = iw6Var2;
                    }
                    z2 = true;
                } catch (Exception e) {
                    e = e;
                    z2 = true;
                }
                try {
                    pl.e3(new eu6(iw6Var, j5, true, i3, b, i4, j3, i5));
                } catch (Exception e3) {
                    e = e3;
                    ve4.g(e, z2);
                }
            }
        });
    }

    public final void f1(boolean z, boolean z2) {
        int i;
        ArrayList[] arrayListArr = this.v0;
        if (!arrayListArr[z ? 1 : 0].isEmpty()) {
            arrayListArr[z ? 1 : 0].clear();
            ArrayList[] arrayListArr2 = this.t0;
            long q = q(arrayListArr2[z ? 1 : 0], z);
            long[] jArr = this.q0;
            jArr[z ? 1 : 0] = q;
            es7 notificationCenter = getNotificationCenter();
            if (z) {
                i = es7.A0;
            } else {
                i = es7.z0;
            }
            notificationCenter.k(i, new Object[0]);
            K1(z, arrayListArr2[z ? 1 : 0], arrayListArr[z ? 1 : 0], this.r0[z ? 1 : 0], jArr[z ? 1 : 0], this.s0);
            if (z2) {
                getConnectionsManager().sendRequest(new TLRPC.TL_messages_readFeaturedStickers(), new og2((byte) 0));
            }
        }
    }

    public final void f2(bf0 bf0Var, String str, String str2, String str3) {
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        tL_inputStickerSetShortName.short_name = str;
        d0(this.currentAccount).m0(tL_inputStickerSetShortName, 0, false, false, new tt(str2, bf0Var, str3, (byte) 28));
    }

    public final void g0(long j, int i, long j2) {
        getMessagesStorage().a.b(new j40(this, j2, j, i, (byte) 3));
    }

    public final void g1(long j) {
        if (this.v0[0].contains(Long.valueOf(j))) {
            ArrayList[] arrayListArr = this.w0;
            if (!arrayListArr[0].contains(Long.valueOf(j))) {
                arrayListArr[0].add(Long.valueOf(j));
                TLRPC.TL_messages_readFeaturedStickers tL_messages_readFeaturedStickers = new TLRPC.TL_messages_readFeaturedStickers();
                tL_messages_readFeaturedStickers.id.add(Long.valueOf(j));
                getConnectionsManager().sendRequest(tL_messages_readFeaturedStickers, new og2((byte) 0));
                pl.f3(new ju6(this, j, (byte) 1), 1000L);
            }
        }
    }

    public final void h1(long j, boolean z) {
        this.M.remove(Long.valueOf(j));
        ArrayList arrayList = this.L;
        if (z && !arrayList.contains(Long.valueOf(j))) {
            arrayList.add(Long.valueOf(j));
        }
        if (!z) {
            arrayList.remove(Long.valueOf(j));
        }
    }

    public final void h2(long j, long j2, boolean z) {
        dw6 U = U(j, j2);
        if (U != null && U.g != z) {
            U.g = z;
            Context context = a.b;
            SharedPreferences.Editor edit = context.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).edit();
            edit.putString(Objects.hash(Long.valueOf(j), Long.valueOf(j2)) + "", U.toString()).apply();
        }
    }

    public final Integer i0(boolean z) {
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        ArrayList<TLRPC.TL_premiumSubscriptionOption> arrayList;
        double d;
        int i;
        double d3;
        gu8 gu8Var;
        fu8 fu8Var;
        fu8 fu8Var2;
        double d4;
        int i2;
        gu8 gu8Var2;
        fu8 fu8Var3;
        if ((z && (!bj0.h().j() || bj0.h().e == null)) || (tL_help_premiumPromo = this.E) == null) {
            return null;
        }
        ArrayList<TLRPC.TL_premiumSubscriptionOption> arrayList2 = tL_help_premiumPromo.period_options;
        int size = arrayList2.size();
        int i3 = 0;
        double d5 = 0.0d;
        boolean z2 = false;
        int i4 = 0;
        while (i4 < size) {
            TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = arrayList2.get(i4);
            i4++;
            TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption2 = tL_premiumSubscriptionOption;
            if (z) {
                if (tL_premiumSubscriptionOption2.current) {
                    fu8Var2 = null;
                    if (Objects.equals(tL_premiumSubscriptionOption2.transaction.replaceAll("^(.*?)(?:\\.\\.\\d*|)$", "$1"), bj0.h().e)) {
                        if (e21.b() && (gu8Var2 = bj0.l) != null) {
                            ArrayList arrayList3 = gu8Var2.h;
                            int size2 = arrayList3.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 < size2) {
                                    Object obj = arrayList3.get(i5);
                                    i5++;
                                    fu8Var3 = (fu8) obj;
                                    String str = ((du8) fu8Var3.b.a.get(0)).d;
                                    int i6 = tL_premiumSubscriptionOption2.months;
                                    if (i6 == 12) {
                                        if (str.equals("P1Y")) {
                                            break;
                                        }
                                    } else {
                                        Locale locale = Locale.ROOT;
                                        if (str.equals("P" + i6 + "M")) {
                                            break;
                                        }
                                    }
                                } else {
                                    fu8Var3 = fu8Var2;
                                    break;
                                }
                            }
                            if (fu8Var3 == null) {
                                d4 = tL_premiumSubscriptionOption2.amount;
                                i2 = tL_premiumSubscriptionOption2.months;
                            } else {
                                d4 = ((du8) fu8Var3.b.a.get(0)).b;
                                i2 = tL_premiumSubscriptionOption2.months;
                            }
                        } else {
                            d4 = tL_premiumSubscriptionOption2.amount;
                            i2 = tL_premiumSubscriptionOption2.months;
                        }
                        d5 = d4 / i2;
                        z2 = true;
                    }
                }
            } else {
                fu8Var2 = null;
                if (tL_premiumSubscriptionOption2.months == 1) {
                    if (e21.b()) {
                    }
                    d4 = tL_premiumSubscriptionOption2.amount;
                    i2 = tL_premiumSubscriptionOption2.months;
                    d5 = d4 / i2;
                    z2 = true;
                }
            }
        }
        ArrayList<TLRPC.TL_premiumSubscriptionOption> arrayList4 = this.E.period_options;
        int size3 = arrayList4.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size3) {
            TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption3 = arrayList4.get(i8);
            i8++;
            TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption4 = tL_premiumSubscriptionOption3;
            if (z2 && tL_premiumSubscriptionOption4.months == 12) {
                if (!e21.b() && (gu8Var = bj0.l) != null) {
                    ArrayList arrayList5 = gu8Var.h;
                    int size4 = arrayList5.size();
                    int i9 = i3;
                    while (true) {
                        if (i9 < size4) {
                            Object obj2 = arrayList5.get(i9);
                            i9++;
                            fu8Var = (fu8) obj2;
                            String str2 = ((du8) fu8Var.b.a.get(i3)).d;
                            int i10 = tL_premiumSubscriptionOption4.months;
                            arrayList = arrayList4;
                            if (i10 == 12) {
                                if (str2.equals("P1Y")) {
                                    break;
                                }
                                arrayList4 = arrayList;
                                i3 = 0;
                            } else {
                                Locale locale2 = Locale.ROOT;
                                if (str2.equals("P" + i10 + "M")) {
                                    break;
                                }
                                arrayList4 = arrayList;
                                i3 = 0;
                            }
                        } else {
                            arrayList = arrayList4;
                            fu8Var = null;
                            break;
                        }
                    }
                    if (fu8Var == null) {
                        d3 = tL_premiumSubscriptionOption4.amount / tL_premiumSubscriptionOption4.months;
                        i3 = 0;
                        i7 = (int) ((1.0d - (d3 / d5)) * 100.0d);
                    } else {
                        i3 = 0;
                        d = ((du8) fu8Var.b.a.get(0)).b;
                        i = tL_premiumSubscriptionOption4.months;
                    }
                } else {
                    arrayList = arrayList4;
                    d = tL_premiumSubscriptionOption4.amount;
                    i = tL_premiumSubscriptionOption4.months;
                }
                d3 = d / i;
                i7 = (int) ((1.0d - (d3 / d5)) * 100.0d);
            } else {
                arrayList = arrayList4;
            }
            arrayList4 = arrayList;
        }
        if (!z2 || i7 <= 0) {
            return null;
        }
        return Integer.valueOf(i7);
    }

    public final void i1(long j, boolean z) {
        this.L.remove(Long.valueOf(j));
        ArrayList arrayList = this.M;
        if (z && !arrayList.contains(Long.valueOf(j))) {
            arrayList.add(Long.valueOf(j));
        }
        if (!z) {
            arrayList.remove(Long.valueOf(j));
        }
    }

    public final void i2(Context context, TLObject tLObject, int i, e eVar, boolean z, boolean z2) {
        j2(context, tLObject, null, i, eVar, null, z, z2, null, true);
    }

    public final ArrayList j0(int i, boolean z) {
        ArrayList[] arrayListArr = this.g0;
        ArrayList arrayList = arrayListArr[i];
        if (i == 7) {
            return new ArrayList(arrayListArr[i]);
        }
        ArrayList arrayList2 = new ArrayList(arrayList.subList(0, Math.min(arrayList.size(), 20)));
        if (z && !arrayList2.isEmpty()) {
            arrayList2.add(0, new TLRPC.TL_documentEmpty());
        }
        return arrayList2;
    }

    public final void j1(long j, boolean z, boolean z2) {
        int i;
        if (z) {
            i = 5;
        } else if (z2) {
            i = 1;
        } else {
            i = 0;
        }
        ArrayList t0 = t0(i);
        if (t0 != null) {
            for (int i2 = 0; i2 < t0.size(); i2++) {
                if (((TLRPC.TL_messages_stickerSet) t0.get(i2)).set.id == j) {
                    t0.remove(i2);
                    t0.add(0, (TLRPC.TL_messages_stickerSet) t0.get(i2));
                    getNotificationCenter().k(es7.x0, Integer.valueOf(i), Boolean.FALSE);
                    return;
                }
            }
        }
    }

    public final void j2(final android.content.Context r22, final org.telegram.tgnet.TLObject r23, final org.telegram.tgnet.TLRPC.Document r24, final int r25, final org.telegram.ui.ActionBar.e r26, final android.widget.FrameLayout r27, final boolean r28, boolean r29, final java.lang.Runnable r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw6.j2(android.content.Context, org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$Document, int, org.telegram.ui.ActionBar.e, android.widget.FrameLayout, boolean, boolean, java.lang.Runnable, boolean):void");
    }

    public final SharedPreferences k() {
        if (this.s1 == null) {
            SharedPreferences l = dq1.l(new StringBuilder("ai_chat_styles"), this.currentAccount, a.b, 0);
            this.s1 = l;
            for (Map.Entry<String, ?> entry : l.getAll().entrySet()) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.v((String) entry.getValue()));
                    TL_aicompose.inputAiComposeStyle TLdeserialize = TL_aicompose.inputAiComposeStyle.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                    serializedData.cleanup();
                    if (TLdeserialize != null) {
                        this.r1.k(Utilities.A(entry.getKey()).longValue(), TLdeserialize);
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
        }
        return this.s1;
    }

    public final int k0() {
        ArrayList arrayList = this.a1;
        boolean isEmpty = arrayList.isEmpty();
        int[] iArr = this.X0;
        if (isEmpty) {
            return Math.max(Math.max(iArr[0] + iArr[1], this.W0), arrayList.size());
        }
        return Math.max(iArr[0] + iArr[1], arrayList.size());
    }

    public final void k1(String str, TLRPC.Document document, boolean z) {
        this.a0.remove(str);
        hs9 hs9Var = this.A0;
        ArrayList arrayList = hs9Var.e;
        boolean z2 = true;
        if (z) {
            int i = 0;
            while (true) {
                if (i < arrayList.size()) {
                    if (((gs9) arrayList.get(i)).d && str.equals(((gs9) arrayList.get(i)).b)) {
                        arrayList.remove(i);
                        break;
                    }
                    i++;
                } else {
                    z2 = false;
                    break;
                }
            }
        } else {
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (((gs9) arrayList.get(i2)).d && str.equals(((gs9) arrayList.get(i2)).b)) {
                        ((gs9) arrayList.get(i2)).d = false;
                        ((gs9) arrayList.get(i2)).a = document;
                        break;
                    }
                    i2++;
                } else {
                    z2 = false;
                    break;
                }
            }
            if (z2) {
                hs9Var.h();
            }
        }
        if (z2) {
            es7.f(hs9Var.c).k(es7.h5, new Object[0]);
        }
    }

    public final void k2(final Context context, int i, final e eVar, final FrameLayout frameLayout, final boolean z, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final int i2, final boolean z2) {
        boolean z3;
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
        long j = stickerSet.id;
        tL_inputStickerSetID.id = j;
        if (i != 0) {
            TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
            tL_messages_installStickerSet.stickerset = tL_inputStickerSetID;
            if (i == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            tL_messages_installStickerSet.archived = z3;
            h1(stickerSet.id, true);
            getConnectionsManager().sendRequest(tL_messages_installStickerSet, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                    final iw6 iw6Var = iw6.this;
                    final TLRPC.StickerSet stickerSet2 = stickerSet;
                    final e eVar2 = eVar;
                    final boolean z4 = z;
                    final byte b = i2;
                    final boolean z5 = z2;
                    final FrameLayout frameLayout2 = frameLayout;
                    final Context context2 = context;
                    final TLObject tLObject3 = tLObject;
                    final TLRPC.Document document2 = document;
                    pl.e3(new Runnable() {
                        @Override
                        public final void run() {
                            iw6 iw6Var2 = iw6.this;
                            bm6 bm6Var = iw6Var2.U;
                            TLRPC.StickerSet stickerSet3 = stickerSet2;
                            bm6Var.l(stickerSet3.id);
                            TLObject tLObject4 = tLObject2;
                            boolean z6 = tLObject4 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive;
                            e eVar3 = eVar2;
                            byte b3 = b;
                            if (z6) {
                                iw6Var2.D1(eVar3, z4, b3, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject4);
                            }
                            iw6Var2.d1(b3, false, false, true, new gv6(iw6Var2, stickerSet3, (byte) 0));
                            if (tL_error == null && z5) {
                                FrameLayout frameLayout3 = frameLayout2;
                                Context context3 = context2;
                                TLObject tLObject5 = tLObject3;
                                TLRPC.Document document3 = document2;
                                if (frameLayout3 != null) {
                                    u31.f(frameLayout3, new g9b(context3, tLObject5, 1, 2, document3, eVar3.getResourceProvider()), 1500).j();
                                } else if (eVar3 != null) {
                                    u31.g(eVar3, new g9b(context3, tLObject5, 1, 2, document3, eVar3.getResourceProvider()), 1500).j();
                                }
                            }
                        }
                    });
                }
            });
            return;
        }
        i1(j, true);
        TLRPC.TL_messages_uninstallStickerSet tL_messages_uninstallStickerSet = new TLRPC.TL_messages_uninstallStickerSet();
        tL_messages_uninstallStickerSet.stickerset = tL_inputStickerSetID;
        getConnectionsManager().sendRequest(tL_messages_uninstallStickerSet, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                pl.e3(new le4(iw6.this, stickerSet, i2, (byte) 8));
            }
        });
    }

    public final boolean l(long j) {
        for (int i = 0; i < this.b.bots.size(); i++) {
            if (this.b.bots.get(i).bot_id == j) {
                return true;
            }
        }
        return false;
    }

    public final void l2(int r7, long r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw6.l2(int, long):void");
    }

    public final ArrayList m(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, boolean z, boolean z2) {
        boolean z3;
        if (arrayList.isEmpty()) {
            return null;
        }
        bm6 bm6Var = new bm6();
        for (int i = 0; i < arrayList2.size(); i++) {
            TLRPC.User user = (TLRPC.User) arrayList2.get(i);
            bm6Var.k(user.id, user);
        }
        bm6 bm6Var2 = new bm6();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList3.get(i2);
            bm6Var2.k(chat.id, chat);
        }
        ArrayList arrayList4 = new ArrayList();
        if (z2) {
            pl.e3(new tg(this, arrayList2, z, arrayList3, (byte) 25));
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i4);
                if ((u87.o1(message) instanceof TLRPC.TL_messageMediaDocument) || (u87.o1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                    i3++;
                }
                bm6 bm6Var3 = bm6Var2;
                int i5 = i3;
                int i6 = this.currentAccount;
                if (i5 < 30) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                arrayList4.add(new u87(i6, message, bm6Var, bm6Var3, false, z3));
                i4++;
                bm6Var2 = bm6Var3;
                i3 = i5;
            }
            return arrayList4;
        }
        pl.e3(new mu6(this, arrayList2, z, arrayList3, arrayList, arrayList4, bm6Var, bm6Var2, (byte) 0));
        return null;
    }

    public final org.telegram.tgnet.TLRPC.TL_messages_stickerSet m0(final org.telegram.tgnet.TLRPC.InputStickerSet r11, final java.lang.Integer r12, final boolean r13, boolean r14, final defpackage.qic r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw6.m0(org.telegram.tgnet.TLRPC$InputStickerSet, java.lang.Integer, boolean, boolean, qic):org.telegram.tgnet.TLRPC$TL_messages_stickerSet");
    }

    public final void m1() {
        ArrayList arrayList = this.h;
        if (arrayList != null && !this.y && hc6.e(8200) && this.currentAccount == ygc.t0) {
            this.y = true;
            ArrayList arrayList2 = new ArrayList(arrayList);
            int min = Math.min(arrayList2.size(), 10);
            for (int i = 0; i < min; i++) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) arrayList2.get(i);
                n1(er5.b(tL_availableReaction.activate_animation), 0);
                n1(er5.b(tL_availableReaction.appear_animation), 0);
            }
            for (int i2 = 0; i2 < min; i2++) {
                n1(er5.b(((TLRPC.TL_availableReaction) arrayList2.get(i2)).effect_animation), 0);
            }
        }
    }

    public final void m2(long j, TL_update.TL_updateBotCommands tL_updateBotCommands) {
        TL_bots.BotInfo botInfo = (TL_bots.BotInfo) this.y1.get(tL_updateBotCommands.bot_id + "_" + j);
        if (botInfo != null) {
            botInfo.commands = tL_updateBotCommands.commands;
            getNotificationCenter().k(es7.D0, botInfo, 0);
        }
        getMessagesStorage().a.b(new au6(this, tL_updateBotCommands, j, (byte) 0));
    }

    public final void n(ArrayList arrayList, bm6 bm6Var, ArrayList arrayList2, ArrayList arrayList3, long j, boolean z) {
        bm6 bm6Var2 = new bm6();
        for (int i = 0; i < arrayList2.size(); i++) {
            TLRPC.User user = (TLRPC.User) arrayList2.get(i);
            bm6Var2.k(user.id, user);
        }
        bm6 bm6Var3 = new bm6();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList3.get(i2);
            bm6Var3.k(chat.id, chat);
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList4.add(new u87(this.currentAccount, (TLRPC.Message) arrayList.get(i3), bm6Var2, bm6Var3, false, false));
        }
        pl.e3(new rt0(this, arrayList2, z, arrayList3, arrayList4, bm6Var, j));
    }

    public final TLRPC.TL_messages_stickerSet n0(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        return m0(inputStickerSet, null, z, false, null);
    }

    public final void n1(er5 er5Var, int i) {
        getFileLoader().X(er5Var, null, null, i, 11);
    }

    public final void n2() {
        u87 u87Var;
        ArrayList arrayList = this.Z0;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.a1;
            u87 u87Var2 = null;
            if (i >= arrayList3.size()) {
                break;
            }
            u87 u87Var3 = (u87) arrayList3.get(i);
            if ((!u87Var3.A2() || u87Var3.S2) && !hashSet.contains(Integer.valueOf(u87Var3.f1()))) {
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList2.size()) {
                        break;
                    } else if (((u87) arrayList2.get(i2)).f1() == u87Var3.f1()) {
                        u87Var2 = (u87) arrayList2.get(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
                if (u87Var2 != null) {
                    u87Var3.N(u87Var2);
                    u87Var3.z0 = u87Var2.z0;
                    u87Var3.y0 = u87Var2.y0;
                }
                u87Var3.o2 = true;
                arrayList.add(u87Var3);
                hashSet.add(Integer.valueOf(u87Var3.f1()));
            }
            i++;
        }
        for (int i3 = 0; i3 < this.b1.size(); i3++) {
            u87 u87Var4 = (u87) this.b1.get(i3);
            if (!hashSet.contains(Integer.valueOf(u87Var4.f1()))) {
                int i4 = 0;
                while (true) {
                    if (i4 < arrayList2.size()) {
                        if (((u87) arrayList2.get(i4)).f1() == u87Var4.f1()) {
                            u87Var = (u87) arrayList2.get(i4);
                            break;
                        }
                        i4++;
                    } else {
                        u87Var = null;
                        break;
                    }
                }
                if (u87Var != null) {
                    u87Var4.N(u87Var);
                    u87Var4.z0 = u87Var.z0;
                    u87Var4.y0 = u87Var.y0;
                }
                u87Var4.o2 = true;
                arrayList.add(u87Var4);
                hashSet.add(Integer.valueOf(u87Var4.f1()));
            }
        }
    }

    public final void o() {
        int g = dqa.g(a.b) - 2;
        if (g <= 0) {
            g = 5;
        }
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        if (mka.q.length() <= 0) {
            for (int i = 0; i < this.j1.size(); i++) {
                arrayList.add((TLRPC.TL_topPeer) this.j1.get(i));
                if (arrayList.size() == g - 2) {
                    break;
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 30) {
            z = true;
        }
        Utilities.e.b(new tv6(this, z, arrayList, (byte) 1));
    }

    public final TLRPC.TL_messages_stickerSet o0(String str) {
        return (TLRPC.TL_messages_stickerSet) this.R.get(str);
    }

    public final void o2(String str) {
        HashMap hashMap = this.a0;
        if (hashMap.containsKey(str)) {
            return;
        }
        hashMap.put(str, new js9(str, this.currentAccount));
        hs9 hs9Var = this.A0;
        hs9Var.getClass();
        ?? obj = new Object();
        obj.b = str;
        int i = hs9Var.d;
        hs9Var.d = i + 1;
        obj.c = i;
        obj.d = true;
        hs9Var.e.add(obj);
    }

    public final TLRPC.TL_messages_stickerSet p0(long j) {
        return (TLRPC.TL_messages_stickerSet) this.J.f(j);
    }

    public final void p1() {
        ArrayList[] arrayListArr = this.g0;
        if (arrayListArr[3].isEmpty()) {
            return;
        }
        ArrayList arrayList = arrayListArr[3];
        this.z0 = (TLRPC.Document) arrayList.get(Utilities.b.nextInt(arrayList.size()));
        getFileLoader().X(er5.b(this.z0), this.z0, null, 0, 1);
    }

    public final void p2(TLRPC.Message message) {
        q2(message, false);
    }

    public final long q(ArrayList arrayList, boolean z) {
        long j = 0;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                TLRPC.StickerSet stickerSet = ((TLRPC.StickerSetCovered) arrayList.get(i)).set;
                if (!stickerSet.archived) {
                    j = r(j, stickerSet.id);
                    if (this.v0[z ? 1 : 0].contains(Long.valueOf(stickerSet.id))) {
                        j = r(j, 1L);
                    }
                }
            }
        }
        return j;
    }

    public final TLRPC.TL_messages_stickerSet q0(String str) {
        if (str == null) {
            return null;
        }
        return (TLRPC.TL_messages_stickerSet) this.O.get(str.toLowerCase());
    }

    public final void q1() {
        int i;
        boolean z = this.D0;
        ArrayList arrayList = this.C0;
        if (!z && arrayList.isEmpty()) {
            TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
            tL_messages_getStickers.emoticon = tx3.c("⭐").concat(tx3.c("⭐"));
            tL_messages_getStickers.hash = 0L;
            this.D0 = true;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getStickers, new et6(this, (byte) 3));
            return;
        }
        for (int i2 = 0; i2 < Math.min(arrayList.size(), 3); i2++) {
            if (i2 == 2) {
                i = arrayList.size() - 1;
            } else {
                i = i2;
            }
            TLRPC.Document document = (TLRPC.Document) arrayList.get(i);
            if (u87.X3(document)) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.A1 = false;
                imageReceiver.d0(er5.b(document), null, null, "webp", null, 1);
                dr5.z().J(imageReceiver, null);
                ImageReceiver imageReceiver2 = new ImageReceiver(null);
                imageReceiver2.A1 = false;
                imageReceiver2.b0(er5.d(u87.G1(document), document), null, null, null, "tgs", null, 1);
                dr5.z().J(imageReceiver2, null);
            }
        }
    }

    public final void q2(TLRPC.Message message, boolean z) {
        if (message != null) {
            TLRPC.Document G0 = u87.G0(message);
            String str = null;
            if (G0 != null) {
                int i = 0;
                while (true) {
                    if (i >= G0.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = G0.attributes.get(i);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                        TLRPC.InputStickerSet inputStickerSet = documentAttribute.stickerset;
                        if (!(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty)) {
                            str = inputStickerSet.short_name;
                        }
                    } else {
                        i++;
                    }
                }
            }
            if (!TextUtils.isEmpty(str)) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.O.get(str);
                if (tL_messages_stickerSet != null) {
                    int size = tL_messages_stickerSet.documents.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        TLRPC.Document document = tL_messages_stickerSet.documents.get(i2);
                        if (document.id == G0.id && document.dc_id == G0.dc_id) {
                            message.stickerVerified = 1;
                            return;
                        }
                    }
                } else if (z) {
                    pl.e3(new kl6(this, message, str, (byte) 3));
                } else {
                    r2(message, str);
                }
            }
        }
    }

    public final void r1(TLRPC.StickerSetCovered stickerSetCovered) {
        TLRPC.StickerSet stickerSet;
        TLRPC.PhotoSize x;
        String str;
        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && (x = qe4.x(stickerSet.thumbs, 90, false, null, false)) != null) {
            TLRPC.Document document = stickerSetCovered.cover;
            if (document == null) {
                if (!stickerSetCovered.covers.isEmpty()) {
                    document = stickerSetCovered.covers.get(0);
                } else {
                    return;
                }
            }
            er5 k = er5.k(x, document, stickerSetCovered.set.thumb_version);
            if (k != null) {
                if (k.p == 1) {
                    str = "tgs";
                } else {
                    str = "webp";
                }
                getFileLoader().X(k, stickerSetCovered, str, 3, 1);
            }
        }
    }

    public final void r2(TLRPC.Message message, String str) {
        HashMap hashMap = this.b0;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(message);
        TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
        tL_messages_getStickerSet.stickerset = u87.k1(message);
        getConnectionsManager().sendRequest(tL_messages_getStickerSet, new zt6(this, str, (byte) 0));
    }

    public final String s0(long j) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.J.f(j);
        if (tL_messages_stickerSet != null) {
            return tL_messages_stickerSet.set.short_name;
        }
        bm6[] bm6VarArr = this.u0;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) bm6VarArr[0].f(j);
        if (stickerSetCovered != null) {
            return stickerSetCovered.set.short_name;
        }
        TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) bm6VarArr[1].f(j);
        if (stickerSetCovered2 != null) {
            return stickerSetCovered2.set.short_name;
        }
        return null;
    }

    public final void s1(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        TLRPC.StickerSet stickerSet;
        TLRPC.PhotoSize x;
        ArrayList<TLRPC.Document> arrayList;
        er5 k;
        String str;
        if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && (x = qe4.x(stickerSet.thumbs, 90, false, null, false)) != null && (arrayList = tL_messages_stickerSet.documents) != null && !arrayList.isEmpty() && (k = er5.k(x, arrayList.get(0), tL_messages_stickerSet.set.thumb_version)) != null) {
            if (k.p == 1) {
                str = "tgs";
            } else {
                str = "webp";
            }
            getFileLoader().X(k, tL_messages_stickerSet, str, 3, 1);
        }
    }

    public final ArrayList t0(int i) {
        ArrayList[] arrayListArr = this.H;
        if (i == 3) {
            return arrayListArr[2];
        }
        return arrayListArr[i];
    }

    public final void t1(int i, TLRPC.TL_messages_allStickers tL_messages_allStickers, Runnable runnable) {
        final bm6 bm6Var;
        final TLRPC.TL_messages_allStickers tL_messages_allStickers2;
        final int i2;
        final ArrayList arrayList = new ArrayList();
        if (tL_messages_allStickers.sets.isEmpty()) {
            B1(i, arrayList, false, (int) (System.currentTimeMillis() / 1000), tL_messages_allStickers.hash2, runnable);
            return;
        }
        iw6 iw6Var = this;
        int i3 = i;
        bm6 bm6Var2 = new bm6();
        int i4 = 0;
        while (i4 < tL_messages_allStickers.sets.size()) {
            final TLRPC.StickerSet stickerSet = tL_messages_allStickers.sets.get(i4);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) iw6Var.J.f(stickerSet.id);
            if (tL_messages_stickerSet != null) {
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
                if (stickerSet2.hash == stickerSet.hash) {
                    stickerSet2.archived = stickerSet.archived;
                    stickerSet2.installed = stickerSet.installed;
                    stickerSet2.official = stickerSet.official;
                    bm6Var2.k(stickerSet2.id, tL_messages_stickerSet);
                    arrayList.add(tL_messages_stickerSet);
                    if (bm6Var2.m() == tL_messages_allStickers.sets.size()) {
                        iw6Var.B1(i3, arrayList, false, (int) (System.currentTimeMillis() / 1000), tL_messages_allStickers.hash2, null);
                    }
                    bm6Var = bm6Var2;
                    tL_messages_allStickers2 = tL_messages_allStickers;
                    i2 = i4;
                    i4 = i2 + 1;
                    bm6Var2 = bm6Var;
                    tL_messages_allStickers = tL_messages_allStickers2;
                }
            }
            arrayList.add(null);
            TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            tL_messages_getStickerSet.stickerset = tL_inputStickerSetID;
            tL_inputStickerSetID.id = stickerSet.id;
            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
            ConnectionsManager connectionsManager = iw6Var.getConnectionsManager();
            final int i5 = i3;
            final iw6 iw6Var2 = iw6Var;
            bm6Var = bm6Var2;
            tL_messages_allStickers2 = tL_messages_allStickers;
            i2 = i4;
            RequestDelegate requestDelegate = new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    pl.e3(new hn3(iw6.this, tLObject, arrayList, i2, bm6Var, stickerSet, tL_messages_allStickers2, i5));
                }
            };
            iw6Var = iw6Var2;
            i3 = i5;
            connectionsManager.sendRequest(tL_messages_getStickerSet, requestDelegate);
            i4 = i2 + 1;
            bm6Var2 = bm6Var;
            tL_messages_allStickers = tL_messages_allStickers2;
        }
        runnable.run();
    }

    public final boolean u() {
        if (this.X[0] && this.H[0].size() < 5 && this.g0[2].isEmpty()) {
            return false;
        }
        return true;
    }

    public final void u1(String str, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z2, int i) {
        pl.e3(new yt6(this, str, (byte) 5));
        Utilities.d.b(new kv6(this, z2, tL_messages_stickerSet, i, str, z));
    }

    public final void v0(long j) {
        w0(j, true);
    }

    public final void v1(final boolean z, final ArrayList arrayList, final ArrayList arrayList2, final boolean z2, final boolean z3, final int i, final long j) {
        pl.e3(new iv6(this, z, (byte) 0));
        Utilities.d.b(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.jv6.run():void");
            }
        });
    }

    public final void w(boolean z) {
        if (z) {
            this.x = 0;
            int[] iArr = this.r0;
            iArr[0] = 0;
            iArr[1] = 0;
        }
        Y0(false, true, false, 2);
        Y0(false, true, false, 3);
        Y0(false, false, true, 7);
        z();
        y();
        C();
        if (!this.c && (!this.d || Math.abs((System.currentTimeMillis() / 1000) - this.e) >= 3600)) {
            H0(true, false, null);
        }
        if (!this.F && (this.E == null || Math.abs((System.currentTimeMillis() / 1000) - this.G) >= 3600)) {
            U0(true);
        }
        B();
        E();
        if (getUserConfig().e0 != null) {
            String str = getUserConfig().e0;
            TLRPC.TL_messages_stickerSet q0 = q0(str);
            if (q0 == null) {
                q0 = o0(str);
            }
            if (q0 == null) {
                d0(this.currentAccount).e1(str, false, true);
            }
        }
        if (!this.o0 && System.currentTimeMillis() - getUserConfig().i0 >= 86400000) {
            this.o0 = true;
            TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
            tL_messages_getStickerSet.stickerset = new TLRPC.TL_inputStickerSetEmojiGenericAnimations();
            getConnectionsManager().sendRequest(tL_messages_getStickerSet, new et6(this, (byte) 0));
        }
        getMessagesController().E0();
    }

    public final void w0(long j, boolean z) {
        int i;
        int i2;
        ArrayList arrayList;
        TLRPC.TL_topPeer tL_topPeer;
        int i3;
        if (!getUserConfig().W) {
            return;
        }
        ygc userConfig = getUserConfig();
        if (z) {
            i = userConfig.G;
        } else {
            i = userConfig.F;
        }
        int i4 = 1;
        if (i != 0) {
            i2 = Math.max(1, ((int) (System.currentTimeMillis() / 1000)) - i);
        } else {
            i2 = 60;
        }
        if (z) {
            arrayList = this.l1;
        } else {
            arrayList = this.k1;
        }
        int i5 = 0;
        while (true) {
            if (i5 < arrayList.size()) {
                tL_topPeer = (TLRPC.TL_topPeer) arrayList.get(i5);
                if (tL_topPeer.peer.user_id == j) {
                    break;
                }
                i5++;
            } else {
                tL_topPeer = null;
                break;
            }
        }
        if (tL_topPeer == null) {
            tL_topPeer = new TLRPC.TL_topPeer();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_topPeer.peer = tL_peerUser;
            tL_peerUser.user_id = j;
            arrayList.add(tL_topPeer);
        }
        tL_topPeer.rating = Math.exp(i2 / getMessagesController().U2) + tL_topPeer.rating;
        Collections.sort(arrayList, new ed6((byte) 4));
        if (arrayList.size() > 20) {
            en4.v(1, arrayList);
        }
        if (z) {
            i4 = 3;
        }
        getMessagesStorage().a.b(new av6(this, j, i4, tL_topPeer.rating));
        es7 notificationCenter = getNotificationCenter();
        if (z) {
            i3 = es7.U0;
        } else {
            i3 = es7.T0;
        }
        notificationCenter.k(i3, new Object[0]);
    }

    public final void w1(final TLRPC.messages_Messages messages_messages, final long j, int i, int i2, final int i3, final int i4, long j2, final int i5, final int i6, final boolean z, final int i7) {
        long j3;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z2;
        ArrayList<TLRPC.Message> arrayList;
        int i12;
        if (e21.a) {
            ArrayList<TLRPC.Message> arrayList2 = messages_messages.messages;
            if (arrayList2 != null) {
                i12 = arrayList2.size();
            } else {
                i12 = 0;
            }
            StringBuilder sb = new StringBuilder("process load media messagesCount ");
            sb.append(i12);
            sb.append(" did ");
            j3 = j;
            sb.append(j3);
            sb.append(" topicId ");
            sb.append(j2);
            sb.append(" count = ");
            i8 = i;
            i9 = i2;
            zt2.w(sb, i8, " max_id=", i9, " min_id=");
            i10 = i4;
            zt2.w(sb, i3, " type = ", i10, " cache = ");
            i11 = i6;
            zt2.w(sb, i5, " classGuid = ", i11, " topReached=");
            z2 = z;
            sb.append(z2);
            ve4.b(sb.toString());
        } else {
            j3 = j;
            i8 = i;
            i9 = i2;
            i10 = i4;
            i11 = i6;
            z2 = z;
        }
        if (i5 != 0 && (arrayList = messages_messages.messages) != null && (((arrayList.isEmpty() && i3 == 0) || (messages_messages.messages.size() <= 1 && i3 != 0)) && !vh3.B(j3))) {
            if (i5 == 2) {
                return;
            }
            Q0(j, i8, i9, i3, i10, j2, 0, i11, i7, null, null);
            return;
        }
        if (i5 == 0) {
            dr5.T(messages_messages.messages);
            getMessagesStorage().o1(messages_messages.users, messages_messages.chats, true, true);
            getMessagesStorage().a.b(new uu6(this, i3, messages_messages.messages, z2, j, i2, i4, j2));
        }
        Utilities.g.b(new Runnable() {
            @Override
            public final void run() {
                TLRPC.messages_Messages messages_messages2;
                iw6 iw6Var;
                bm6 bm6Var = new bm6();
                int i13 = 0;
                while (true) {
                    messages_messages2 = messages_messages;
                    if (i13 >= messages_messages2.users.size()) {
                        break;
                    }
                    TLRPC.User user = messages_messages2.users.get(i13);
                    bm6Var.k(user.id, user);
                    i13++;
                }
                ArrayList arrayList3 = new ArrayList();
                int i14 = 0;
                while (true) {
                    int size = messages_messages2.messages.size();
                    iw6Var = iw6.this;
                    if (i14 >= size) {
                        break;
                    }
                    u87 u87Var = new u87(iw6Var.currentAccount, messages_messages2.messages.get(i14), bm6Var, (bm6) null, true, false);
                    u87Var.Q();
                    arrayList3.add(u87Var);
                    i14++;
                }
                iw6Var.getFileLoader().m(arrayList3);
                boolean z3 = i5;
                long j4 = j;
                gu6 gu6Var = new gu6(iw6Var, messages_messages2, z3 ? 1 : 0, j4, arrayList3, i6, i4, z, i3, i7, (byte) 0);
                if (iw6Var.getMessagesController().l4.u(j4)) {
                    iw6Var.getMessagesStorage().a.b(new kl6(iw6Var, arrayList3, gu6Var, (byte) 4));
                } else {
                    gu6Var.run();
                }
            }
        });
    }

    public final void x() {
        if (getUserConfig().f0 != null) {
            String str = getUserConfig().f0;
            TLRPC.TL_messages_stickerSet q0 = q0(str);
            if (q0 == null) {
                q0 = o0(str);
            }
            if (q0 == null) {
                d0(this.currentAccount).e1(str, false, true);
            }
        }
        if (!this.p0 && System.currentTimeMillis() - getUserConfig().j0 >= 86400000) {
            this.p0 = true;
            TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
            tL_messages_getStickerSet.stickerset = new TLRPC.TL_inputStickerSetEmojiDefaultTopicIcons();
            getConnectionsManager().sendRequest(tL_messages_getStickerSet, new et6(this, (byte) 6));
        }
    }

    public final void x0(long j) {
        TLRPC.User X12;
        if (getUserConfig().W && vh3.D(j) && (X12 = getMessagesController().X1(Long.valueOf(j))) != null && !X12.bot && !X12.self) {
            getMessagesStorage().a.b(new ju6(this, j, (byte) 2));
        }
    }

    public final void x1(TLRPC.TL_attachMenuBots tL_attachMenuBots, long j, int i, boolean z) {
        boolean z2;
        if (tL_attachMenuBots != null && i != 0) {
            this.b = tL_attachMenuBots;
            this.a = j;
        }
        SharedPreferences.Editor edit = getMessagesController().a4.edit();
        this.e = i;
        edit.putInt("menuBotsUpdateDate", i).commit();
        this.d = true;
        if (tL_attachMenuBots != null) {
            if (!z) {
                getMessagesStorage().o1(tL_attachMenuBots.users, null, true, true);
            }
            getMessagesController().k4(tL_attachMenuBots.users, z);
            pl.e3(new ht6(this, (byte) 0));
            z2 = false;
            for (int i2 = 0; i2 < tL_attachMenuBots.bots.size(); i2++) {
                if (tL_attachMenuBots.bots.get(i2) instanceof TLRPC.TL_attachMenuBot_layer162) {
                    tL_attachMenuBots.bots.get(i2).show_in_attach_menu = true;
                    z2 = true;
                }
            }
        } else {
            z2 = false;
        }
        if (!z) {
            getMessagesStorage().a.b(new ub7(this, tL_attachMenuBots, j, i, (byte) 7));
        } else if (z2 || Math.abs((System.currentTimeMillis() / 1000) - i) >= 3600) {
            H0(false, true, null);
        }
    }

    public final void y() {
        if (!this.x0[1]) {
            if (!this.y0[1] || Math.abs((System.currentTimeMillis() / 1000) - this.r0[1]) >= 3600) {
                N0(true, true);
            }
        }
    }

    public final void y1(TLRPC.TL_help_premiumPromo tL_help_premiumPromo, int i, boolean z) {
        if (tL_help_premiumPromo != null) {
            this.E = tL_help_premiumPromo;
            this.G = i;
            getMessagesController().k4(tL_help_premiumPromo.users, z);
            pl.e3(new ht6(this, (byte) 3));
        }
        if (!z) {
            if (tL_help_premiumPromo != null) {
                getMessagesStorage().a.b(new fa5(this, tL_help_premiumPromo, i, (byte) 7));
            }
            this.F = false;
        } else if (tL_help_premiumPromo != null && Math.abs((System.currentTimeMillis() / 1000) - i) < 86400) {
            this.F = false;
        } else {
            U0(false);
        }
    }

    public final void z() {
        if (!this.x0[0]) {
            if (!this.y0[0] || Math.abs((System.currentTimeMillis() / 1000) - this.r0[0]) >= 3600) {
                N0(false, true);
            }
        }
    }

    public final void z0(long r20, int r22, defpackage.yu0 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw6.z0(long, int, yu0):void");
    }

    public final void z1(int i, int i2, ArrayList arrayList, boolean z) {
        ArrayList arrayList2;
        if (arrayList != null && i2 != 0) {
            ArrayList arrayList3 = this.h;
            arrayList3.clear();
            HashMap hashMap = this.r;
            hashMap.clear();
            ArrayList arrayList4 = this.n;
            arrayList4.clear();
            arrayList3.addAll(arrayList);
            for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                ((TLRPC.TL_availableReaction) arrayList3.get(i3)).positionInList = i3;
                hashMap.put(((TLRPC.TL_availableReaction) arrayList3.get(i3)).reaction, (TLRPC.TL_availableReaction) arrayList3.get(i3));
                if (!((TLRPC.TL_availableReaction) arrayList3.get(i3)).inactive) {
                    arrayList4.add((TLRPC.TL_availableReaction) arrayList3.get(i3));
                }
            }
            this.f = i;
        }
        this.x = i2;
        if (arrayList != null) {
            pl.e3(new ht6(this, (byte) 8));
        }
        this.w = false;
        if (!z) {
            if (arrayList != null) {
                arrayList2 = new ArrayList(arrayList);
            } else {
                arrayList2 = null;
            }
            getMessagesStorage().a.b(new st6(this, arrayList2, i, i2, (byte) 1));
            return;
        }
        System.currentTimeMillis();
        V0(false, Integer.valueOf(i));
    }
}
