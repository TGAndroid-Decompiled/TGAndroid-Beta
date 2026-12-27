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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.WalletEngine2;
public final class q57 extends ii0 {
    public static final Pattern X1 = Pattern.compile("\\*\\*(.+?)\\*\\*");
    public static final Pattern Y1 = Pattern.compile("__(.+?)__");
    public static final Pattern Z1 = Pattern.compile("\\|\\|(.+?)\\|\\|");
    public static final Pattern a2 = Pattern.compile("~~(.+?)~~");
    public static final String b2 = "org.telegram.messenger.SHORTCUT_SHARE";
    public static volatile q57[] c2 = new q57[4];
    public static final Object[] d2 = new Object[4];
    public static Paint e2;
    public static Paint f2;
    public static RectF g2;
    private static Path h2;
    public static final boolean i2;
    public static final cm6 j2;
    public static final Pattern k2;
    public final boolean[] A0;
    public boolean A1;
    public final boolean[] B0;
    public final HashMap B1;
    public TLRPC.Document C0;
    public final fv6 C1;
    public final c4a D0;
    public final HashMap D1;
    public final ArrayList E0;
    public final fv6 E1;
    public final ArrayList F0;
    public final HashMap F1;
    public boolean G0;
    public final HashSet G1;
    public TLRPC.TL_help_premiumPromo H;
    public final long[] H0;
    public boolean H1;
    public boolean I;
    public final ArrayList[] I0;
    public final ArrayList I1;
    public int J;
    public final Long[] J0;
    public final ArrayList J1;
    public final ArrayList[] K;
    public final boolean[] K0;
    public final ArrayList K1;
    public final fv6[] L;
    public final boolean[] L0;
    public boolean L1;
    public final fv6 M;
    public final HashSet M0;
    public boolean M1;
    public final fv6 N;
    public boolean N0;
    public boolean N1;
    public final ArrayList O;
    public final HashMap O0;
    public boolean O1;
    public final ArrayList P;
    public int P0;
    public TLRPC.TL_emojiList P1;
    public final fv6 Q;
    public int Q0;
    public TLRPC.TL_emojiList Q1;
    public final ConcurrentHashMap R;
    public long R0;
    public TLRPC.TL_emojiList R1;
    public TLRPC.TL_messages_stickerSet S;
    public long S0;
    public TLRPC.TL_emojiList S1;
    public TLRPC.TL_messages_stickerSet T;
    public long T0;
    public boolean T1;
    public final HashMap U;
    public jm9 U0;
    public final fv6 U1;
    public final fv6 V;
    public int V0;
    public final HashMap V1;
    public final HashSet W;
    public int W0;
    public final LruCache W1;
    public final fv6 X;
    public TLRPC.User X0;
    public final Runnable[] Y;
    public TLRPC.Chat Y0;
    public final boolean[] Z;
    public int Z0;
    public long a;
    public final boolean[] a0;
    public final int[] a1;
    public TLRPC.TL_attachMenuBots b;
    public final long[] b0;
    public final boolean[] b1;
    public boolean c;
    public final int[] c0;
    public final ArrayList c1;
    public boolean d;
    public final HashMap d0;
    public final ArrayList d1;
    public int e;
    public final HashMap e0;
    public ArrayList e1;
    public int f;
    public final int[] f0;
    public final SparseArray[] f1;
    public fv6 g0;
    public final ArrayList g1;
    public final ArrayList h;
    public HashMap h0;
    public String h1;
    public HashMap i0;
    public int i1;
    public final ArrayList[] j0;
    public boolean j1;
    public final boolean[] k0;
    public boolean k1;
    public final boolean[] l0;
    public boolean l1;
    public ArrayList m0;
    public ArrayList m1;
    public final ArrayList n;
    public boolean n0;
    public ArrayList n1;
    public boolean o0;
    public ArrayList o1;
    public boolean p0;
    public ArrayList p1;
    public boolean q0;
    public boolean q1;
    public final HashMap r;
    public boolean r0;
    public boolean r1;
    public String s;
    public boolean s0;
    public final HashMap s1;
    public final long[] t0;
    public final fv6 t1;
    public final int[] u0;
    public final fv6 u1;
    public boolean v0;
    public SharedPreferences v1;
    public boolean w;
    public final ArrayList[] w0;
    public final fv6 w1;
    public int x;
    public final fv6[] x0;
    public final fv6 x1;
    public boolean y;
    public final ArrayList[] y0;
    public final fv6 y1;
    public final ArrayList[] z0;
    public final SharedPreferences z1;

    static {
        for (int i = 0; i < 4; i++) {
            d2[i] = new Object();
        }
        i2 = true;
        j2 = new cm6((byte) 10);
        k2 = Pattern.compile("(?<![A-Za-z0-9_+/=:-])(?:-?[0-9]{1,10}:[0-9a-fA-F]{64}|[A-Za-z0-9_+/-]{48})(?![A-Za-z0-9_+/=:-])");
    }

    public q57(int i) {
        super(i);
        SharedPreferences l;
        String key;
        long longValue;
        SerializedData serializedData;
        boolean z;
        int i3;
        long j;
        this.b = new TLRPC.TL_attachMenuBots();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.K = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(0), new ArrayList(), new ArrayList(), new ArrayList()};
        this.L = new fv6[]{new fv6(), new fv6(), new fv6(), new fv6(), new fv6(), new fv6()};
        this.M = new fv6();
        this.N = new fv6();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new fv6();
        this.R = new ConcurrentHashMap(100, 1.0f, 1);
        this.S = null;
        this.T = null;
        this.U = new HashMap();
        this.V = new fv6();
        this.W = new HashSet();
        this.X = new fv6();
        this.Y = new Runnable[7];
        this.Z = new boolean[7];
        this.a0 = new boolean[7];
        this.b0 = new long[7];
        this.c0 = new int[7];
        this.d0 = new HashMap();
        this.e0 = new HashMap();
        this.f0 = new int[7];
        this.g0 = new fv6();
        this.h0 = new HashMap();
        this.i0 = new HashMap();
        this.j0 = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList()};
        this.k0 = new boolean[9];
        this.l0 = new boolean[9];
        this.m0 = new ArrayList();
        this.t0 = new long[2];
        this.u0 = new int[2];
        this.w0 = new ArrayList[]{new ArrayList(), new ArrayList()};
        this.x0 = new fv6[]{new fv6(), new fv6()};
        this.y0 = new ArrayList[]{new ArrayList(), new ArrayList()};
        this.z0 = new ArrayList[]{new ArrayList(), new ArrayList()};
        this.A0 = new boolean[2];
        this.B0 = new boolean[2];
        this.E0 = new ArrayList();
        this.F0 = new ArrayList();
        this.H0 = new long[4];
        this.I0 = new ArrayList[4];
        this.J0 = new Long[4];
        this.K0 = new boolean[4];
        this.L0 = new boolean[4];
        this.M0 = new HashSet();
        this.O0 = new HashMap();
        this.a1 = new int[]{0, 0};
        this.b1 = new boolean[]{false, false};
        this.c1 = new ArrayList();
        this.d1 = new ArrayList();
        this.e1 = new ArrayList();
        this.f1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.g1 = new ArrayList();
        this.m1 = new ArrayList();
        this.n1 = new ArrayList();
        this.o1 = new ArrayList();
        this.p1 = new ArrayList();
        this.s1 = new HashMap();
        this.t1 = new fv6();
        this.u1 = new fv6();
        this.w1 = new fv6();
        this.x1 = new fv6();
        this.y1 = new fv6();
        this.B1 = new HashMap();
        this.C1 = new fv6();
        this.D1 = new HashMap();
        this.E1 = new fv6();
        this.F1 = new HashMap();
        this.G1 = new HashSet();
        this.H1 = false;
        this.I1 = new ArrayList();
        this.J1 = new ArrayList();
        this.K1 = new ArrayList();
        this.T1 = false;
        this.U1 = new fv6();
        this.V1 = new HashMap();
        this.W1 = new LruCache(25);
        if (this.currentAccount == 0) {
            l = a.b.getSharedPreferences("drafts", 0);
            this.z1 = l;
        } else {
            l = xr1.l(new StringBuilder("drafts"), this.currentAccount, a.b, 0);
            this.z1 = l;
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
                        fv6 fv6Var = (fv6) this.x1.f(longValue);
                        if (fv6Var == null) {
                            fv6Var = new fv6();
                            this.x1.k(longValue, fv6Var);
                        }
                        if (key.startsWith("t_")) {
                            j = Utilities.A(key.substring(key.lastIndexOf(95) + 1)).longValue();
                        } else {
                            j = 0;
                        }
                        fv6Var.k(j, TLdeserialize);
                    }
                    serializedData.cleanup();
                }
            } else {
                z = false;
            }
            TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            if (TLdeserialize2 != null) {
                TLdeserialize2.readAttachPath(serializedData, getUserConfig().n);
                fv6 fv6Var2 = (fv6) this.y1.f(longValue);
                if (fv6Var2 == null) {
                    fv6Var2 = new fv6();
                    this.y1.k(longValue, fv6Var2);
                }
                if (z) {
                    i3 = Utilities.z(key.substring(key.lastIndexOf(95) + 1)).intValue();
                } else {
                    i3 = 0;
                }
                fv6Var2.k(i3, TLdeserialize2);
                if (TLdeserialize2.reply_to != null) {
                    arrayList.add(TLdeserialize2);
                }
            }
            serializedData.cleanup();
        }
        if (!arrayList.isEmpty()) {
            getMessagesStorage().a.b(new b47(this, arrayList, (byte) 1));
        }
        f1("tg_placeholders_android", false, true);
        SharedPreferences l2 = xr1.l(new StringBuilder("emojithemes_config_"), this.currentAccount, a.b, 0);
        int i4 = l2.getInt("count", 0);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new si2(b64.b(this.currentAccount)));
        for (int i5 = 0; i5 < i4; i5++) {
            SerializedData serializedData2 = new SerializedData(Utilities.v(l2.getString("theme_" + i5, "")));
            try {
                b64 c = b64.c(this.currentAccount, TLRPC.Theme.TLdeserialize(serializedData2, serializedData2.readInt32(true), true));
                if (c.f.size() >= 4) {
                    arrayList2.add(new si2(c));
                }
                fj2.s.b(new z15((Object) this, (Object) arrayList2, false, (byte) 9));
            } catch (Throwable th) {
                mk4.g(th, true);
            }
        }
        Y0(false);
        J0(false);
        J0(true);
        this.D0 = new c4a(this.currentAccount);
        this.e = getMessagesController().d4.getInt("menuBotsUpdateDate", 0);
    }

    public static boolean B(int r5, java.util.ArrayList r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q57.B(int, java.util.ArrayList, boolean):boolean");
    }

    public static boolean B0(q3c q3cVar) {
        if (q3cVar != null) {
            if (q3cVar.tone != null || !TextUtils.isEmpty(q3cVar.to_lang) || q3cVar.emojify) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean C0(int i, long j) {
        String str;
        if (Build.VERSION.SDK_INT >= 26) {
            if (i == 0) {
                str = "sdid_";
            } else {
                str = "bdid_";
            }
            String m = qz6.m(j, str);
            List l = y2b.l(a.b);
            for (int i3 = 0; i3 < l.size(); i3++) {
                if (((t2b) l.get(i3)).b.equals(m)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharacterStyle M(CharacterStyle characterStyle, gqd gqdVar, gqd gqdVar2, boolean z) {
        gqd gqdVar3 = new gqd(gqdVar);
        if (gqdVar2 != null) {
            if (z) {
                gqdVar3.c(gqdVar2);
            } else {
                gqdVar3.a = gqdVar2.a;
                gqdVar3.d = gqdVar2.d;
            }
        }
        if (characterStyle instanceof hqd) {
            return new hqd(gqdVar3, 0);
        }
        if (characterStyle instanceof rce) {
            return new rce(((rce) characterStyle).getURL(), gqdVar3);
        }
        return null;
    }

    public static boolean N(ArrayList arrayList, ArrayList arrayList2) {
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

    public static void P1(ArrayList arrayList) {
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

    public static ArrayList X0(SharedPreferences sharedPreferences) {
        int i = sharedPreferences.getInt("count", 0);
        ArrayList arrayList = new ArrayList(i);
        if (i > 0) {
            for (int i3 = 0; i3 < i; i3++) {
                SerializedData serializedData = new SerializedData(Utilities.v(sharedPreferences.getString("object_" + i3, "")));
                try {
                    arrayList.add(TLRPC.Reaction.TLdeserialize(serializedData, serializedData.readInt32(true), true));
                } catch (Throwable th) {
                    mk4.g(th, true);
                }
            }
        }
        return arrayList;
    }

    public static void X1(SharedPreferences sharedPreferences, long j, ArrayList arrayList) {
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

    public static void a(ArrayList arrayList, CharSequence charSequence, Paint.FontMetricsInt fontMetricsInt) {
        ao[] aoVarArr;
        ao aoVar;
        if (arrayList != null) {
            Spannable spannable = (Spannable) charSequence;
            for (ao aoVar2 : (ao[]) spannable.getSpans(0, spannable.length(), ao.class)) {
                if (aoVar2 != null) {
                    spannable.removeSpan(aoVar2);
                }
            }
            for (int i = 0; i < arrayList.size(); i++) {
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i);
                if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                    int i3 = messageEntity.offset;
                    int i4 = messageEntity.length + i3;
                    if (i3 < i4 && i4 <= spannable.length()) {
                        if (tL_messageEntityCustomEmoji.document != null) {
                            aoVar = new ao(tL_messageEntityCustomEmoji.document, fontMetricsInt);
                        } else {
                            aoVar = new ao(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                        }
                        spannable.setSpan(aoVar, i3, i4, 33);
                    }
                }
            }
        }
    }

    public static TLRPC.TL_inputStickerSetID c0(TLRPC.StickerSet stickerSet) {
        if (stickerSet != null) {
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            tL_inputStickerSetID.id = stickerSet.id;
            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
            return tL_inputStickerSetID;
        }
        return null;
    }

    public static TLRPC.TL_inputStickerSetItem d0(TLRPC.Document document, String str) {
        TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
        tL_inputStickerSetItem.document = tL_inputDocument;
        tL_inputDocument.id = document.id;
        tL_inputDocument.access_hash = document.access_hash;
        tL_inputDocument.file_reference = document.file_reference;
        tL_inputStickerSetItem.emoji = str;
        return tL_inputStickerSetItem;
    }

    public static void e(int i, int i3, int i4, ArrayList arrayList) {
        if ((i & 256) != 0) {
            TLRPC.TL_messageEntitySpoiler tL_messageEntitySpoiler = new TLRPC.TL_messageEntitySpoiler();
            tL_messageEntitySpoiler.offset = i3;
            tL_messageEntitySpoiler.length = i4 - i3;
            arrayList.add(tL_messageEntitySpoiler);
        }
        if ((i & 1) != 0) {
            TLRPC.TL_messageEntityBold tL_messageEntityBold = new TLRPC.TL_messageEntityBold();
            tL_messageEntityBold.offset = i3;
            tL_messageEntityBold.length = i4 - i3;
            arrayList.add(tL_messageEntityBold);
        }
        if ((i & 2) != 0) {
            TLRPC.TL_messageEntityItalic tL_messageEntityItalic = new TLRPC.TL_messageEntityItalic();
            tL_messageEntityItalic.offset = i3;
            tL_messageEntityItalic.length = i4 - i3;
            arrayList.add(tL_messageEntityItalic);
        }
        if ((i & 4) != 0) {
            TLRPC.TL_messageEntityCode tL_messageEntityCode = new TLRPC.TL_messageEntityCode();
            tL_messageEntityCode.offset = i3;
            tL_messageEntityCode.length = i4 - i3;
            arrayList.add(tL_messageEntityCode);
        }
        if ((i & 8) != 0) {
            TLRPC.TL_messageEntityStrike tL_messageEntityStrike = new TLRPC.TL_messageEntityStrike();
            tL_messageEntityStrike.offset = i3;
            tL_messageEntityStrike.length = i4 - i3;
            arrayList.add(tL_messageEntityStrike);
        }
        if ((i & 16) != 0) {
            TLRPC.TL_messageEntityUnderline tL_messageEntityUnderline = new TLRPC.TL_messageEntityUnderline();
            tL_messageEntityUnderline.offset = i3;
            tL_messageEntityUnderline.length = i4 - i3;
            arrayList.add(tL_messageEntityUnderline);
        }
    }

    public static q57 e0(int i) {
        q57 q57Var;
        q57 q57Var2 = c2[i];
        if (q57Var2 == null) {
            synchronized (d2) {
                q57Var = c2[i];
                if (q57Var == null) {
                    q57[] q57VarArr = c2;
                    q57 q57Var3 = new q57(i);
                    q57VarArr[i] = q57Var3;
                    q57Var = q57Var3;
                }
            }
            return q57Var;
        }
        return q57Var2;
    }

    public static void f(defpackage.hqd r16, int r17, int r18, android.text.Spannable r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q57.f(hqd, int, int, android.text.Spannable, boolean):void");
    }

    public static void g(vh7 vh7Var, Spannable spannable) {
        i(vh7Var.k.entities, vh7Var.v, spannable, -1);
    }

    public static void h(ArrayList arrayList, CharSequence charSequence, Spannable spannable) {
        i(arrayList, charSequence, spannable, -1);
    }

    public static CharSequence h2(int i, int i3, CharSequence charSequence) {
        if (charSequence instanceof SpannableStringBuilder) {
            return charSequence.subSequence(i, i3);
        }
        if (charSequence instanceof SpannedString) {
            return ((SpannedString) charSequence).subSequence(i, i3);
        }
        return TextUtils.substring(charSequence, i, i3);
    }

    public static void i(ArrayList arrayList, CharSequence charSequence, Spannable spannable, int i) {
        int i3;
        ArrayList arrayList2;
        ArrayList v0;
        int i4;
        int i5;
        int i6;
        int i7;
        for (hqd hqdVar : (hqd[]) spannable.getSpans(0, spannable.length(), hqd.class)) {
            spannable.removeSpan(hqdVar);
        }
        int i8 = 1;
        int i9 = 100;
        if (arrayList != null && arrayList.size() > 100) {
            v0 = v0(arrayList, charSequence, i);
            i3 = 1;
        } else {
            if (arrayList != null && !arrayList.isEmpty() && charSequence != null && charSequence.length() != 0 && arrayList.size() <= 1000) {
                ArrayList arrayList3 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i10);
                    if (messageEntity != null) {
                        arrayList3.add(messageEntity);
                    }
                }
                Collections.sort(arrayList3, new cm6((byte) 9));
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList3.size();
                int i11 = 0;
                int i12 = 0;
                loop3: while (true) {
                    if (i11 < size2) {
                        TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList3.get(i11);
                        if (messageEntity2.length > 0 && (i6 = messageEntity2.offset) >= 0 && i6 < charSequence.length() && !(messageEntity2 instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                            ?? obj = new Object();
                            int i13 = messageEntity2.offset;
                            obj.b = i13;
                            obj.c = Math.min(messageEntity2.length, charSequence.length() - obj.b) + i13;
                            if (messageEntity2 instanceof TLRPC.TL_messageEntitySpoiler) {
                                i7 = 256;
                                obj.a = 256;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityStrike) {
                                i7 = 8;
                                obj.a = 8;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUnderline) {
                                i7 = 16;
                                obj.a = 16;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBold) {
                                obj.a = i8;
                                i7 = i8;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityItalic) {
                                i7 = 2;
                                obj.a = 2;
                            } else if (!(messageEntity2 instanceof TLRPC.TL_messageEntityCode) && !(messageEntity2 instanceof TLRPC.TL_messageEntityPre)) {
                                if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                    obj.a = 64;
                                    obj.d = messageEntity2;
                                } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                    obj.a = 64;
                                    obj.d = messageEntity2;
                                } else {
                                    i7 = 128;
                                    obj.a = 128;
                                    obj.d = messageEntity2;
                                }
                                i7 = 64;
                            } else {
                                i7 = 4;
                                obj.a = 4;
                            }
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                                i7 |= 1024;
                                obj.a = i7;
                            }
                            obj.a = i7 & i;
                            int size3 = arrayList4.size();
                            int i14 = 0;
                            while (true) {
                                if (i14 < size3) {
                                    i12++;
                                    if (i12 > 10000) {
                                        i3 = i8;
                                        break loop3;
                                    }
                                    gqd gqdVar = (gqd) arrayList4.get(i14);
                                    int i15 = obj.b;
                                    i3 = i8;
                                    int i16 = gqdVar.b;
                                    if (i15 > i16) {
                                        int i17 = gqdVar.c;
                                        if (i15 >= i17) {
                                            continue;
                                        } else if (obj.c < i17) {
                                            if (arrayList4.size() > 98) {
                                                break loop3;
                                            }
                                            gqd gqdVar2 = new gqd(obj);
                                            gqdVar2.c(gqdVar);
                                            arrayList4.add(i14 + 1, gqdVar2);
                                            gqd gqdVar3 = new gqd(gqdVar);
                                            gqdVar3.b = obj.c;
                                            i14 += 2;
                                            arrayList4.add(i14, gqdVar3);
                                            size3 += 2;
                                            int i18 = obj.b;
                                            obj.b = gqdVar.c;
                                            gqdVar.c = i18;
                                        } else if (arrayList4.size() >= i9) {
                                            break loop3;
                                        } else {
                                            gqd gqdVar4 = new gqd(obj);
                                            gqdVar4.c(gqdVar);
                                            gqdVar4.c = gqdVar.c;
                                            i14++;
                                            arrayList4.add(i14, gqdVar4);
                                            size3++;
                                            int i182 = obj.b;
                                            obj.b = gqdVar.c;
                                            gqdVar.c = i182;
                                        }
                                        i14++;
                                        i8 = i3;
                                        i9 = 100;
                                    } else {
                                        int i19 = obj.c;
                                        if (i16 >= i19) {
                                            continue;
                                        } else {
                                            int i20 = gqdVar.c;
                                            if (i19 == i20) {
                                                gqdVar.c(obj);
                                            } else if (i19 < i20) {
                                                if (arrayList4.size() >= 100) {
                                                    break loop3;
                                                }
                                                gqd gqdVar5 = new gqd(gqdVar);
                                                gqdVar5.c(obj);
                                                gqdVar5.c = obj.c;
                                                i14++;
                                                arrayList4.add(i14, gqdVar5);
                                                size3++;
                                                gqdVar.b = obj.c;
                                            } else if (arrayList4.size() >= 100) {
                                                break loop3;
                                            } else {
                                                gqd gqdVar6 = new gqd(obj);
                                                gqdVar6.b = gqdVar.c;
                                                i14++;
                                                arrayList4.add(i14, gqdVar6);
                                                size3++;
                                                gqdVar.c(obj);
                                            }
                                            obj.c = i16;
                                        }
                                        i14++;
                                        i8 = i3;
                                        i9 = 100;
                                    }
                                } else {
                                    i3 = i8;
                                    if (obj.b < obj.c) {
                                        i5 = 100;
                                        if (arrayList4.size() >= 100) {
                                            break;
                                        }
                                        arrayList4.add(obj);
                                    } else {
                                        i5 = 100;
                                    }
                                }
                            }
                        } else {
                            i3 = i8;
                            i5 = i9;
                        }
                        i11++;
                        i9 = i5;
                        i8 = i3;
                    } else {
                        i3 = i8;
                        int size4 = arrayList4.size();
                        for (int i21 = 0; i21 < size4; i21++) {
                            gqd gqdVar7 = (gqd) arrayList4.get(i21);
                            int i22 = gqdVar7.b;
                            if (i22 >= 0 && i22 < (i4 = gqdVar7.c) && i4 <= charSequence.length()) {
                            }
                        }
                        arrayList2 = arrayList4;
                    }
                }
            } else {
                i3 = 1;
                arrayList2 = new ArrayList();
            }
            if (arrayList2 != null) {
                v0 = arrayList2;
            } else {
                v0 = v0(arrayList, charSequence, i);
            }
        }
        for (int i23 = 0; i23 < Math.min(1000, v0.size()); i23++) {
            gqd gqdVar8 = (gqd) v0.get(i23);
            f(new hqd(gqdVar8, 0), gqdVar8.b, gqdVar8.c, spannable, i3);
        }
    }

    public static int i0(TLRPC.Message message) {
        if (message == null) {
            return -1;
        }
        TLRPC.MessageMedia r1 = vh7.r1(message);
        if (r1 instanceof TLRPC.TL_messageMediaPoll) {
            return 8;
        }
        if (r1 instanceof TLRPC.TL_messageMediaPhoto) {
            return 0;
        }
        if (r1 instanceof TLRPC.TL_messageMediaDocument) {
            TLRPC.Document document = r1.document;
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
            for (int i3 = 0; i3 < message.entities.size(); i3++) {
                TLRPC.MessageEntity messageEntity = message.entities.get(i3);
                if ((messageEntity instanceof TLRPC.TL_messageEntityUrl) || (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) || (messageEntity instanceof TLRPC.TL_messageEntityEmail)) {
                    return 3;
                }
            }
        }
        return -1;
    }

    public static void j(TLRPC.DraftMessage draftMessage, SpannableString spannableString) {
        i(draftMessage.entities, draftMessage.message, spannableString, 264);
    }

    public static boolean k(q3c q3cVar, q3c q3cVar2) {
        if (!B0(q3cVar) && !B0(q3cVar2)) {
            if (q3cVar.emojify != q3cVar2.emojify || !TextUtils.equals(q3cVar.to_lang, q3cVar2.to_lang) || !TL_aicompose.InputAiComposeTone.equals(q3cVar.tone, q3cVar2.tone)) {
                return false;
            }
            return true;
        } else if (B0(q3cVar) != B0(q3cVar2)) {
            return false;
        } else {
            return true;
        }
    }

    public static TLRPC.TL_attachMenuBotIcon m0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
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

    public static CharSequence m1(CharSequence charSequence, Pattern pattern, ArrayList arrayList, g45 g45Var) {
        boolean z;
        TLRPC.MessageEntity messageEntity;
        URLSpan[] uRLSpanArr;
        String str = charSequence;
        Matcher matcher = pattern.matcher(str);
        int i = 0;
        int i3 = 0;
        while (i <= matcher.regionEnd() && matcher.find(i)) {
            String group = matcher.group(1);
            if ((str instanceof Spannable) && (uRLSpanArr = (URLSpan[]) ((Spannable) str).getSpans(matcher.start() - i3, matcher.end() - i3, URLSpan.class)) != null && uRLSpanArr.length > 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                messageEntity = null;
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList.get(i4);
                    if (!(messageEntity2 instanceof TLRPC.TL_messageEntityPre) && !(messageEntity2 instanceof TLRPC.TL_messageEntityCode)) {
                        if ((messageEntity2 instanceof TLRPC.TL_messageEntityUrl) || (messageEntity2 instanceof TLRPC.TL_messageEntityTonAddress)) {
                            int i5 = messageEntity2.offset + messageEntity2.length;
                            if (!an.D1(matcher.start() - i3, matcher.start(1) - i3, messageEntity2.offset, i5)) {
                                if (!an.D1(matcher.end(1) - i3, matcher.end() - i3, messageEntity2.offset, i5)) {
                                    continue;
                                } else if ((messageEntity2 instanceof TLRPC.TL_messageEntityUrl) && i5 == matcher.end() - i3 && matcher.end(1) - i3 > messageEntity2.offset) {
                                    messageEntity = messageEntity2;
                                }
                            }
                            z = false;
                            break;
                        }
                    } else {
                        int i6 = messageEntity2.offset;
                        if (an.D1(matcher.start() - i3, matcher.end() - i3, i6, messageEntity2.length + i6)) {
                            z = false;
                            break;
                        }
                    }
                }
            } else {
                messageEntity = null;
            }
            if (z) {
                str = ((Object) str.subSequence(0, matcher.start() - i3)) + group + ((Object) str.subSequence(matcher.end() - i3, str.length()));
                TLRPC.MessageEntity messageEntity3 = (TLRPC.MessageEntity) g45Var.k(null);
                messageEntity3.offset = matcher.start() - i3;
                int length = group.length();
                messageEntity3.length = length;
                int i7 = messageEntity3.offset;
                int i8 = length + i7;
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    TLRPC.MessageEntity messageEntity4 = (TLRPC.MessageEntity) arrayList.get(i9);
                    int i10 = messageEntity4.offset;
                    if (i10 > i8) {
                        messageEntity4.offset = i10 - 4;
                    } else if (i10 > i7) {
                        messageEntity4.offset = i10 - 2;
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
                i3 += (matcher.end() - matcher.start()) - group.length();
                i = matcher.end();
            } else {
                i = matcher.start() + 1;
            }
        }
        return str;
    }

    public static void p1(ImageReceiver imageReceiver, oz5 oz5Var, String str) {
        if (!il6.e(8200)) {
            return;
        }
        imageReceiver.y1 = "preload";
        imageReceiver.R(0);
        imageReceiver.c0(oz5Var, str, null, null, 0, 11);
    }

    public static long q(int i, ArrayList arrayList) {
        long j = 0;
        if (arrayList == null) {
            return 0L;
        }
        int min = Math.min(i, arrayList.size());
        for (int i3 = 0; i3 < min; i3++) {
            TLRPC.Document document = (TLRPC.Document) arrayList.get(i3);
            if (document != null) {
                j = s(j, document.id);
            }
        }
        return j;
    }

    public static long s(long j, long j3) {
        long j4 = j ^ (j >>> 21);
        long j5 = j4 ^ (j4 << 35);
        return (j5 ^ (j5 >>> 4)) + j3;
    }

    public static long s0(TLRPC.Document document) {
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

    public static long t(ArrayList arrayList) {
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null) {
                TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) arrayList.get(i)).set;
                if (!stickerSet.archived) {
                    j = s(j, stickerSet.hash);
                }
            }
        }
        return j;
    }

    public static boolean u(TLRPC.Message message) {
        boolean z = message instanceof TLRPC.TL_message_secret;
        if (z && (((vh7.r1(message) instanceof TLRPC.TL_messageMediaPhoto) || vh7.X4(message) || vh7.F3(message)) && vh7.r1(message).ttl_seconds != 0 && vh7.r1(message).ttl_seconds <= 60)) {
            return false;
        }
        if ((!z && (message instanceof TLRPC.TL_message) && (((vh7.r1(message) instanceof TLRPC.TL_messageMediaPhoto) || (vh7.r1(message) instanceof TLRPC.TL_messageMediaDocument)) && vh7.r1(message).ttl_seconds != 0)) || i0(message) == -1) {
            return false;
        }
        return true;
    }

    public static ArrayList v0(ArrayList arrayList, CharSequence charSequence, int i) {
        int i3;
        int i4;
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null && !arrayList.isEmpty() && charSequence != null && charSequence.length() != 0 && arrayList.size() <= 1000) {
            ArrayList arrayList3 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            int i5 = 0;
            for (int i6 = 0; i6 < size; i6++) {
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i6);
                if (messageEntity != null) {
                    arrayList3.add(messageEntity);
                }
            }
            int i7 = 8;
            Collections.sort(arrayList3, new cm6((byte) 8));
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int[] iArr = new int[arrayList3.size() << 1];
            int size2 = arrayList3.size();
            int i8 = 0;
            int i9 = 0;
            while (i8 < size2) {
                TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList3.get(i8);
                if (messageEntity2.length > 0 && (i3 = messageEntity2.offset) >= 0 && i3 < charSequence.length()) {
                    int i10 = messageEntity2.offset;
                    int min = Math.min(messageEntity2.length, charSequence.length() - i10) + i10;
                    if (!(messageEntity2 instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                        ?? obj = new Object();
                        obj.b = i10;
                        obj.c = min;
                        if (messageEntity2 instanceof TLRPC.TL_messageEntitySpoiler) {
                            i4 = 256;
                            obj.a = 256;
                        } else {
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityStrike) {
                                obj.a = i7;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUnderline) {
                                i4 = 16;
                                obj.a = 16;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBold) {
                                obj.a = 1;
                                i4 = 1;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityItalic) {
                                i4 = 2;
                                obj.a = 2;
                            } else if (!(messageEntity2 instanceof TLRPC.TL_messageEntityCode) && !(messageEntity2 instanceof TLRPC.TL_messageEntityPre)) {
                                i7 = 64;
                                if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                    obj.a = 64;
                                    obj.d = messageEntity2;
                                } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                    obj.a = 64;
                                    obj.d = messageEntity2;
                                } else {
                                    i4 = 128;
                                    obj.a = 128;
                                    obj.d = messageEntity2;
                                }
                            } else {
                                i4 = 4;
                                obj.a = 4;
                            }
                            i4 = i7;
                        }
                        if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                            i4 |= 1024;
                            obj.a = i4;
                        }
                        obj.a = i4 & i;
                        arrayList4.add(obj);
                        int i11 = i9 + 1;
                        iArr[i9] = i10;
                        i9 += 2;
                        iArr[i11] = min;
                    }
                }
                i8++;
                i7 = 8;
            }
            if (i9 != 0) {
                Arrays.sort(iArr, 0, i9);
                int i12 = 0;
                loop2: while (i12 < i9) {
                    int i13 = iArr[i12];
                    while (i12 < i9) {
                        int i14 = iArr[i12];
                        if (i14 == i13) {
                            i12++;
                        } else {
                            int size3 = arrayList4.size();
                            gqd gqdVar = null;
                            int i15 = Integer.MIN_VALUE;
                            int i16 = i5;
                            while (i16 < size3) {
                                gqd gqdVar2 = (gqd) arrayList4.get(i16);
                                if (gqdVar2.b <= i13) {
                                    gqdVar = gqdVar;
                                    if (gqdVar2.c >= i14) {
                                        if (gqdVar == null) {
                                            ?? obj2 = new Object();
                                            obj2.b = i13;
                                            obj2.c = i14;
                                            gqdVar = obj2;
                                        }
                                        gqdVar.a |= gqdVar2.a;
                                        TLRPC.MessageEntity messageEntity3 = gqdVar2.d;
                                        if (messageEntity3 != null && (gqdVar.d == null || gqdVar2.b > i15)) {
                                            gqdVar.d = messageEntity3;
                                            i15 = gqdVar2.b;
                                        }
                                    }
                                }
                                i16++;
                                gqdVar = gqdVar;
                            }
                            if (gqdVar != null) {
                                if (!arrayList2.isEmpty()) {
                                    gqd gqdVar3 = (gqd) w50.g(1, arrayList2);
                                    if (gqdVar3.c == gqdVar.b && gqdVar3.a == gqdVar.a && gqdVar3.d == gqdVar.d) {
                                        gqdVar3.c = gqdVar.c;
                                    }
                                }
                                if (arrayList2.size() >= 1000) {
                                    arrayList2.clear();
                                    return arrayList2;
                                }
                                arrayList2.add(gqdVar);
                            }
                            i5 = 0;
                        }
                    }
                    break loop2;
                }
            }
        }
        return arrayList2;
    }

    public static boolean w(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLObject tLObject) {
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
        ArrayList<m1c> arrayList = tL_attachMenuBot.peer_types;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            m1c m1cVar = arrayList.get(i);
            i++;
            m1c m1cVar2 = m1cVar;
            if (m1cVar2 != m1c.attachMenuPeerTypeSameBotPM || user == null || !user.bot || user.id != tL_attachMenuBot.bot_id) {
                if (m1cVar2 != m1c.attachMenuPeerTypeBotPM || user == null || !user.bot || user.id == tL_attachMenuBot.bot_id) {
                    if (m1cVar2 != m1c.attachMenuPeerTypePM || user == null || user.bot) {
                        if (m1cVar2 != m1c.attachMenuPeerTypeChat || chat == null || yg2.V(chat)) {
                            if (m1cVar2 == m1c.attachMenuPeerTypeBroadcast && chat != null && yg2.V(chat)) {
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

    public static String z0(TLRPC.InputStickerSet inputStickerSet) {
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

    public final void A() {
        if (!this.A0[0]) {
            if (!this.B0[0] || Math.abs((System.currentTimeMillis() / 1000) - this.u0[0]) >= 3600) {
                O0(false, true);
            }
        }
    }

    public final void A0(long r20, int r22, defpackage.qw0 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q57.A0(long, int, qw0):void");
    }

    public final void A1(int i, int i3, ArrayList arrayList, boolean z) {
        ArrayList arrayList2;
        if (arrayList != null && i3 != 0) {
            ArrayList arrayList3 = this.h;
            arrayList3.clear();
            HashMap hashMap = this.r;
            hashMap.clear();
            ArrayList arrayList4 = this.n;
            arrayList4.clear();
            arrayList3.addAll(arrayList);
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                ((TLRPC.TL_availableReaction) arrayList3.get(i4)).positionInList = i4;
                hashMap.put(((TLRPC.TL_availableReaction) arrayList3.get(i4)).reaction, (TLRPC.TL_availableReaction) arrayList3.get(i4));
                if (!((TLRPC.TL_availableReaction) arrayList3.get(i4)).inactive) {
                    arrayList4.add((TLRPC.TL_availableReaction) arrayList3.get(i4));
                }
            }
            this.f = i;
        }
        this.x = i3;
        if (arrayList != null) {
            an.h3(new p27(this, (byte) 7));
        }
        this.w = false;
        if (!z) {
            if (arrayList != null) {
                arrayList2 = new ArrayList(arrayList);
            } else {
                arrayList2 = null;
            }
            getMessagesStorage().a.b(new y27(this, arrayList2, i, i3, (byte) 1));
            return;
        }
        System.currentTimeMillis();
        W0(false, Integer.valueOf(i));
    }

    public final void B1(int i, ArrayList arrayList, boolean z, int i3, final boolean z2) {
        final q57 q57Var;
        final int i4;
        final ArrayList arrayList2;
        final boolean z3;
        final int i5;
        if (arrayList != null) {
            q57Var = this;
            i4 = i;
            arrayList2 = arrayList;
            z3 = z;
            i5 = i3;
            getMessagesStorage().a.b(new Runnable() {
                @Override
                public final void run() {
                    int i6;
                    int i7;
                    q57 q57Var2 = q57.this;
                    ArrayList arrayList3 = arrayList2;
                    try {
                        SQLiteDatabase sQLiteDatabase = q57Var2.getMessagesStorage().b;
                        boolean z4 = z3;
                        byte b = i4;
                        if (z4) {
                            i6 = q57Var2.getMessagesController().d3;
                        } else if (b != 3 && b != 7) {
                            if (b == 2) {
                                i6 = q57Var2.getMessagesController().c3;
                            } else {
                                i6 = q57Var2.getMessagesController().b3;
                            }
                        } else {
                            i6 = 200;
                        }
                        sQLiteDatabase.beginTransaction();
                        SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO web_recent_v3 VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        int size = arrayList3.size();
                        if (z4) {
                            i7 = 2;
                        } else if (b == 0) {
                            i7 = 3;
                        } else if (b == 1) {
                            i7 = 4;
                        } else if (b == 3) {
                            i7 = 6;
                        } else if (b == 5) {
                            i7 = 7;
                        } else if (b == 7) {
                            i7 = 8;
                        } else {
                            i7 = 5;
                        }
                        boolean z5 = z2;
                        if (z5) {
                            sQLiteDatabase.executeFast("DELETE FROM web_recent_v3 WHERE type = " + i7).stepThis().dispose();
                        }
                        int i8 = 0;
                        while (i8 < size && i8 != i6) {
                            TLRPC.Document document = (TLRPC.Document) arrayList3.get(i8);
                            executeFast.requery();
                            StringBuilder sb = new StringBuilder();
                            sb.append("");
                            int i9 = i8;
                            sb.append(document.id);
                            executeFast.bindString(1, sb.toString());
                            executeFast.bindInteger(2, i7);
                            executeFast.bindString(3, "");
                            executeFast.bindString(4, "");
                            executeFast.bindString(5, "");
                            executeFast.bindInteger(6, 0);
                            executeFast.bindInteger(7, 0);
                            executeFast.bindInteger(8, 0);
                            int i10 = i5;
                            if (i10 == 0) {
                                i10 = size - i9;
                            }
                            executeFast.bindInteger(9, i10);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(document.getObjectSize());
                            document.serializeToStream(nativeByteBuffer);
                            executeFast.bindByteBuffer(10, nativeByteBuffer);
                            executeFast.step();
                            nativeByteBuffer.reuse();
                            i8 = i9 + 1;
                        }
                        executeFast.dispose();
                        sQLiteDatabase.commitTransaction();
                        if (!z5 && arrayList3.size() >= i6) {
                            sQLiteDatabase.beginTransaction();
                            while (i6 < arrayList3.size()) {
                                sQLiteDatabase.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + ((TLRPC.Document) arrayList3.get(i6)).id + "' AND type = " + i7).stepThis().dispose();
                                i6++;
                            }
                            sQLiteDatabase.commitTransaction();
                        }
                    } catch (Exception e) {
                        mk4.g(e, true);
                    }
                }
            });
        } else {
            q57Var = this;
            i4 = i;
            arrayList2 = arrayList;
            z3 = z;
            i5 = i3;
        }
        if (i5 == 0) {
            an.h3(new g57(q57Var, z3, i4, arrayList2));
        }
    }

    public final void C() {
        if (getUserConfig().f0 != null) {
            String str = getUserConfig().f0;
            TLRPC.TL_messages_stickerSet r0 = r0(str);
            if (r0 == null) {
                r0 = p0(str);
            }
            if (r0 == null) {
                e0(this.currentAccount).f1(str, false, true);
            }
        }
        if (!this.p0 && System.currentTimeMillis() - getUserConfig().j0 >= 86400000) {
            this.p0 = true;
            ?? tLMethod = new TLMethod();
            tLMethod.stickerset = new TLRPC.TL_inputStickerSetPremiumGifts();
            getConnectionsManager().sendRequest(tLMethod, new m27(this, (byte) 5));
        }
    }

    public final void C1(int i, ArrayList arrayList, boolean z, int i3, long j, Runnable runnable) {
        an.h3(new f53(this, i, (byte) 24));
        Utilities.d.b(new x27(this, z, arrayList, i3, j, i, runnable));
    }

    public final void D() {
        if (!this.w && Math.abs((System.currentTimeMillis() / 1000) - this.x) >= 3600) {
            W0(true, null);
        }
    }

    public final boolean D0(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList[] arrayListArr = this.j0;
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

    public final void D1(long j, long j3, TLRPC.DraftMessage draftMessage) {
        q3c q3cVar;
        if (draftMessage != null && (q3cVar = draftMessage.ai_style) != null) {
            H1(j, q3cVar);
        } else if (j3 == 0) {
            H1(j, null);
        }
    }

    public final void E(int i) {
        if (!this.Z[i]) {
            if (!this.a0[i] || Math.abs((System.currentTimeMillis() / 1000) - this.c0[i]) >= 3600) {
                d1(i, true, false);
            }
        }
    }

    public final boolean E0(long j, boolean z) {
        if (this.N.h(j) >= 0 || (z && this.O.contains(Long.valueOf(j)))) {
            if (z && this.P.contains(Long.valueOf(j))) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final void E1(e eVar, boolean z, int i, nnc nncVar) {
        e eVar2;
        int size = nncVar.sets.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.N.l(nncVar.sets.get(i3).set.id);
        }
        G0(i, false);
        getNotificationCenter().k(e38.a1, nncVar.sets);
        if (eVar != null && eVar.getParentActivity() != null) {
            Activity parentActivity = eVar.getParentActivity();
            if (z) {
                eVar2 = eVar;
            } else {
                eVar2 = null;
            }
            ArrayList<TLRPC.StickerSetCovered> arrayList = nncVar.sets;
            ?? alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            TLRPC.StickerSetCovered stickerSetCovered = arrayList.get(0);
            boolean z2 = stickerSetCovered.set.masks;
            df dfVar = alertDialog$Builder.a;
            if (z2) {
                alertDialog$Builder.d = true;
                dfVar.V = qo6.M0(2131754084, null);
            } else {
                alertDialog$Builder.d = false;
                dfVar.V = qo6.M0(2131754079, null);
            }
            alertDialog$Builder.c = new ArrayList(arrayList);
            alertDialog$Builder.e = eVar2;
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(parentActivity);
            qsd.X(textView, ord.A6, null);
            textView.setGravity(tzg.y());
            textView.setTextSize(1, 16.0f);
            textView.setPadding(an.M(23.0f), an.M(10.0f), an.M(23.0f), 0);
            if (stickerSetCovered.set.masks) {
                textView.setText(qo6.M0(2131754085, null));
            } else {
                textView.setText(qo6.M0(2131754080, null));
            }
            linearLayout.addView(textView, tzg.o(-2, -2));
            oo9 oo9Var = new oo9(parentActivity, null);
            dfVar.getContext();
            oo9Var.setLayoutManager(new xh6(1, false));
            oo9Var.setAdapter(new cob(alertDialog$Builder, parentActivity));
            oo9Var.setVerticalScrollBarEnabled(false);
            oo9Var.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
            oo9Var.setGlowColor(-657673);
            linearLayout.addView(oo9Var, tzg.k(0.0f, 10.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(qo6.M0(2131751964, null), new oga((byte) 24));
            if (eVar2 != null) {
                alertDialog$Builder.j(qo6.M0(2131745051, null), new qha(alertDialog$Builder, (byte) 23));
            }
            eVar.showDialog(dfVar);
        }
    }

    public final void F() {
        if (getUserConfig().g0 != null) {
            String str = getUserConfig().g0;
            TLRPC.TL_messages_stickerSet r0 = r0(str);
            if (r0 == null) {
                r0 = p0(str);
            }
            if (r0 == null) {
                e0(this.currentAccount).f1(str, false, true);
            }
        }
        if (!this.q0 && System.currentTimeMillis() - getUserConfig().k0 >= 86400000) {
            this.q0 = true;
            ?? tLMethod = new TLMethod();
            tLMethod.stickerset = new TLRPC.TL_inputStickerSetTonGifts();
            getConnectionsManager().sendRequest(tLMethod, new m27(this, (byte) 9));
        }
    }

    public final void F0(java.util.ArrayList r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q57.F0(java.util.ArrayList, boolean):void");
    }

    public final void F1(long j, long j3, l57 l57Var) {
        SharedPreferences l = xr1.l(new StringBuilder("2voicedrafts_"), this.currentAccount, a.b, 0);
        long hash = Objects.hash(Long.valueOf(j), Long.valueOf(j3));
        String str = hash + "";
        if (l57Var == null) {
            l.edit().remove(str).apply();
            this.U1.l(hash);
            return;
        }
        l.edit().putString(str, l57Var.toString()).apply();
        this.U1.k(hash, l57Var);
    }

    public final void G(long j, long j3, boolean z) {
        TLRPC.DraftMessage draftMessage;
        fv6 fv6Var = this.x1;
        fv6 fv6Var2 = (fv6) fv6Var.f(j);
        if (fv6Var2 != null) {
            draftMessage = (TLRPC.DraftMessage) fv6Var2.f(j3);
        } else {
            draftMessage = null;
        }
        if (draftMessage != null) {
            if (!z) {
                fv6 fv6Var3 = (fv6) fv6Var.f(j);
                if (fv6Var3 != null) {
                    fv6Var3.l(j3);
                    if (fv6Var3.m() == 0) {
                        fv6Var.l(j);
                    }
                }
                fv6 fv6Var4 = this.y1;
                fv6 fv6Var5 = (fv6) fv6Var4.f(j);
                if (fv6Var5 != null) {
                    fv6Var5.l(j3);
                    if (fv6Var5.m() == 0) {
                        fv6Var4.l(j);
                    }
                }
                int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                SharedPreferences sharedPreferences = this.z1;
                if (i == 0) {
                    sharedPreferences.edit().remove(String.valueOf(j)).remove("r_" + j).commit();
                    getMessagesController().o5(null);
                    getNotificationCenter().k(e38.r, new Object[0]);
                    return;
                }
                SharedPreferences.Editor edit = sharedPreferences.edit();
                StringBuilder o = g19.o(j, "t_", "_");
                o.append(j3);
                SharedPreferences.Editor remove = edit.remove(o.toString());
                StringBuilder o2 = g19.o(j, "rt_", "_");
                o2.append(j3);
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
            V1(j, j3, draftMessage.message, draftMessage.entities, null, null, null, 0L, draftMessage.no_webpage, true, null);
        }
    }

    public final void G0(int i, boolean z) {
        boolean z2;
        boolean z3 = true;
        if (z) {
            int i3 = kq7.w1(this.currentAccount).c4.getInt("archivedStickersCount" + i, -1);
            if (i3 == -1) {
                G0(i, false);
                return;
            }
            this.f0[i] = i3;
            getNotificationCenter().k(e38.b1, Integer.valueOf(i));
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.limit = 0;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        tLMethod.masks = z2;
        if (i != 5) {
            z3 = false;
        }
        tLMethod.emojis = z3;
        getConnectionsManager().sendRequest(tLMethod, new g52(this, i, (byte) 2));
    }

    public final void G1(TLRPC.TL_emojiStatus tL_emojiStatus) {
        ArrayList<TLRPC.EmojiStatus>[] arrayListArr = this.I0;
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
                kl4.v(1, arrayListArr[0]);
            }
            TL_account.TL_emojiStatuses tL_emojiStatuses = new TL_account.TL_emojiStatuses();
            tL_emojiStatuses.hash = this.H0[0];
            tL_emojiStatuses.statuses = arrayListArr[0];
            getMessagesStorage().a.b(new ck4(this, 0, tL_emojiStatuses, (byte) 7));
        }
    }

    public final void H(boolean z) {
        this.x1.b();
        this.y1.b();
        this.w1.b();
        this.z1.edit().clear().commit();
        if (z) {
            getMessagesController().o5(null);
            getNotificationCenter().k(e38.r, new Object[0]);
        }
    }

    public final void H0() {
        I0(false, true, null);
    }

    public final void H1(long j, q3c q3cVar) {
        l();
        if (B0(q3cVar)) {
            q3cVar = null;
        }
        fv6 fv6Var = this.u1;
        if (k((q3c) fv6Var.f(j), q3cVar)) {
            return;
        }
        SharedPreferences.Editor edit = l().edit();
        if (q3cVar == null) {
            fv6Var.l(j);
            edit.remove(String.valueOf(j));
        } else {
            fv6Var.k(j, q3cVar);
            try {
                SerializedData serializedData = new SerializedData(q3cVar.getObjectSize());
                q3cVar.serializeToStream(serializedData);
                edit.putString(String.valueOf(j), Utilities.f(serializedData.toByteArray()));
                serializedData.cleanup();
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        edit.apply();
        getNotificationCenter().k(e38.d6, Long.valueOf(j));
    }

    public final void I() {
        this.m1.clear();
        this.n1.clear();
        this.o1.clear();
        this.p1.clear();
        getNotificationCenter().k(e38.U0, new Object[0]);
        getNotificationCenter().k(e38.V0, new Object[0]);
        getNotificationCenter().k(e38.W0, new Object[0]);
        getNotificationCenter().k(e38.X0, new Object[0]);
        getMessagesStorage().a.b(new p27(this, (byte) 17));
        p();
    }

    public final void I0(boolean z, boolean z2, j75 j75Var) {
        long j;
        this.c = true;
        if (z) {
            getMessagesStorage().a.b(new p27(this, (byte) 16));
            return;
        }
        ?? tLMethod = new TLMethod();
        if (z2) {
            j = 0;
        } else {
            j = this.a;
        }
        tLMethod.hash = j;
        getConnectionsManager().sendRequest(tLMethod, new l34(this, j75Var, (byte) 28));
    }

    public final void I1(long j, TL_bots.BotInfo botInfo) {
        if (botInfo == null) {
            return;
        }
        this.B1.put(botInfo.user_id + "_" + j, botInfo);
        getMessagesStorage().a.b(new zo6(this, botInfo, j, (byte) 1));
    }

    public final boolean J(long j) {
        for (int i = 0; i < this.m1.size(); i++) {
            if (dm3.n(((t9c) this.m1.get(i)).peer) == j) {
                return true;
            }
        }
        return false;
    }

    public final void J0(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q57.J0(boolean):void");
    }

    public final void J1(zs7 zs7Var, TLRPC.Message message) {
        SQLiteCursor queryFinalized;
        SQLitePreparedStatement executeFast;
        if (zs7Var != null) {
            try {
                int i = 0;
                if (zs7Var.b != 0) {
                    SQLiteDatabase sQLiteDatabase = getMessagesStorage().b;
                    Locale locale = Locale.US;
                    long j = zs7Var.a;
                    long j3 = zs7Var.b;
                    queryFinalized = sQLiteDatabase.queryFinalized("SELECT mid FROM bot_keyboard_topics WHERE uid = " + j + " AND tid = " + j3, new Object[0]);
                } else {
                    SQLiteDatabase sQLiteDatabase2 = getMessagesStorage().b;
                    Locale locale2 = Locale.US;
                    long j4 = zs7Var.a;
                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT mid FROM bot_keyboard WHERE uid = " + j4, new Object[0]);
                }
                if (queryFinalized.next()) {
                    i = queryFinalized.intValue(0);
                }
                queryFinalized.dispose();
                if (i >= message.id && !vh7.r3(i) && !vh7.r3(message.id)) {
                    return;
                }
                if (zs7Var.b != 0) {
                    executeFast = getMessagesStorage().b.executeFast("REPLACE INTO bot_keyboard_topics VALUES(?, ?, ?, ?)");
                } else {
                    executeFast = getMessagesStorage().b.executeFast("REPLACE INTO bot_keyboard VALUES(?, ?, ?)");
                }
                executeFast.requery();
                vh7.E5(message);
                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message.getObjectSize());
                message.serializeToStream(nativeByteBuffer);
                int i3 = (zs7Var.b > 0L ? 1 : (zs7Var.b == 0L ? 0 : -1));
                long j5 = zs7Var.a;
                if (i3 != 0) {
                    executeFast.bindLong(1, j5);
                    executeFast.bindLong(2, zs7Var.b);
                    executeFast.bindInteger(3, message.id);
                    executeFast.bindByteBuffer(4, nativeByteBuffer);
                } else {
                    executeFast.bindLong(1, j5);
                    executeFast.bindInteger(2, message.id);
                    executeFast.bindByteBuffer(3, nativeByteBuffer);
                }
                executeFast.step();
                nativeByteBuffer.reuse();
                executeFast.dispose();
                an.h3(new b37(this, zs7Var, message));
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    public final Intent K(long j) {
        if (j != 0) {
            Intent intent = new Intent(a.b, OpenAttachedMenuBotReceiver.class);
            if (dm3.D(j)) {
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

    public final void K0(long j, long j3, boolean z, int i, mm7 mm7Var) {
        if (z) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) this.B1.get(j + "_" + j3);
            if (botInfo != null) {
                getNotificationCenter().k(e38.F0, botInfo, Integer.valueOf(i));
                return;
            }
        }
        getMessagesStorage().a.b(new kg2(this, j, j3, mm7Var, i, (byte) 1));
    }

    public final void K1(String str, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        getMessagesStorage().a.b(new wg6(this, tL_messages_stickerSet, str, i, (byte) 3));
    }

    public final Intent L(long j) {
        Intent intent = new Intent(a.b, OpenChatReceiver.class);
        if (dm3.B(j)) {
            int i = (int) (4294967295L & j);
            intent.putExtra("encId", i);
            if (getMessagesController().c1(Integer.valueOf(i)) == null) {
                return null;
            }
        } else if (dm3.D(j)) {
            intent.putExtra("userId", j);
        } else if (!dm3.y(j)) {
            return null;
        } else {
            intent.putExtra("chatId", -j);
        }
        intent.putExtra("currentAccount", this.currentAccount);
        intent.setAction("com.tmessages.openchat" + j);
        intent.addFlags(67108864);
        return intent;
    }

    public final TL_bots.BotInfo L0(long j, long j3) {
        TL_bots.BotInfo botInfo;
        NativeByteBuffer byteBufferValue;
        SQLiteDatabase sQLiteDatabase = getMessagesStorage().b;
        Locale locale = Locale.US;
        StringBuilder o = g19.o(j, "SELECT info FROM bot_info_v2 WHERE uid = ", " AND dialogId = ");
        o.append(j3);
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

    public final void L1(final boolean z, ArrayList arrayList, final ArrayList arrayList2, final int i, final long j, final boolean z2) {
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
                int i3;
                int i4;
                ArrayList arrayList5 = arrayList2;
                long j3 = j;
                boolean z3 = z2;
                q57 q57Var = q57.this;
                ArrayList arrayList6 = arrayList4;
                boolean z4 = z;
                int i5 = i;
                try {
                    if (arrayList6 != null) {
                        SQLitePreparedStatement executeFast = q57Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_featured VALUES(?, ?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        int i6 = 4;
                        for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                            i6 += ((TLRPC.StickerSetCovered) arrayList6.get(i7)).getObjectSize();
                        }
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(i6);
                        NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer((arrayList5.size() << 3) + 4);
                        nativeByteBuffer.writeInt32(arrayList6.size());
                        for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                            ((TLRPC.StickerSetCovered) arrayList6.get(i8)).serializeToStream(nativeByteBuffer);
                        }
                        nativeByteBuffer2.writeInt32(arrayList5.size());
                        for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                            nativeByteBuffer2.writeInt64(((Long) arrayList5.get(i9)).longValue());
                        }
                        if (z4) {
                            i4 = 2;
                        } else {
                            i4 = 1;
                        }
                        executeFast.bindInteger(1, i4);
                        executeFast.bindByteBuffer(2, nativeByteBuffer);
                        executeFast.bindByteBuffer(3, nativeByteBuffer2);
                        executeFast.bindInteger(4, i5);
                        executeFast.bindLong(5, j3);
                        executeFast.bindInteger(6, z3 ? 1 : 0);
                        executeFast.bindInteger(7, z4 ? 1 : 0);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        nativeByteBuffer2.reuse();
                        executeFast.dispose();
                        return;
                    }
                    SQLitePreparedStatement executeFast2 = q57Var.getMessagesStorage().b.executeFast("UPDATE stickers_featured SET date = ? WHERE id = ? AND emoji = ?");
                    executeFast2.requery();
                    executeFast2.bindInteger(1, i5);
                    if (z4) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    executeFast2.bindInteger(2, i3);
                    executeFast2.bindInteger(3, z4 ? 1 : 0);
                    executeFast2.step();
                    executeFast2.dispose();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        });
    }

    public final void M0(zs7 zs7Var, boolean z) {
        TLRPC.Message message = (TLRPC.Message) this.D1.get(zs7Var);
        if (message != null) {
            getNotificationCenter().k(e38.I0, message, zs7Var);
        } else {
            getMessagesStorage().a.b(new y47(this, zs7Var, z, (byte) 0));
        }
    }

    public final void M1(int i, int i3, long j, long j3) {
        getMessagesStorage().a.b(new xl7(this, j3, j, i, i3, (byte) 2));
    }

    public final void N0() {
        if (!getUserConfig().w && !this.A1) {
            this.A1 = true;
            getConnectionsManager().sendRequest(new TLMethod<>(), new m27(this, (byte) 1));
        }
    }

    public final void N1(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z) {
        TLRPC.StickerSet stickerSet;
        int i;
        TLRPC.StickerSet stickerSet2;
        if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null) {
            this.M.k(stickerSet.id, tL_messages_stickerSet);
            if (!TextUtils.isEmpty(tL_messages_stickerSet.set.short_name)) {
                this.R.put(tL_messages_stickerSet.set.short_name.toLowerCase(), tL_messages_stickerSet);
            }
            int i3 = 0;
            while (true) {
                ArrayList[] arrayListArr = this.K;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList = arrayListArr[i3];
                if (arrayList != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.id == tL_messages_stickerSet.set.id) {
                            arrayList.set(i4, tL_messages_stickerSet);
                        }
                    }
                }
                i3++;
            }
            long j = tL_messages_stickerSet.set.id;
            fv6 fv6Var = this.Q;
            if (fv6Var.d(j)) {
                fv6Var.k(tL_messages_stickerSet.set.id, tL_messages_stickerSet);
            }
            Z1(tL_messages_stickerSet);
            TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet.set;
            if (stickerSet3.masks) {
                i = 1;
            } else if (stickerSet3.emojis) {
                i = 5;
            } else {
                i = 0;
            }
            if (z) {
                getNotificationCenter().k(e38.z0, Integer.valueOf(i), Boolean.TRUE);
            }
        }
    }

    public final void O(int i, boolean z) {
        TLMethod<?> tLMethod;
        boolean[] zArr = this.L0;
        if (zArr[i]) {
            return;
        }
        zArr[i] = true;
        if (z) {
            getMessagesStorage().a.b(new dz1(this, i, (byte) 4));
            return;
        }
        long[] jArr = this.H0;
        if (i == 0) {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.hash = jArr[i];
            tLMethod = tLMethod2;
        } else if (i == 1) {
            ?? tLMethod3 = new TLMethod();
            tLMethod3.hash = jArr[i];
            tLMethod = tLMethod3;
        } else {
            ?? tLMethod4 = new TLMethod();
            tLMethod4.hash = jArr[i];
            tLMethod = tLMethod4;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new m47(this, i, (byte) 0));
    }

    public final void O0(boolean z, boolean z2) {
        long j;
        TLMethod<?> tLMethod;
        boolean[] zArr = this.A0;
        if (zArr[z ? 1 : 0]) {
            return;
        }
        zArr[z ? 1 : 0] = true;
        if (z2) {
            getMessagesStorage().a.b(new n47(this, z, (byte) 1));
            return;
        }
        long[] jArr = this.t0;
        if (z) {
            ?? tLMethod2 = new TLMethod();
            j = jArr[1];
            tLMethod2.hash = j;
            tLMethod = tLMethod2;
        } else {
            ?? tLMethod3 = new TLMethod();
            j = jArr[0];
            tLMethod3.hash = j;
            tLMethod = tLMethod3;
        }
        getConnectionsManager().sendRequest(tLMethod, new e57(this, z, j, (byte) 0));
    }

    public final void O1(int i, int i3, long j, ArrayList arrayList) {
        ArrayList arrayList2;
        if (arrayList != null) {
            arrayList2 = new ArrayList(arrayList);
        } else {
            arrayList2 = null;
        }
        getMessagesStorage().a.b(new u90(this, arrayList2, i, i3, j));
    }

    public final void P(String[] strArr, boolean z) {
        if (strArr != null) {
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    HashMap hashMap = this.F1;
                    if (hashMap.get(str) == null) {
                        if (!z || !this.G1.contains(str)) {
                            hashMap.put(str, Boolean.TRUE);
                            getMessagesStorage().a.b(new e37(this, str, (byte) 0));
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

    public final void P0(TLRPC.StickerSet stickerSet, boolean z) {
        if (z) {
            getMessagesStorage().a.b(new dt6(this, stickerSet, (byte) 23));
            return;
        }
        ?? tLMethod = new TLMethod();
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tLMethod.stickerset = tL_inputStickerSetID;
        tL_inputStickerSetID.id = stickerSet.id;
        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
        getConnectionsManager().sendRequest(tLMethod, new m27(this, (byte) 7));
    }

    public final void Q(TLRPC.InputStickerSet inputStickerSet, jhe jheVar) {
        String z0 = z0(inputStickerSet);
        HashMap hashMap = this.O0;
        ArrayList arrayList = (ArrayList) hashMap.get(z0);
        if (arrayList != null) {
            if (arrayList.size() > 0) {
                arrayList.add(jheVar);
                return;
            }
        } else {
            arrayList = new ArrayList();
            hashMap.put(z0, arrayList);
        }
        arrayList.add(jheVar);
        ?? tLMethod = new TLMethod();
        tLMethod.stickerset = inputStickerSet;
        getConnectionsManager().sendRequest(tLMethod, new f37(this, z0, (byte) 1));
    }

    public final void Q0(boolean z) {
        if (!this.r1 && getUserConfig().Z) {
            if (z) {
                if (!this.q1) {
                    this.r1 = true;
                    getMessagesStorage().a.b(new p27(this, (byte) 14));
                    this.q1 = true;
                    return;
                }
                return;
            }
            this.r1 = true;
            ?? tLMethod = new TLMethod();
            tLMethod.hash = 0L;
            tLMethod.bots_pm = false;
            tLMethod.correspondents = true;
            tLMethod.groups = false;
            tLMethod.channels = false;
            tLMethod.bots_inline = true;
            tLMethod.bots_guestchat = true;
            tLMethod.bots_app = true;
            tLMethod.offset = 0;
            tLMethod.limit = 20;
            getConnectionsManager().sendRequestTyped(tLMethod, new oc((byte) 0), new j35(this, (byte) 17));
        }
    }

    public final void Q1(long j) {
        ArrayList arrayList = this.n1;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((t9c) arrayList.get(i)).peer.user_id == j) {
                arrayList.remove(i);
                ?? tLMethod = new TLMethod();
                tLMethod.category = u9c.topPeerCategoryBotsInline;
                tLMethod.peer = getMessagesController().n1(j);
                getConnectionsManager().sendRequest(tLMethod, new cj2((byte) 0));
                getMessagesStorage().a.b(new i47(this, j, 1));
                getNotificationCenter().k(e38.V0, new Object[0]);
                return;
            }
        }
    }

    public final void R(ArrayList arrayList, Integer num, boolean z, boolean z2, Runnable runnable) {
        if (arrayList.isEmpty()) {
            runnable.run();
            return;
        }
        ArrayList[] arrayListArr = {u0(5)};
        g47 g47Var = new g47(this, num, arrayList, z2, z, arrayListArr, runnable);
        ArrayList arrayList2 = arrayListArr[0];
        if ((arrayList2 == null || arrayList2.isEmpty()) && !this.H1) {
            this.H1 = true;
            boolean[] zArr = new boolean[1];
            an.h3(new oi5(this, zArr, arrayListArr, g47Var, (byte) 26));
            an.i3(new dt6(zArr, g47Var, (byte) 22), 900L);
            return;
        }
        g47Var.run();
    }

    public final void R0(final long r17, final int r19, final int r20, final int r21, final int r22, final long r23, int r25, final int r26, final int r27, defpackage.jm9 r28, java.lang.String r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q57.R0(long, int, int, int, int, long, int, int, int, jm9, java.lang.String):void");
    }

    public final void R1(int i) {
        int i3 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.c1;
            if (i4 >= arrayList.size()) {
                break;
            }
            if (i == ((vh7) arrayList.get(i4)).i1()) {
                this.g1.add((vh7) arrayList.remove(i4));
                i4--;
            }
            i4++;
        }
        int i5 = 0;
        while (true) {
            ArrayList arrayList2 = this.d1;
            if (i5 >= arrayList2.size()) {
                break;
            }
            if (i == ((vh7) arrayList2.get(i5)).i1()) {
                arrayList2.remove(i5);
                i5--;
            }
            i5++;
        }
        while (i3 < this.e1.size()) {
            if (i == ((vh7) this.e1.get(i3)).i1()) {
                this.e1.remove(i3);
                i3--;
            }
            i3++;
        }
    }

    public final java.util.ArrayList S() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q57.S():java.util.ArrayList");
    }

    public final void S0() {
        if (!this.j1 && this.P0 == 0) {
            boolean[] zArr = this.b1;
            if (!zArr[0] || this.R0 != 0 || !zArr[1]) {
                int i = this.i1;
                this.i1 = this.c1.size();
                this.j1 = true;
                b2(null, this.T0, this.R0, this.W0, 1, this.S0, false, this.X0, this.Y0, false, this.U0);
                this.i1 = i;
            }
        }
    }

    public final void S1(long j) {
        for (int i = 0; i < this.m1.size(); i++) {
            if (((t9c) this.m1.get(i)).peer.user_id == j) {
                this.m1.remove(i);
                getNotificationCenter().k(e38.U0, new Object[0]);
                ?? tLMethod = new TLMethod();
                tLMethod.category = u9c.topPeerCategoryCorrespondents;
                tLMethod.peer = getMessagesController().n1(j);
                getMessagesStorage().a.b(new i47(this, j, 0));
                getConnectionsManager().sendRequest(tLMethod, new cj2((byte) 0));
                return;
            }
        }
    }

    public final String T() {
        String str = this.s;
        if (str != null) {
            return str;
        }
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            return null;
        }
        String string = kq7.w1(this.currentAccount).e4.getString("reaction_on_double_tap", null);
        if (string != null && (this.r.get(string) != null || string.startsWith("animated_"))) {
            this.s = string;
            return string;
        }
        return ((TLRPC.TL_availableReaction) arrayList.get(0)).reaction;
    }

    public final ArrayList T0(long j, long j3, ArrayList arrayList, boolean z) {
        ?? join;
        CharSequence charSequence;
        ArrayList arrayList2;
        ArrayList arrayList3;
        try {
            ArrayList arrayList4 = new ArrayList(arrayList);
            int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
            if (i != 0) {
                join = new StringBuilder();
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Integer num = (Integer) arrayList.get(i3);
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
            int i4 = 1;
            long j4 = getUserConfig().n;
            ?? r10 = 0;
            SQLiteCursor queryFinalized = getMessagesStorage().b.queryFinalized(String.format(Locale.US, "SELECT data, mid, date FROM messages_v2 WHERE mid IN (%s) AND uid = %d", join, Long.valueOf(j)), new Object[0]);
            while (queryFinalized.next()) {
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(r10);
                if (byteBufferValue != null) {
                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r10), r10);
                    if (!(TLdeserialize.action instanceof TLRPC.TL_messageActionHistoryClear)) {
                        TLdeserialize.readAttachPath(byteBufferValue, j4);
                        TLdeserialize.id = queryFinalized.intValue(i4);
                        TLdeserialize.date = queryFinalized.intValue(2);
                        TLdeserialize.dialog_id = j;
                        at7.d(TLdeserialize, arrayList8, arrayList9, null);
                        arrayList5.add(TLdeserialize);
                        arrayList4.remove(Integer.valueOf(TLdeserialize.id));
                    }
                    byteBufferValue.reuse();
                }
                r10 = 0;
                i4 = 1;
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
                            TLdeserialize2.readAttachPath(byteBufferValue2, j4);
                            TLdeserialize2.dialog_id = j;
                            at7.d(TLdeserialize2, arrayList8, arrayList9, null);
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
                    uyc uycVar = new uyc();
                    uycVar.channel = getMessagesController().j1(j3);
                    uycVar.id = kq7.m1(arrayList4);
                    arrayList2 = arrayList9;
                    getConnectionsManager().sendRequest(uycVar, new u27(this, j3, j, arrayList4));
                } else {
                    arrayList2 = arrayList9;
                    c7d c7dVar = new c7d();
                    c7dVar.id = kq7.m1(arrayList4);
                    getConnectionsManager().sendRequest(c7dVar, new zl7(this, j, arrayList4, (byte) 4));
                }
            } else {
                arrayList2 = arrayList9;
            }
            if (!arrayList5.isEmpty()) {
                if (!arrayList8.isEmpty()) {
                    getMessagesStorage().n0(arrayList8, arrayList6, false);
                }
                if (!arrayList2.isEmpty()) {
                    arrayList3 = arrayList7;
                    getMessagesStorage().S(TextUtils.join(charSequence, arrayList2), arrayList3);
                } else {
                    arrayList3 = arrayList7;
                }
                if (z) {
                    return n(arrayList5, arrayList6, arrayList3, true, true);
                }
                n(arrayList5, arrayList6, arrayList3, true, false);
                return null;
            }
            return null;
        } catch (Exception e) {
            mk4.g(e, true);
            return null;
        }
    }

    public final void T1(int i, ArrayList arrayList) {
        ArrayList[] arrayListArr = this.K;
        Collections.sort(arrayListArr[i], new q25(arrayList, (byte) 1));
        this.b0[i] = t(arrayListArr[i]);
        getNotificationCenter().k(e38.z0, Integer.valueOf(i), Boolean.FALSE);
    }

    public final TLRPC.DraftMessage U(long j, long j3) {
        fv6 fv6Var = (fv6) this.x1.f(j);
        if (fv6Var == null) {
            return null;
        }
        return (TLRPC.DraftMessage) fv6Var.f(j3);
    }

    public final void U0(final int i, final int i3, final long j) {
        fv6 fv6Var = this.t1;
        if (fv6Var.h(j) >= 0) {
            return;
        }
        fv6Var.k(j, Boolean.TRUE);
        final pad padVar = new pad();
        padVar.peer = getMessagesController().n1(j);
        padVar.limit = 40;
        padVar.offset_id = i;
        padVar.q = "";
        padVar.filter = new TLRPC.TL_inputMessagesFilterPinned();
        getConnectionsManager().sendRequest(padVar, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                int i4;
                boolean z;
                fv6 fv6Var2;
                q57 q57Var = q57.this;
                q57Var.getClass();
                ArrayList arrayList = new ArrayList();
                HashMap hashMap = new HashMap();
                boolean z2 = tLObject instanceof TLRPC.messages_Messages;
                int i5 = i3;
                int i6 = 1;
                if (z2) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    fv6 fv6Var3 = new fv6();
                    for (int i7 = 0; i7 < messages_messages.users.size(); i7++) {
                        TLRPC.User user = messages_messages.users.get(i7);
                        fv6Var3.k(user.id, user);
                    }
                    fv6 fv6Var4 = new fv6();
                    for (int i8 = 0; i8 < messages_messages.chats.size(); i8++) {
                        TLRPC.Chat chat = messages_messages.chats.get(i8);
                        fv6Var4.k(chat.id, chat);
                    }
                    q57Var.getMessagesStorage().r1(messages_messages.users, messages_messages.chats, true, true);
                    q57Var.getMessagesController().q4(messages_messages.users, false);
                    q57Var.getMessagesController().j4(messages_messages.chats, false);
                    int size = messages_messages.messages.size();
                    int i9 = 0;
                    while (i9 < size) {
                        TLRPC.Message message = messages_messages.messages.get(i9);
                        if (!(message instanceof TLRPC.TL_messageService) && !(message instanceof TLRPC.TL_messageEmpty)) {
                            arrayList.add(Integer.valueOf(message.id));
                            fv6Var2 = fv6Var4;
                            hashMap.put(Integer.valueOf(message.id), new vh7(q57Var.currentAccount, message, fv6Var3, fv6Var2, false, false));
                        } else {
                            fv6Var2 = fv6Var4;
                        }
                        i9++;
                        fv6Var4 = fv6Var2;
                    }
                    if (i5 != 0 && arrayList.isEmpty()) {
                        arrayList.add(Integer.valueOf(i5));
                    }
                    if (messages_messages.messages.size() >= padVar.limit) {
                        i6 = 0;
                    }
                    i4 = Math.max(messages_messages.count, messages_messages.messages.size());
                    z = i6;
                } else {
                    if (i5 != 0) {
                        arrayList.add(Integer.valueOf(i5));
                    } else {
                        i6 = 0;
                    }
                    i4 = i6;
                    z = false;
                }
                at7 messagesStorage = q57Var.getMessagesStorage();
                long j3 = j;
                messagesStorage.j2(j3, arrayList, true, i4, i, z, hashMap);
                an.h3(new n37(q57Var, j3, (byte) 3));
            }
        });
    }

    public final void U1(org.telegram.tgnet.TLRPC.TL_messages_stickerSet r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q57.U1(org.telegram.tgnet.TLRPC$TL_messages_stickerSet):void");
    }

    public final l57 V(long j, long j3) {
        boolean z;
        boolean z2;
        if (!this.T1) {
            Set<Map.Entry<String, ?>> entrySet = a.b.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).getAll().entrySet();
            this.U1.b();
            for (Map.Entry<String, ?> entry : entrySet) {
                String key = entry.getKey();
                String str = (String) entry.getValue();
                l57 l57Var = null;
                if (str != null) {
                    try {
                        if (str.startsWith("@")) {
                            String[] split = str.substring(1).split("\n");
                            if (split.length >= 5) {
                                l57 l57Var2 = new l57();
                                l57Var2.a = split[0];
                                l57Var2.b = Long.parseLong(split[3]);
                                if (split[4].contains(";")) {
                                    String[] split2 = split[4].split(";");
                                    if (Integer.parseInt(split2[0]) != 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    l57Var2.c = z2;
                                    l57Var2.d = Float.parseFloat(split2[1]);
                                    l57Var2.e = Float.parseFloat(split2[2]);
                                } else {
                                    if (Integer.parseInt(split[4]) != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    l57Var2.c = z;
                                    l57Var2.d = 0.0f;
                                    l57Var2.e = 1.0f;
                                }
                                l57Var = l57Var2;
                            }
                        }
                    } catch (Exception e) {
                        mk4.g(e, true);
                    }
                }
                if (l57Var != null) {
                    this.U1.k(Long.parseLong(key), l57Var);
                }
            }
            this.T1 = true;
        }
        return (l57) this.U1.f(Objects.hash(Long.valueOf(j), Long.valueOf(j3)));
    }

    public final void V0(boolean z) {
        this.I = true;
        if (z) {
            getMessagesStorage().a.b(new p27(this, (byte) 18));
            return;
        }
        getConnectionsManager().sendRequest(new TLMethod<>(), new m27(this, (byte) 8));
    }

    public final void V1(long r23, long r25, java.lang.CharSequence r27, java.util.ArrayList r28, org.telegram.tgnet.TLRPC.Message r29, defpackage.gx1 r30, org.telegram.tgnet.TLRPC.SuggestedPost r31, long r32, boolean r34, boolean r35, defpackage.r7c r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q57.V1(long, long, java.lang.CharSequence, java.util.ArrayList, org.telegram.tgnet.TLRPC$Message, gx1, org.telegram.tgnet.TLRPC$SuggestedPost, long, boolean, boolean, r7c):void");
    }

    public final TLRPC.Document W(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String replace = charSequence.toString().replace("️", "");
        ArrayList u0 = u0(4);
        int size = u0.size();
        for (int i = 0; i < size; i++) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) u0.get(i);
            int size2 = tL_messages_stickerSet.packs.size();
            for (int i3 = 0; i3 < size2; i3++) {
                o9c o9cVar = tL_messages_stickerSet.packs.get(i3);
                if (!o9cVar.documents.isEmpty() && TextUtils.equals(o9cVar.emoticon, replace)) {
                    return (TLRPC.Document) this.L[4].f(o9cVar.documents.get(0).longValue());
                }
            }
        }
        return null;
    }

    public final void W0(boolean z, Integer num) {
        int i;
        this.w = true;
        if (z) {
            getMessagesStorage().a.b(new p27(this, (byte) 15));
            return;
        }
        ?? tLMethod = new TLMethod();
        if (num != null) {
            i = num.intValue();
        } else {
            i = this.f;
        }
        tLMethod.hash = i;
        getConnectionsManager().sendRequest(tLMethod, new m27(this, (byte) 4));
    }

    public final void W1(final long j, final long j3, TLRPC.DraftMessage draftMessage, TLRPC.Message message, boolean z) {
        TLRPC.Message message2;
        String str;
        TLRPC.InputReplyTo inputReplyTo;
        final long j4;
        TLRPC.Chat O0;
        final long j5;
        String str2;
        if (getMessagesController().z2(j) && j3 == 0 && TextUtils.isEmpty(draftMessage.message)) {
            TLRPC.InputReplyTo inputReplyTo2 = draftMessage.reply_to;
            if (inputReplyTo2 instanceof TLRPC.TL_inputReplyToMessage) {
                ((TLRPC.TL_inputReplyToMessage) inputReplyTo2).reply_to_msg_id = 0;
            }
        }
        SharedPreferences sharedPreferences = this.z1;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        kq7 messagesController = getMessagesController();
        fv6 fv6Var = this.x1;
        fv6 fv6Var2 = this.y1;
        if (draftMessage != null && !(draftMessage instanceof TLRPC.TL_draftMessageEmpty)) {
            fv6 fv6Var3 = (fv6) fv6Var.f(j);
            if (fv6Var3 == null) {
                fv6Var3 = new fv6();
                fv6Var.k(j, fv6Var3);
            }
            fv6Var3.k(j3, draftMessage);
            int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
            if (i == 0) {
                messagesController.l4(j, draftMessage);
            }
            try {
                SerializedData serializedData = new SerializedData(draftMessage.getObjectSize());
                draftMessage.serializeToStream(serializedData);
                if (i == 0) {
                    str2 = String.valueOf(j);
                } else {
                    str2 = "t_" + j + "_" + j3;
                }
                edit.putString(str2, Utilities.f(serializedData.toByteArray()));
                serializedData.cleanup();
            } catch (Exception e) {
                mk4.g(e, true);
            }
        } else {
            fv6 fv6Var4 = (fv6) fv6Var.f(j);
            if (fv6Var4 != null) {
                fv6Var4.l(j3);
                if (fv6Var4.m() == 0) {
                    fv6Var.l(j);
                }
            }
            fv6 fv6Var5 = (fv6) fv6Var2.f(j);
            if (fv6Var5 != null) {
                fv6Var5.l(j3);
                if (fv6Var5.m() == 0) {
                    fv6Var2.l(j);
                }
            }
            if (j3 == 0) {
                sharedPreferences.edit().remove(String.valueOf(j)).remove("r_" + j).commit();
            } else {
                SharedPreferences.Editor edit2 = sharedPreferences.edit();
                StringBuilder o = g19.o(j, "t_", "_");
                o.append(j3);
                SharedPreferences.Editor remove = edit2.remove(o.toString());
                StringBuilder o2 = g19.o(j, "rt_", "_");
                o2.append(j3);
                remove.remove(o2.toString()).commit();
            }
            fv6 fv6Var6 = messagesController.W;
            TLRPC.Dialog dialog = (TLRPC.Dialog) fv6Var6.f(j);
            if (dialog != null && dialog.top_message == 0) {
                fv6Var6.l(dialog.id);
                messagesController.y.remove(dialog);
            }
        }
        fv6 fv6Var7 = (fv6) fv6Var2.f(j);
        TLRPC.User user = null;
        if (message == null && draftMessage != null && draftMessage.reply_to != null) {
            if (fv6Var7 != null) {
                message2 = (TLRPC.Message) fv6Var7.f(j3);
            }
            message2 = message;
        } else {
            if (draftMessage != null && draftMessage.reply_to == null) {
                message2 = null;
            }
            message2 = message;
        }
        if (message2 == null) {
            if (fv6Var7 != null) {
                fv6Var7.l(j3);
                if (fv6Var7.m() == 0) {
                    fv6Var2.l(j);
                }
            }
            if (j3 == 0) {
                edit.remove("r_" + j);
            } else {
                StringBuilder o3 = g19.o(j, "rt_", "_");
                o3.append(j3);
                edit.remove(o3.toString());
            }
        } else {
            if (fv6Var7 == null) {
                fv6Var7 = new fv6();
                fv6Var2.k(j, fv6Var7);
            }
            fv6Var7.k(j3, message2);
            try {
                SerializedData serializedData2 = new SerializedData(message2.getObjectSize());
                message2.serializeToStream(serializedData2);
                if (j3 == 0) {
                    str = "r_" + j;
                } else {
                    str = "rt_" + j + "_" + j3;
                }
                edit.putString(str, Utilities.f(serializedData2.toByteArray()));
                serializedData2.cleanup();
            } catch (Exception e3) {
                mk4.g(e3, true);
            }
        }
        edit.commit();
        if (z) {
            if (j3 == 0 || getMessagesController().z2(j)) {
                if (draftMessage != null && (inputReplyTo = draftMessage.reply_to) != null && inputReplyTo.reply_to_msg_id != 0 && (message2 == 0 || ((message2.reply_to instanceof TLRPC.TL_messageReplyHeader) && message2.replyMessage == null))) {
                    if ((inputReplyTo.flags & 2) != 0) {
                        j4 = dm3.m(inputReplyTo.reply_to_peer_id);
                    } else {
                        j4 = j;
                    }
                    if (dm3.D(j4)) {
                        user = getMessagesController().b2(Long.valueOf(j4));
                        O0 = null;
                    } else {
                        O0 = getMessagesController().O0(Long.valueOf(-j4));
                    }
                    if (user != null || O0 != null) {
                        if (yg2.T(O0)) {
                            j5 = O0.id;
                        } else {
                            j5 = 0;
                        }
                        final int i3 = draftMessage.reply_to.reply_to_msg_id;
                        getMessagesStorage().a.b(new Runnable() {
                            @Override
                            public final void run() {
                                TLRPC.Message message3;
                                NativeByteBuffer byteBufferValue;
                                final q57 q57Var = q57.this;
                                int i4 = i3;
                                long j6 = j4;
                                try {
                                    SQLiteDatabase sQLiteDatabase = q57Var.getMessagesStorage().b;
                                    Locale locale = Locale.US;
                                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, replydata FROM messages_v2 WHERE mid = " + i4 + " and uid = " + j6, new Object[0]);
                                    TLRPC.Message message4 = null;
                                    if (queryFinalized.next()) {
                                        NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                        if (byteBufferValue2 != null) {
                                            message3 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                            message3.readAttachPath(byteBufferValue2, q57Var.getUserConfig().n);
                                            byteBufferValue2.reuse();
                                        } else {
                                            message3 = null;
                                        }
                                        if (message3 != null) {
                                            ArrayList arrayList = new ArrayList();
                                            ArrayList arrayList2 = new ArrayList();
                                            fv6 fv6Var8 = new fv6();
                                            fv6 fv6Var9 = new fv6();
                                            try {
                                                TLRPC.MessageReplyHeader messageReplyHeader = message3.reply_to;
                                                if (messageReplyHeader != null && messageReplyHeader.reply_to_msg_id != 0) {
                                                    if (!queryFinalized.isNull(1) && (byteBufferValue = queryFinalized.byteBufferValue(1)) != null) {
                                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                        message3.replyMessage = TLdeserialize;
                                                        TLdeserialize.readAttachPath(byteBufferValue, q57Var.getUserConfig().n);
                                                        byteBufferValue.reuse();
                                                        TLRPC.Message message5 = message3.replyMessage;
                                                        if (message5 != null) {
                                                            at7.d(message5, arrayList, arrayList2, null);
                                                        }
                                                    }
                                                    if (message3.replyMessage == null) {
                                                        at7.c(message3, fv6Var8, fv6Var9);
                                                    }
                                                }
                                            } catch (Exception e4) {
                                                q57Var.getMessagesStorage().p(e4, true);
                                            }
                                            q57Var.getMessagesStorage().O0(fv6Var8, fv6Var9, arrayList, arrayList2, 0);
                                        }
                                        message4 = message3;
                                    }
                                    queryFinalized.dispose();
                                    final long j7 = j;
                                    final long j8 = j3;
                                    if (message4 == null) {
                                        long j9 = j5;
                                        if (j9 != 0) {
                                            uyc uycVar = new uyc();
                                            uycVar.channel = q57Var.getMessagesController().j1(j9);
                                            uycVar.id.add(kq7.l1(i4));
                                            q57Var.getConnectionsManager().sendRequest(uycVar, new RequestDelegate() {
                                                @Override
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    TLRPC.Message message6;
                                                    TLRPC.Message message7;
                                                    switch (r6) {
                                                        case 0:
                                                            if (tL_error == null) {
                                                                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                                                                if (!messages_messages.messages.isEmpty() && (message6 = messages_messages.messages.get(0)) != null) {
                                                                    an.h3(new e60(q57Var, j7, j8, message6, (byte) 7));
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            return;
                                                        default:
                                                            if (tL_error == null) {
                                                                TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                                                                if (!messages_messages2.messages.isEmpty() && (message7 = messages_messages2.messages.get(0)) != null) {
                                                                    an.h3(new e60(q57Var, j7, j8, message7, (byte) 7));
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
                                        c7d c7dVar = new c7d();
                                        c7dVar.id.add(kq7.l1(i4));
                                        q57Var.getConnectionsManager().sendRequest(c7dVar, new RequestDelegate() {
                                            @Override
                                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                TLRPC.Message message6;
                                                TLRPC.Message message7;
                                                switch (r6) {
                                                    case 0:
                                                        if (tL_error == null) {
                                                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                                                            if (!messages_messages.messages.isEmpty() && (message6 = messages_messages.messages.get(0)) != null) {
                                                                an.h3(new e60(q57Var, j7, j8, message6, (byte) 7));
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (tL_error == null) {
                                                            TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                                                            if (!messages_messages2.messages.isEmpty() && (message7 = messages_messages2.messages.get(0)) != null) {
                                                                an.h3(new e60(q57Var, j7, j8, message7, (byte) 7));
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
                                    an.h3(new e60(q57Var, j7, j8, message4, (byte) 7));
                                } catch (Exception e5) {
                                    mk4.g(e5, true);
                                }
                            }
                        });
                    }
                }
                getNotificationCenter().k(e38.Y0, Long.valueOf(j));
            }
        }
    }

    public final void X(String[] strArr, String str, boolean z, n57 n57Var, boolean z2) {
        Y(strArr, str, z, n57Var, z2, false, false, false, null);
    }

    public final void Y(final String[] strArr, final String str, final boolean z, final n57 n57Var, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final Integer num) {
        if (!TextUtils.isEmpty(str) && strArr != null) {
            final ArrayList arrayList = new ArrayList(p24.i);
            getMessagesStorage().a.b(new Runnable() {
                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.y37.run():void");
                }
            });
            return;
        }
        n57Var.c(null, new ArrayList());
    }

    public final void Y0(boolean z) {
        if (!this.L1) {
            if (!this.M1 || z) {
                final SharedPreferences l = xr1.l(new StringBuilder("recent_reactions_"), this.currentAccount, a.b, 0);
                final SharedPreferences l2 = xr1.l(new StringBuilder("top_reactions_"), this.currentAccount, a.b, 0);
                this.I1.clear();
                this.J1.clear();
                this.I1.addAll(X0(l));
                this.J1.addAll(X0(l2));
                this.L1 = true;
                this.M1 = true;
                final boolean[] zArr = new boolean[2];
                ?? tLMethod = new TLMethod();
                tLMethod.hash = l.getLong("hash", 0L);
                tLMethod.limit = 50;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new RequestDelegate(this) {
                    public final q57 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final q57 q57Var = this.b;
                                final SharedPreferences sharedPreferences = l;
                                final boolean[] zArr2 = zArr;
                                an.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        boolean[] zArr3 = zArr2;
                                        SharedPreferences sharedPreferences2 = sharedPreferences;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        q57 q57Var2 = q57Var;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = q57Var2.I1;
                                                if (tL_error2 == null && (tLObject2 instanceof umc)) {
                                                    umc umcVar = (umc) tLObject2;
                                                    arrayList.clear();
                                                    arrayList.addAll(umcVar.reactions);
                                                    q57.X1(sharedPreferences2, umcVar.hash, umcVar.reactions);
                                                }
                                                zArr3[0] = true;
                                                if (zArr3[1]) {
                                                    q57Var2.L1 = false;
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList2 = q57Var2.J1;
                                                if (tL_error2 == null && (tLObject2 instanceof umc)) {
                                                    umc umcVar2 = (umc) tLObject2;
                                                    arrayList2.clear();
                                                    arrayList2.addAll(umcVar2.reactions);
                                                    q57.X1(sharedPreferences2, umcVar2.hash, umcVar2.reactions);
                                                }
                                                zArr3[1] = true;
                                                if (zArr3[0]) {
                                                    q57Var2.L1 = false;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final q57 q57Var2 = this.b;
                                final SharedPreferences sharedPreferences2 = l;
                                final boolean[] zArr3 = zArr;
                                an.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        boolean[] zArr32 = zArr3;
                                        SharedPreferences sharedPreferences22 = sharedPreferences2;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        q57 q57Var22 = q57Var2;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = q57Var22.I1;
                                                if (tL_error2 == null && (tLObject2 instanceof umc)) {
                                                    umc umcVar = (umc) tLObject2;
                                                    arrayList.clear();
                                                    arrayList.addAll(umcVar.reactions);
                                                    q57.X1(sharedPreferences22, umcVar.hash, umcVar.reactions);
                                                }
                                                zArr32[0] = true;
                                                if (zArr32[1]) {
                                                    q57Var22.L1 = false;
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList2 = q57Var22.J1;
                                                if (tL_error2 == null && (tLObject2 instanceof umc)) {
                                                    umc umcVar2 = (umc) tLObject2;
                                                    arrayList2.clear();
                                                    arrayList2.addAll(umcVar2.reactions);
                                                    q57.X1(sharedPreferences22, umcVar2.hash, umcVar2.reactions);
                                                }
                                                zArr32[1] = true;
                                                if (zArr32[0]) {
                                                    q57Var22.L1 = false;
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
                ?? tLMethod2 = new TLMethod();
                tLMethod2.hash = l2.getLong("hash", 0L);
                tLMethod2.limit = 100;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod2, new RequestDelegate(this) {
                    public final q57 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final q57 q57Var = this.b;
                                final SharedPreferences sharedPreferences = l2;
                                final boolean[] zArr2 = zArr;
                                an.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        boolean[] zArr32 = zArr2;
                                        SharedPreferences sharedPreferences22 = sharedPreferences;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        q57 q57Var22 = q57Var;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = q57Var22.I1;
                                                if (tL_error2 == null && (tLObject2 instanceof umc)) {
                                                    umc umcVar = (umc) tLObject2;
                                                    arrayList.clear();
                                                    arrayList.addAll(umcVar.reactions);
                                                    q57.X1(sharedPreferences22, umcVar.hash, umcVar.reactions);
                                                }
                                                zArr32[0] = true;
                                                if (zArr32[1]) {
                                                    q57Var22.L1 = false;
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList2 = q57Var22.J1;
                                                if (tL_error2 == null && (tLObject2 instanceof umc)) {
                                                    umc umcVar2 = (umc) tLObject2;
                                                    arrayList2.clear();
                                                    arrayList2.addAll(umcVar2.reactions);
                                                    q57.X1(sharedPreferences22, umcVar2.hash, umcVar2.reactions);
                                                }
                                                zArr32[1] = true;
                                                if (zArr32[0]) {
                                                    q57Var22.L1 = false;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final q57 q57Var2 = this.b;
                                final SharedPreferences sharedPreferences2 = l2;
                                final boolean[] zArr3 = zArr;
                                an.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        boolean[] zArr32 = zArr3;
                                        SharedPreferences sharedPreferences22 = sharedPreferences2;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        q57 q57Var22 = q57Var2;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = q57Var22.I1;
                                                if (tL_error2 == null && (tLObject2 instanceof umc)) {
                                                    umc umcVar = (umc) tLObject2;
                                                    arrayList.clear();
                                                    arrayList.addAll(umcVar.reactions);
                                                    q57.X1(sharedPreferences22, umcVar.hash, umcVar.reactions);
                                                }
                                                zArr32[0] = true;
                                                if (zArr32[1]) {
                                                    q57Var22.L1 = false;
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList2 = q57Var22.J1;
                                                if (tL_error2 == null && (tLObject2 instanceof umc)) {
                                                    umc umcVar2 = (umc) tLObject2;
                                                    arrayList2.clear();
                                                    arrayList2.addAll(umcVar2.reactions);
                                                    q57.X1(sharedPreferences22, umcVar2.hash, umcVar2.reactions);
                                                }
                                                zArr32[1] = true;
                                                if (zArr32[0]) {
                                                    q57Var22.L1 = false;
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

    public final void Y1(fv6 fv6Var, ArrayList arrayList, boolean z) {
        getMessagesStorage().a.b(new fi(this, z, arrayList, fv6Var, (byte) 25));
    }

    public final ArrayList Z(CharSequence[] charSequenceArr, boolean z, boolean z2) {
        boolean z3;
        int i;
        int min;
        String str;
        int i3;
        int i4;
        char c;
        int i5;
        String str2;
        char c3;
        int i6;
        int i7;
        ArrayList arrayList = null;
        if (charSequenceArr[0] == null) {
            return null;
        }
        int i8 = -1;
        int i9 = -1;
        boolean z4 = false;
        int i10 = 0;
        while (true) {
            int i11 = 1;
            if (!z2) {
                break;
            }
            CharSequence charSequence = charSequenceArr[0];
            if (!z4) {
                str = "`";
            } else {
                str = "```";
            }
            int indexOf = TextUtils.indexOf(charSequence, str, i10);
            if (indexOf == i8) {
                break;
            } else if (i9 == i8) {
                if (charSequenceArr[0].length() - indexOf > 2 && charSequenceArr[0].charAt(indexOf + 1) == '`' && charSequenceArr[0].charAt(indexOf + 2) == '`') {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    i11 = 3;
                }
                i9 = indexOf;
                i10 = indexOf + i11;
            } else {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                if (z4) {
                    i3 = 3;
                } else {
                    i3 = 1;
                }
                for (int i12 = i3 + indexOf; i12 < charSequenceArr[0].length() && charSequenceArr[0].charAt(i12) == '`'; i12++) {
                    indexOf++;
                }
                if (z4) {
                    i4 = 3;
                } else {
                    i4 = 1;
                }
                int i13 = i4 + indexOf;
                if (z4) {
                    if (i9 > 0) {
                        c = charSequenceArr[0].charAt(i9 - 1);
                    } else {
                        c = 0;
                    }
                    if (c != ' ' && c != '\n') {
                        i5 = 0;
                    } else {
                        i5 = 1;
                    }
                    int i14 = i9 + 3;
                    int indexOf2 = TextUtils.indexOf(charSequenceArr[0], '\n', i14);
                    String str3 = "";
                    if (indexOf2 < 0 || indexOf2 - i14 <= 0) {
                        str2 = "";
                    } else {
                        str2 = charSequenceArr[0].toString().substring(i14, indexOf2);
                    }
                    CharSequence h22 = h2(0, i9 - i5, charSequenceArr[0]);
                    int length = str2.length() + i14 + (!str2.isEmpty());
                    if (length >= 0 && length < charSequenceArr[0].length() && length <= indexOf) {
                        CharSequence h23 = h2(length, indexOf, charSequenceArr[0]);
                        int i15 = indexOf + 3;
                        if (i15 < charSequenceArr[0].length()) {
                            c3 = charSequenceArr[0].charAt(i15);
                        } else {
                            c3 = 0;
                        }
                        CharSequence charSequence2 = charSequenceArr[0];
                        if (c3 != ' ' && c3 != '\n') {
                            i6 = 0;
                        } else {
                            i6 = 1;
                        }
                        CharSequence h24 = h2(i15 + i6, charSequence2.length(), charSequence2);
                        if (h22.length() != 0) {
                            h22 = an.C(h22, "\n");
                        } else {
                            i5 = 1;
                        }
                        if (h24.length() > 0 && h24.charAt(0) != '\n') {
                            h24 = an.C("\n", h24);
                        }
                        if (h23.length() > 0 && h23.charAt(h23.length() - 1) == '\n') {
                            h23 = h2(0, h23.length() - 1, h23);
                            i7 = 1;
                        } else {
                            i7 = 0;
                        }
                        if (!TextUtils.isEmpty(h23)) {
                            if (h23.length() > 1 && h23.charAt(0) == '\n') {
                                h23 = h23.subSequence(1, h23.length());
                                indexOf--;
                            }
                            charSequenceArr[0] = an.C(h22, h23, h24);
                            TLRPC.TL_messageEntityPre tL_messageEntityPre = new TLRPC.TL_messageEntityPre();
                            int i16 = i5 ^ 1;
                            tL_messageEntityPre.offset = i9 + i16;
                            tL_messageEntityPre.length = ((((indexOf - i9) - 3) - (str2.length() + (!str2.isEmpty()))) + i16) - i7;
                            if (!TextUtils.isEmpty(str2) && str2.trim().length() != 0) {
                                str3 = str2;
                            }
                            tL_messageEntityPre.language = str3;
                            arrayList.add(tL_messageEntityPre);
                            i13 -= 6;
                        }
                        i10 = i13;
                        z4 = false;
                        i8 = -1;
                        i9 = -1;
                    }
                    i10 = i13;
                    i8 = -1;
                } else {
                    int i17 = i9 + 1;
                    if (i17 != indexOf) {
                        CharSequence charSequence3 = charSequenceArr[0];
                        if ((charSequence3 instanceof Spanned) && ((ro2[]) ((Spanned) charSequence3).getSpans(Utilities.j(i9, charSequence3.length(), 0), Utilities.j(i17, charSequenceArr[0].length(), 0), ro2.class)).length > 0) {
                            i10 = i13;
                            i8 = -1;
                        } else {
                            CharSequence h25 = h2(0, i9, charSequenceArr[0]);
                            CharSequence h26 = h2(i17, indexOf, charSequenceArr[0]);
                            CharSequence charSequence4 = charSequenceArr[0];
                            charSequenceArr[0] = an.C(h25, h26, h2(indexOf + 1, charSequence4.length(), charSequence4));
                            TLRPC.TL_messageEntityCode tL_messageEntityCode = new TLRPC.TL_messageEntityCode();
                            tL_messageEntityCode.offset = i9;
                            tL_messageEntityCode.length = (indexOf - i9) - 1;
                            arrayList.add(tL_messageEntityCode);
                            i13 -= 2;
                        }
                    }
                    i10 = i13;
                    z4 = false;
                    i8 = -1;
                    i9 = -1;
                }
            }
        }
        if (i9 != i8 && z4) {
            CharSequence h27 = h2(0, i9, charSequenceArr[0]);
            CharSequence charSequence5 = charSequenceArr[0];
            charSequenceArr[0] = an.C(h27, h2(i9 + 2, charSequence5.length(), charSequence5));
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            TLRPC.TL_messageEntityCode tL_messageEntityCode2 = new TLRPC.TL_messageEntityCode();
            tL_messageEntityCode2.offset = i9;
            tL_messageEntityCode2.length = 1;
            arrayList.add(tL_messageEntityCode2);
        }
        CharSequence charSequence6 = charSequenceArr[0];
        if (charSequence6 instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence6;
            hqd[] hqdVarArr = (hqd[]) spanned.getSpans(0, charSequence6.length(), hqd.class);
            if (hqdVarArr != null && hqdVarArr.length > 0) {
                for (hqd hqdVar : hqdVarArr) {
                    int spanStart = spanned.getSpanStart(hqdVar);
                    int spanEnd = spanned.getSpanEnd(hqdVar);
                    if (!B(spanStart, arrayList, false) && !B(spanEnd, arrayList, true)) {
                        if (arrayList != null && !arrayList.isEmpty()) {
                            int size = arrayList.size();
                            for (int i18 = 0; i18 < size; i18++) {
                                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i18);
                                int i19 = messageEntity.offset;
                                if (i19 <= spanStart || i19 + messageEntity.length > spanEnd) {
                                }
                            }
                        }
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        e(hqdVar.b.a, spanStart, spanEnd, arrayList);
                    }
                }
            }
            sce[] sceVarArr = (sce[]) spanned.getSpans(0, charSequenceArr[0].length(), sce.class);
            if (sceVarArr != null && sceVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (int i20 = 0; i20 < sceVarArr.length; i20++) {
                    TLRPC.TL_inputMessageEntityMentionName tL_inputMessageEntityMentionName = new TLRPC.TL_inputMessageEntityMentionName();
                    kq7 messagesController = getMessagesController();
                    tL_inputMessageEntityMentionName.user_id = messagesController.u1(messagesController.b2(Utilities.A(sceVarArr[i20].getURL())));
                    tL_inputMessageEntityMentionName.offset = spanned.getSpanStart(sceVarArr[i20]);
                    tL_inputMessageEntityMentionName.length = Math.min(spanned.getSpanEnd(sceVarArr[i20]), charSequenceArr[0].length()) - tL_inputMessageEntityMentionName.offset;
                    if (charSequenceArr[0].charAt((i + min) - 1) == ' ') {
                        tL_inputMessageEntityMentionName.length--;
                    }
                    arrayList.add(tL_inputMessageEntityMentionName);
                }
            }
            rce[] rceVarArr = (rce[]) spanned.getSpans(0, charSequenceArr[0].length(), rce.class);
            if (rceVarArr != null && rceVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (int i21 = 0; i21 < rceVarArr.length; i21++) {
                    TLRPC.TL_messageEntityTextUrl tL_messageEntityTextUrl = new TLRPC.TL_messageEntityTextUrl();
                    tL_messageEntityTextUrl.offset = spanned.getSpanStart(rceVarArr[i21]);
                    tL_messageEntityTextUrl.length = Math.min(spanned.getSpanEnd(rceVarArr[i21]), charSequenceArr[0].length()) - tL_messageEntityTextUrl.offset;
                    tL_messageEntityTextUrl.url = rceVarArr[i21].getURL();
                    arrayList.add(tL_messageEntityTextUrl);
                    gqd gqdVar = rceVarArr[i21].a;
                    if (gqdVar != null) {
                        int i22 = gqdVar.a;
                        int i23 = tL_messageEntityTextUrl.offset;
                        e(i22, i23, tL_messageEntityTextUrl.length + i23, arrayList);
                    }
                }
            }
            ao[] aoVarArr = (ao[]) spanned.getSpans(0, charSequenceArr[0].length(), ao.class);
            if (aoVarArr != null && aoVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (ao aoVar : aoVarArr) {
                    if (aoVar != null) {
                        try {
                            TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                            tL_messageEntityCustomEmoji.offset = spanned.getSpanStart(aoVar);
                            tL_messageEntityCustomEmoji.length = Math.min(spanned.getSpanEnd(aoVar), charSequenceArr[0].length()) - tL_messageEntityCustomEmoji.offset;
                            tL_messageEntityCustomEmoji.document_id = aoVar.getDocumentId();
                            tL_messageEntityCustomEmoji.document = aoVar.document;
                            arrayList.add(tL_messageEntityCustomEmoji);
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                    }
                }
            }
            ro2[] ro2VarArr = (ro2[]) spanned.getSpans(0, charSequenceArr[0].length(), ro2.class);
            if (ro2VarArr != null && ro2VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (ro2 ro2Var : ro2VarArr) {
                    if (ro2Var != null) {
                        try {
                            TLRPC.TL_messageEntityPre tL_messageEntityPre2 = new TLRPC.TL_messageEntityPre();
                            tL_messageEntityPre2.offset = spanned.getSpanStart(ro2Var);
                            tL_messageEntityPre2.length = Math.min(spanned.getSpanEnd(ro2Var), charSequenceArr[0].length()) - tL_messageEntityPre2.offset;
                            tL_messageEntityPre2.language = ro2Var.a;
                            arrayList.add(tL_messageEntityPre2);
                        } catch (Exception e3) {
                            mk4.g(e3, true);
                        }
                    }
                }
            }
            gj9[] gj9VarArr = (gj9[]) spanned.getSpans(0, charSequenceArr[0].length(), gj9.class);
            if (gj9VarArr != null && gj9VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (gj9 gj9Var : gj9VarArr) {
                    if (gj9Var != null) {
                        try {
                            TLRPC.TL_messageEntityBlockquote tL_messageEntityBlockquote = new TLRPC.TL_messageEntityBlockquote();
                            tL_messageEntityBlockquote.offset = spanned.getSpanStart(gj9Var);
                            tL_messageEntityBlockquote.length = Math.min(spanned.getSpanEnd(gj9Var), charSequenceArr[0].length()) - tL_messageEntityBlockquote.offset;
                            tL_messageEntityBlockquote.collapsed = gj9Var.e;
                            arrayList.add(tL_messageEntityBlockquote);
                        } catch (Exception e4) {
                            mk4.g(e4, true);
                        }
                    }
                }
            }
            fx4[] fx4VarArr = (fx4[]) spanned.getSpans(0, charSequenceArr[0].length(), fx4.class);
            if (fx4VarArr != null && fx4VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (fx4 fx4Var : fx4VarArr) {
                    if (fx4Var != null) {
                        try {
                            TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                            tL_messageEntityFormattedDate.offset = spanned.getSpanStart(fx4Var);
                            tL_messageEntityFormattedDate.length = Math.min(spanned.getSpanEnd(fx4Var), charSequenceArr[0].length()) - tL_messageEntityFormattedDate.offset;
                            TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate2 = fx4Var.b;
                            tL_messageEntityFormattedDate.relative = tL_messageEntityFormattedDate2.relative;
                            tL_messageEntityFormattedDate.short_time = tL_messageEntityFormattedDate2.short_time;
                            tL_messageEntityFormattedDate.long_time = tL_messageEntityFormattedDate2.long_time;
                            tL_messageEntityFormattedDate.long_date = tL_messageEntityFormattedDate2.long_date;
                            tL_messageEntityFormattedDate.short_date = tL_messageEntityFormattedDate2.short_date;
                            tL_messageEntityFormattedDate.day_of_week = tL_messageEntityFormattedDate2.day_of_week;
                            tL_messageEntityFormattedDate.date = tL_messageEntityFormattedDate2.date;
                            arrayList.add(tL_messageEntityFormattedDate);
                        } catch (Exception e5) {
                            mk4.g(e5, true);
                        }
                    }
                }
            }
            if (spanned instanceof Spannable) {
                Spannable spannable = (Spannable) spanned;
                an.c(spannable, 1, false, false);
                URLSpan[] uRLSpanArr = (URLSpan[]) spannable.getSpans(0, charSequenceArr[0].length(), URLSpan.class);
                if (uRLSpanArr != null && uRLSpanArr.length > 0) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    for (int i24 = 0; i24 < uRLSpanArr.length; i24++) {
                        URLSpan uRLSpan = uRLSpanArr[i24];
                        if (!(uRLSpan instanceof rce) && !(uRLSpan instanceof sce) && !(uRLSpan instanceof fx4)) {
                            TLRPC.TL_messageEntityUrl tL_messageEntityUrl = new TLRPC.TL_messageEntityUrl();
                            tL_messageEntityUrl.offset = spanned.getSpanStart(uRLSpanArr[i24]);
                            tL_messageEntityUrl.length = Math.min(spanned.getSpanEnd(uRLSpanArr[i24]), charSequenceArr[0].length()) - tL_messageEntityUrl.offset;
                            tL_messageEntityUrl.url = uRLSpanArr[i24].getURL();
                            arrayList.add(tL_messageEntityUrl);
                            spannable.removeSpan(uRLSpanArr[i24]);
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
            Matcher matcher = k2.matcher(charSequence7);
            while (matcher.find()) {
                int start = matcher.start();
                int end = matcher.end();
                int i25 = 0;
                while (true) {
                    if (i25 < arrayList.size()) {
                        TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList.get(i25);
                        int i26 = messageEntity2.offset;
                        if (!an.D1(start, end, i26, messageEntity2.length + i26) || (!(messageEntity2 instanceof TLRPC.TL_messageEntityPre) && !(messageEntity2 instanceof TLRPC.TL_messageEntityCode) && !(messageEntity2 instanceof TLRPC.TL_messageEntityUrl) && !(messageEntity2 instanceof TLRPC.TL_messageEntityTonAddress) && !(messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl))) {
                            i25++;
                        }
                    } else {
                        try {
                            z3 = WalletEngine2.isValidAddress(matcher.group());
                        } catch (Throwable th) {
                            mk4.g(th, true);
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
            charSequence7 = m1(m1(m1(charSequence7, X1, arrayList, new po6((byte) 13)), Y1, arrayList, new po6((byte) 14)), Z1, arrayList, new po6((byte) 15));
            if (z) {
                charSequence7 = m1(charSequence7, a2, arrayList, new po6((byte) 16));
            }
        }
        while (charSequence7.length() > 0 && (charSequence7.charAt(0) == '\n' || charSequence7.charAt(0) == ' ')) {
            int i27 = 1;
            charSequence7 = charSequence7.subSequence(1, charSequence7.length());
            int i28 = 0;
            while (i28 < arrayList.size()) {
                TLRPC.MessageEntity messageEntity3 = (TLRPC.MessageEntity) arrayList.get(i28);
                int i29 = messageEntity3.offset;
                if (i29 == 0) {
                    messageEntity3.length -= i27;
                }
                messageEntity3.offset = Math.max(0, i29 - 1);
                i28++;
                i27 = 1;
            }
        }
        while (charSequence7.length() > 0 && (charSequence7.charAt(charSequence7.length() - 1) == '\n' || charSequence7.charAt(charSequence7.length() - 1) == ' ')) {
            charSequence7 = charSequence7.subSequence(0, charSequence7.length() - 1);
            for (int i30 = 0; i30 < arrayList.size(); i30++) {
                TLRPC.MessageEntity messageEntity4 = (TLRPC.MessageEntity) arrayList.get(i30);
                if (messageEntity4.offset + messageEntity4.length > charSequence7.length()) {
                    messageEntity4.length--;
                }
            }
        }
        charSequenceArr[0] = charSequence7;
        return arrayList;
    }

    public final void Z0(boolean r8, boolean r9, boolean r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q57.Z0(boolean, boolean, boolean, int):void");
    }

    public final void Z1(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
            getMessagesStorage().a.b(new l27(this, tL_messages_stickerSet, (byte) 4));
            if (!this.N0) {
                this.N0 = true;
                getMessagesStorage().a.b(new p27(this, (byte) 4));
            }
        }
    }

    public final long a0() {
        long j = 0;
        int i = 0;
        while (true) {
            ArrayList[] arrayListArr = this.w0;
            if (i < arrayListArr[0].size()) {
                TLRPC.StickerSet stickerSet = ((TLRPC.StickerSetCovered) arrayListArr[0].get(i)).set;
                if (!stickerSet.archived) {
                    j = s(j, stickerSet.id);
                }
                i++;
            } else {
                return j;
            }
        }
    }

    public final void a1(java.util.ArrayList r21, long r22, int r24, long r25, java.lang.Runnable r27, int r28, defpackage.uwd r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q57.a1(java.util.ArrayList, long, int, long, java.lang.Runnable, int, uwd):void");
    }

    public final boolean a2() {
        boolean[] zArr = this.b1;
        if ((!zArr[0] || this.R0 != 0 || !zArr[1]) && !this.k1 && !this.l1) {
            return false;
        }
        return true;
    }

    public final void b(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        int i;
        long j = tL_messages_stickerSet.set.id;
        fv6 fv6Var = this.M;
        if (fv6Var.h(j) < 0) {
            String str = tL_messages_stickerSet.set.short_name;
            ConcurrentHashMap concurrentHashMap = this.R;
            if (!concurrentHashMap.containsKey(str)) {
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                if (stickerSet.masks) {
                    i = 1;
                } else if (stickerSet.emojis) {
                    i = 5;
                } else {
                    i = 0;
                }
                ArrayList[] arrayListArr = this.K;
                arrayListArr[i].add(0, tL_messages_stickerSet);
                fv6Var.k(tL_messages_stickerSet.set.id, tL_messages_stickerSet);
                this.N.k(tL_messages_stickerSet.set.id, tL_messages_stickerSet);
                concurrentHashMap.put(tL_messages_stickerSet.set.short_name, tL_messages_stickerSet);
                fv6 fv6Var2 = new fv6();
                for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                    TLRPC.Document document = tL_messages_stickerSet.documents.get(i3);
                    fv6Var2.k(document.id, document);
                }
                for (int i4 = 0; i4 < tL_messages_stickerSet.packs.size(); i4++) {
                    o9c o9cVar = tL_messages_stickerSet.packs.get(i4);
                    String replace = o9cVar.emoticon.replace("️", "");
                    o9cVar.emoticon = replace;
                    ArrayList arrayList = (ArrayList) this.h0.get(replace);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        this.h0.put(o9cVar.emoticon, arrayList);
                    }
                    for (int i5 = 0; i5 < o9cVar.documents.size(); i5++) {
                        Long l = o9cVar.documents.get(i5);
                        if (this.g0.h(l.longValue()) < 0) {
                            this.g0.k(l.longValue(), o9cVar.emoticon);
                        }
                        TLRPC.Document document2 = (TLRPC.Document) fv6Var2.f(l.longValue());
                        if (document2 != null) {
                            arrayList.add(document2);
                        }
                    }
                }
                this.b0[i] = t(arrayListArr[i]);
                getNotificationCenter().k(e38.z0, Integer.valueOf(i), Boolean.TRUE);
                d1(i, false, true);
            }
        }
    }

    public final TLRPC.TL_messages_stickerSet b0(TLRPC.StickerSet stickerSet) {
        TLRPC.StickerSet stickerSet2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.M.f(stickerSet.id);
        if (tL_messages_stickerSet == null) {
            tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.Q.f(stickerSet.id);
            if (tL_messages_stickerSet != null && (stickerSet2 = tL_messages_stickerSet.set) != null) {
                if (stickerSet2.hash != stickerSet.hash) {
                    P0(stickerSet, false);
                }
                return tL_messages_stickerSet;
            }
            P0(stickerSet, true);
        }
        return tL_messages_stickerSet;
    }

    public final void b1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q57.b1():void");
    }

    public final void b2(java.lang.String r37, final long r38, final long r40, final int r42, final int r43, final long r44, boolean r46, final org.telegram.tgnet.TLRPC.User r47, final org.telegram.tgnet.TLRPC.Chat r48, final boolean r49, final defpackage.jm9 r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q57.b2(java.lang.String, long, long, int, int, long, boolean, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, boolean, jm9):void");
    }

    public final void c(TLRPC.Document document, int i, boolean z) {
        if (document == null) {
            return;
        }
        int i3 = 0;
        while (true) {
            int size = this.m0.size();
            ArrayList arrayList = this.m0;
            if (i3 < size) {
                TLRPC.Document document2 = (TLRPC.Document) arrayList.get(i3);
                if (document2.id == document.id) {
                    this.m0.remove(i3);
                    this.m0.add(0, document2);
                    break;
                }
                i3++;
            } else {
                arrayList.add(0, document);
                break;
            }
        }
        if ((this.m0.size() > getMessagesController().r4.k1.f() && !mfe.h(this.currentAccount).p()) || this.m0.size() > getMessagesController().r4.l1.f()) {
            getMessagesStorage().a.b(new s27(this, (TLRPC.Document) kl4.n(1, this.m0), (byte) 1));
            if (z) {
                an.h3(new c57(document, (byte) 1));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(document);
        B1(0, arrayList2, true, i, false);
    }

    public final void c1(boolean z) {
        if (!this.N1) {
            if (!this.O1 || z) {
                SharedPreferences l = xr1.l(new StringBuilder("saved_reactions_"), this.currentAccount, a.b, 0);
                this.K1.clear();
                this.K1.addAll(X0(l));
                this.N1 = true;
                this.O1 = true;
                ?? tLMethod = new TLMethod();
                tLMethod.hash = l.getLong("hash", 0L);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new o27(this, l, (byte) 0));
            }
        }
    }

    public final void c2(boolean z, String str, qhe qheVar) {
        boolean z2;
        if (z) {
            ?? tLMethod = new TLMethod();
            tLMethod.q = str;
            z2 = tLMethod;
        } else {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.q = str;
            z2 = tLMethod2;
        }
        getConnectionsManager().sendRequestTyped(z2, new oc((byte) 0), new c55(qheVar, (byte) 1));
    }

    public final void d(int i, Object obj, TLRPC.Document document, int i3, boolean z) {
        ArrayList[] arrayListArr;
        int i4;
        TLRPC.Document document2;
        boolean z2;
        int i5;
        if (i != 3) {
            if (vh7.F4(document) || vh7.U2(document, true)) {
                int i6 = 0;
                while (true) {
                    arrayListArr = this.j0;
                    if (i6 < arrayListArr[i].size()) {
                        TLRPC.Document document3 = (TLRPC.Document) arrayListArr[i].get(i6);
                        if (document3.id == document.id) {
                            arrayListArr[i].remove(i6);
                            if (!z) {
                                arrayListArr[i].add(0, document3);
                            }
                        } else {
                            i6++;
                        }
                    } else if (!z) {
                        arrayListArr[i].add(0, document);
                    }
                }
                int i7 = e38.Y4;
                if (i == 2) {
                    if (z) {
                        e38.e().k(i7, 0, document, 4);
                    } else {
                        if (arrayListArr[i].size() > getMessagesController().c3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        e38 e = e38.e();
                        if (z2) {
                            i5 = 6;
                        } else {
                            i5 = 5;
                        }
                        e.k(i7, 0, document, Integer.valueOf(i5));
                    }
                    ?? tLMethod = new TLMethod();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tLMethod.id = tL_inputDocument;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    byte[] bArr = document.file_reference;
                    tL_inputDocument.file_reference = bArr;
                    if (bArr == null) {
                        tL_inputDocument.file_reference = new byte[0];
                    }
                    tLMethod.unfave = z;
                    getConnectionsManager().sendRequest(tLMethod, new qi5(this, obj, tLMethod, (byte) 14));
                    i4 = getMessagesController().c3;
                } else {
                    if (i == 0 && z) {
                        e38.e().k(i7, 0, document, 3);
                        ?? tLMethod2 = new TLMethod();
                        TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
                        tLMethod2.id = tL_inputDocument2;
                        tL_inputDocument2.id = document.id;
                        tL_inputDocument2.access_hash = document.access_hash;
                        byte[] bArr2 = document.file_reference;
                        tL_inputDocument2.file_reference = bArr2;
                        if (bArr2 == null) {
                            tL_inputDocument2.file_reference = new byte[0];
                        }
                        tLMethod2.unsave = true;
                        getConnectionsManager().sendRequest(tLMethod2, new qi5(this, obj, tLMethod2, (byte) 15));
                    }
                    i4 = getMessagesController().b3;
                }
                if (arrayListArr[i].size() > i4 || z) {
                    if (z) {
                        document2 = document;
                    } else {
                        document2 = (TLRPC.Document) kl4.n(1, arrayListArr[i]);
                    }
                    getMessagesStorage().a.b(new ck4(this, i, document2, (byte) 6));
                }
                if (!z) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(document);
                    B1(i, arrayList, false, i3, false);
                }
                if (i == 2 || (i == 0 && z)) {
                    getNotificationCenter().k(e38.Z0, Boolean.FALSE, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d1(int i, boolean z, boolean z2) {
        e1(i, z, z2, false, null);
    }

    public final o57 d2(boolean z, String str, String str2, qhe qheVar, boolean z2) {
        o57 o57Var = new o57(str, str2, z);
        p57 p57Var = (p57) this.W1.get(o57Var);
        if (p57Var == null || (p57Var.b != null && z2)) {
            HashMap hashMap = this.V1;
            if (!hashMap.containsKey(o57Var)) {
                hashMap.put(o57Var, 0);
                e0(this.currentAccount).X(new String[]{str}, str2, true, new mv(this, o57Var, p57Var, qheVar, (byte) 15), false);
                return o57Var;
            }
        }
        if (p57Var != null) {
            qheVar.a(p57Var.a);
            return o57Var;
        }
        qheVar.a(new ArrayList());
        return o57Var;
    }

    public final void e1(int i, boolean z, boolean z2, boolean z3, qhe qheVar) {
        TLMethod<?> tLMethod;
        boolean[] zArr = this.Z;
        if (zArr[i]) {
            if (z3) {
                this.Y[i] = new fv1(this, i, z2, qheVar);
                return;
            } else if (qheVar != null) {
                qheVar.a(null);
                return;
            } else {
                return;
            }
        }
        char c = 1;
        ArrayList[] arrayListArr = this.w0;
        if (i == 3) {
            if (arrayListArr[0].isEmpty() || !getMessagesController().r3) {
                if (qheVar != null) {
                    qheVar.a(null);
                    return;
                }
                return;
            }
        } else if (i == 6) {
            if (arrayListArr[1].isEmpty() || !getMessagesController().r3) {
                if (qheVar != null) {
                    qheVar.a(null);
                    return;
                }
                return;
            }
        } else if (i != 4) {
            G0(i, z);
        }
        zArr[i] = true;
        if (z) {
            getMessagesStorage().a.b(new pf5(this, i, qheVar, (byte) 8));
        } else if (i != 3 && i != 6) {
            if (i == 4) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.stickerset = new TLRPC.TL_inputStickerSetAnimatedEmoji();
                getConnectionsManager().sendRequest(tLMethod2, new wo7(this, i, qheVar, (byte) 9));
                return;
            }
            long[] jArr = this.b0;
            long j = 0;
            if (i == 0) {
                ?? tLMethod3 = new TLMethod();
                if (!z2) {
                    j = jArr[i];
                }
                tLMethod3.hash = j;
                tLMethod = tLMethod3;
            } else if (i == 5) {
                ?? tLMethod4 = new TLMethod();
                if (!z2) {
                    j = jArr[i];
                }
                tLMethod4.hash = j;
                tLMethod = tLMethod4;
            } else {
                ?? tLMethod5 = new TLMethod();
                if (!z2) {
                    j = jArr[i];
                }
                tLMethod5.hash = j;
                tLMethod = tLMethod5;
            }
            getConnectionsManager().sendRequest(tLMethod, new ai(this, i, qheVar, j, (byte) 3));
        } else {
            if (i != 6) {
                c = 0;
            }
            TLRPC.TL_messages_allStickers tL_messages_allStickers = new TLRPC.TL_messages_allStickers();
            tL_messages_allStickers.hash2 = this.t0[c];
            int size = arrayListArr[c].size();
            for (int i3 = 0; i3 < size; i3++) {
                tL_messages_allStickers.sets.add(((TLRPC.StickerSetCovered) arrayListArr[c].get(i3)).set);
            }
            u1(i, tL_messages_allStickers, new eq0(qheVar, (byte) 6));
        }
    }

    public final void e2(String str) {
        kq7.w1(this.currentAccount).e4.edit().putString("reaction_on_double_tap", str).apply();
        this.s = str;
    }

    public final int f0() {
        int i = 1;
        if (this.i1 >= this.c1.size() - 1) {
            boolean[] zArr = this.b1;
            if (zArr[0] && zArr[1]) {
                i = 0;
            }
        }
        if (this.i1 > 0) {
            return i | 2;
        }
        return i;
    }

    public final void f1(String str, boolean z, boolean z2) {
        HashSet hashSet = this.W;
        if (!hashSet.contains(str)) {
            if (!z || this.U.get(str) == null) {
                hashSet.add(str);
                if (z2) {
                    getMessagesStorage().a.b(new v27(this, str, z, (byte) 1));
                    return;
                }
                ?? tLMethod = new TLMethod();
                if (Objects.equals(getUserConfig().f0, str)) {
                    tLMethod.stickerset = new TLRPC.TL_inputStickerSetPremiumGifts();
                } else if (z) {
                    TLRPC.TL_inputStickerSetDice tL_inputStickerSetDice = new TLRPC.TL_inputStickerSetDice();
                    tL_inputStickerSetDice.emoticon = str;
                    tLMethod.stickerset = tL_inputStickerSetDice;
                } else {
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_inputStickerSetShortName.short_name = str;
                    tLMethod.stickerset = tL_inputStickerSetShortName;
                }
                getConnectionsManager().sendRequest(tLMethod, new wl1(this, str, z, (byte) 6));
            }
        }
    }

    public final void f2(float f, float f3, long j, long j3) {
        l57 V = V(j, j3);
        if (V != null) {
            if (Math.abs(V.d - f) >= 0.001f || Math.abs(V.e - f3) >= 0.001f) {
                V.d = f;
                V.e = f3;
                Context context = a.b;
                SharedPreferences.Editor edit = context.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).edit();
                edit.putString(Objects.hash(Long.valueOf(j), Long.valueOf(j3)) + "", V.toString()).apply();
            }
        }
    }

    public final void g0(final int i, final int i3, final long j, final long j3, boolean z) {
        if (!z && !dm3.B(j)) {
            e8d e8dVar = new e8d();
            if (i == 0) {
                e8dVar.filters.add(new TLRPC.TL_inputMessagesFilterPhotoVideo());
            } else if (i == 1) {
                e8dVar.filters.add(new TLRPC.TL_inputMessagesFilterDocument());
            } else if (i == 2) {
                e8dVar.filters.add(new TLRPC.TL_inputMessagesFilterRoundVoice());
            } else if (i == 3) {
                e8dVar.filters.add(new TLRPC.TL_inputMessagesFilterUrl());
            } else if (i == 4) {
                e8dVar.filters.add(new TLRPC.TL_inputMessagesFilterMusic());
            } else if (i == 5) {
                e8dVar.filters.add(new TLRPC.TL_inputMessagesFilterGif());
            } else if (i == 8) {
                e8dVar.filters.add(new TLRPC.TL_inputMessagesFilterPoll());
            }
            if (j3 != 0) {
                if (j == getUserConfig().e()) {
                    e8dVar.saved_peer_id = getMessagesController().n1(j3);
                    e8dVar.flags |= 4;
                } else {
                    e8dVar.top_msg_id = (int) j3;
                    e8dVar.flags |= 1;
                }
            }
            e8dVar.peer = getMessagesController().n1(j);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(e8dVar, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    if (tLObject instanceof Vector) {
                        Vector vector = (Vector) tLObject;
                        if (!vector.objects.isEmpty()) {
                            an.h3(new j37(q57.this, j, false, ((gnc) vector.objects.get(0)).count, i, 0, j3, i3));
                        }
                    }
                }
            }), i3);
            return;
        }
        getMessagesStorage().a.b(new Runnable() {
            @Override
            public final void run() {
                boolean z2;
                SQLiteCursor queryFinalized;
                int i4;
                int i5;
                long j4;
                q57 q57Var;
                int i6 = i3;
                long j5 = j3;
                int i7 = (j5 > 0L ? 1 : (j5 == 0L ? 0 : -1));
                q57 q57Var2 = q57.this;
                long j6 = j;
                byte b = i;
                try {
                    if (i7 != 0) {
                        SQLiteDatabase sQLiteDatabase = q57Var2.getMessagesStorage().b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT count, old FROM media_counts_topics WHERE uid = " + j6 + " AND topic_id = " + j5 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = q57Var2.getMessagesStorage().b;
                        Locale locale2 = Locale.US;
                        queryFinalized = sQLiteDatabase2.queryFinalized("SELECT count, old FROM media_counts_v2 WHERE uid = " + j6 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                    }
                    if (queryFinalized.next()) {
                        i4 = queryFinalized.intValue(0);
                        i5 = queryFinalized.intValue(1);
                    } else {
                        i4 = -1;
                        i5 = 0;
                    }
                    queryFinalized.dispose();
                    if (i4 == -1 && dm3.B(j6)) {
                        SQLiteCursor queryFinalized2 = q57Var2.getMessagesStorage().b.queryFinalized("SELECT COUNT(mid) FROM media_v4 WHERE uid = " + j6 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                        if (queryFinalized2.next()) {
                            i4 = queryFinalized2.intValue(0);
                        }
                        int i8 = i4;
                        queryFinalized2.dispose();
                        if (i8 != -1) {
                            j4 = j5;
                            q57Var2.M1(b, i8, j6, j4);
                            q57Var = q57Var2;
                        } else {
                            j4 = j5;
                            q57Var = q57Var2;
                        }
                        i4 = i8;
                    } else {
                        j4 = j5;
                        q57Var = q57Var2;
                    }
                    z2 = true;
                } catch (Exception e) {
                    e = e;
                    z2 = true;
                }
                try {
                    an.h3(new j37(q57Var, j6, true, i4, b, i5, j4, i6));
                } catch (Exception e3) {
                    e = e3;
                    mk4.g(e, z2);
                }
            }
        });
    }

    public final void g1(boolean z, boolean z2) {
        int i;
        ArrayList[] arrayListArr = this.y0;
        if (!arrayListArr[z ? 1 : 0].isEmpty()) {
            arrayListArr[z ? 1 : 0].clear();
            ArrayList[] arrayListArr2 = this.w0;
            long r = r(arrayListArr2[z ? 1 : 0], z);
            long[] jArr = this.t0;
            jArr[z ? 1 : 0] = r;
            e38 notificationCenter = getNotificationCenter();
            if (z) {
                i = e38.C0;
            } else {
                i = e38.B0;
            }
            notificationCenter.k(i, new Object[0]);
            L1(z, arrayListArr2[z ? 1 : 0], arrayListArr[z ? 1 : 0], this.u0[z ? 1 : 0], jArr[z ? 1 : 0], this.v0);
            if (z2) {
                getConnectionsManager().sendRequest(new h9d(), new cj2((byte) 0));
            }
        }
    }

    public final void g2(vg0 vg0Var, String str, String str2, String str3) {
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        tL_inputStickerSetShortName.short_name = str;
        e0(this.currentAccount).n0(tL_inputStickerSetShortName, 0, false, false, new vo7(str2, vg0Var, str3, (byte) 29));
    }

    public final void h0(long j, int i, long j3) {
        getMessagesStorage().a.b(new c60(this, j3, j, i, (byte) 3));
    }

    public final void h1(long j) {
        if (this.y0[0].contains(Long.valueOf(j))) {
            ArrayList[] arrayListArr = this.z0;
            if (!arrayListArr[0].contains(Long.valueOf(j))) {
                arrayListArr[0].add(Long.valueOf(j));
                h9d h9dVar = new h9d();
                h9dVar.id.add(Long.valueOf(j));
                getConnectionsManager().sendRequest(h9dVar, new cj2((byte) 0));
                an.i3(new n37(this, j, (byte) 1), 1000L);
            }
        }
    }

    public final void i1(long j, boolean z) {
        this.P.remove(Long.valueOf(j));
        ArrayList arrayList = this.O;
        if (z && !arrayList.contains(Long.valueOf(j))) {
            arrayList.add(Long.valueOf(j));
        }
        if (!z) {
            arrayList.remove(Long.valueOf(j));
        }
    }

    public final void i2(long j, long j3, boolean z) {
        l57 V = V(j, j3);
        if (V != null && V.c != z) {
            V.c = z;
            Context context = a.b;
            SharedPreferences.Editor edit = context.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).edit();
            edit.putString(Objects.hash(Long.valueOf(j), Long.valueOf(j3)) + "", V.toString()).apply();
        }
    }

    public final Integer j0(boolean z) {
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        ArrayList<TLRPC.TL_premiumSubscriptionOption> arrayList;
        double d;
        int i;
        double d3;
        w59 w59Var;
        v59 v59Var;
        v59 v59Var2;
        double d4;
        int i3;
        w59 w59Var2;
        v59 v59Var3;
        if ((z && (!vk0.h().j() || vk0.h().e == null)) || (tL_help_premiumPromo = this.H) == null) {
            return null;
        }
        ArrayList<TLRPC.TL_premiumSubscriptionOption> arrayList2 = tL_help_premiumPromo.period_options;
        int size = arrayList2.size();
        int i4 = 0;
        double d5 = 0.0d;
        boolean z2 = false;
        int i5 = 0;
        while (i5 < size) {
            TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = arrayList2.get(i5);
            i5++;
            TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption2 = tL_premiumSubscriptionOption;
            if (z) {
                if (tL_premiumSubscriptionOption2.current) {
                    v59Var2 = null;
                    if (Objects.equals(tL_premiumSubscriptionOption2.transaction.replaceAll("^(.*?)(?:\\.\\.\\d*|)$", "$1"), vk0.h().e)) {
                        if (a41.b() && (w59Var2 = vk0.l) != null) {
                            ArrayList arrayList3 = w59Var2.h;
                            int size2 = arrayList3.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size2) {
                                    Object obj = arrayList3.get(i6);
                                    i6++;
                                    v59Var3 = (v59) obj;
                                    String str = ((u59) v59Var3.b.a.get(0)).d;
                                    int i7 = tL_premiumSubscriptionOption2.months;
                                    if (i7 == 12) {
                                        if (str.equals("P1Y")) {
                                            break;
                                        }
                                    } else {
                                        Locale locale = Locale.ROOT;
                                        if (str.equals("P" + i7 + "M")) {
                                            break;
                                        }
                                    }
                                } else {
                                    v59Var3 = v59Var2;
                                    break;
                                }
                            }
                            if (v59Var3 == null) {
                                d4 = tL_premiumSubscriptionOption2.amount;
                                i3 = tL_premiumSubscriptionOption2.months;
                            } else {
                                d4 = ((u59) v59Var3.b.a.get(0)).b;
                                i3 = tL_premiumSubscriptionOption2.months;
                            }
                        } else {
                            d4 = tL_premiumSubscriptionOption2.amount;
                            i3 = tL_premiumSubscriptionOption2.months;
                        }
                        d5 = d4 / i3;
                        z2 = true;
                    }
                }
            } else {
                v59Var2 = null;
                if (tL_premiumSubscriptionOption2.months == 1) {
                    if (a41.b()) {
                    }
                    d4 = tL_premiumSubscriptionOption2.amount;
                    i3 = tL_premiumSubscriptionOption2.months;
                    d5 = d4 / i3;
                    z2 = true;
                }
            }
        }
        ArrayList<TLRPC.TL_premiumSubscriptionOption> arrayList4 = this.H.period_options;
        int size3 = arrayList4.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size3) {
            TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption3 = arrayList4.get(i9);
            i9++;
            TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption4 = tL_premiumSubscriptionOption3;
            if (z2 && tL_premiumSubscriptionOption4.months == 12) {
                if (!a41.b() && (w59Var = vk0.l) != null) {
                    ArrayList arrayList5 = w59Var.h;
                    int size4 = arrayList5.size();
                    int i10 = i4;
                    while (true) {
                        if (i10 < size4) {
                            Object obj2 = arrayList5.get(i10);
                            i10++;
                            v59Var = (v59) obj2;
                            String str2 = ((u59) v59Var.b.a.get(i4)).d;
                            int i11 = tL_premiumSubscriptionOption4.months;
                            arrayList = arrayList4;
                            if (i11 == 12) {
                                if (str2.equals("P1Y")) {
                                    break;
                                }
                                arrayList4 = arrayList;
                                i4 = 0;
                            } else {
                                Locale locale2 = Locale.ROOT;
                                if (str2.equals("P" + i11 + "M")) {
                                    break;
                                }
                                arrayList4 = arrayList;
                                i4 = 0;
                            }
                        } else {
                            arrayList = arrayList4;
                            v59Var = null;
                            break;
                        }
                    }
                    if (v59Var == null) {
                        d3 = tL_premiumSubscriptionOption4.amount / tL_premiumSubscriptionOption4.months;
                        i4 = 0;
                        i8 = (int) ((1.0d - (d3 / d5)) * 100.0d);
                    } else {
                        i4 = 0;
                        d = ((u59) v59Var.b.a.get(0)).b;
                        i = tL_premiumSubscriptionOption4.months;
                    }
                } else {
                    arrayList = arrayList4;
                    d = tL_premiumSubscriptionOption4.amount;
                    i = tL_premiumSubscriptionOption4.months;
                }
                d3 = d / i;
                i8 = (int) ((1.0d - (d3 / d5)) * 100.0d);
            } else {
                arrayList = arrayList4;
            }
            arrayList4 = arrayList;
        }
        if (!z2 || i8 <= 0) {
            return null;
        }
        return Integer.valueOf(i8);
    }

    public final void j1(long j, boolean z) {
        this.O.remove(Long.valueOf(j));
        ArrayList arrayList = this.P;
        if (z && !arrayList.contains(Long.valueOf(j))) {
            arrayList.add(Long.valueOf(j));
        }
        if (!z) {
            arrayList.remove(Long.valueOf(j));
        }
    }

    public final void j2(Context context, TLObject tLObject, int i, e eVar, boolean z, boolean z2) {
        k2(context, tLObject, null, i, eVar, null, z, z2, null, true);
    }

    public final ArrayList k0(int i, boolean z) {
        ArrayList[] arrayListArr = this.j0;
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

    public final void k1(long j, boolean z, boolean z2) {
        int i;
        if (z) {
            i = 5;
        } else if (z2) {
            i = 1;
        } else {
            i = 0;
        }
        ArrayList u0 = u0(i);
        if (u0 != null) {
            for (int i3 = 0; i3 < u0.size(); i3++) {
                if (((TLRPC.TL_messages_stickerSet) u0.get(i3)).set.id == j) {
                    u0.remove(i3);
                    u0.add(0, (TLRPC.TL_messages_stickerSet) u0.get(i3));
                    getNotificationCenter().k(e38.z0, Integer.valueOf(i), Boolean.FALSE);
                    return;
                }
            }
        }
    }

    public final void k2(final android.content.Context r22, final org.telegram.tgnet.TLObject r23, final org.telegram.tgnet.TLRPC.Document r24, final int r25, final org.telegram.ui.ActionBar.e r26, final android.widget.FrameLayout r27, final boolean r28, boolean r29, final java.lang.Runnable r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q57.k2(android.content.Context, org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$Document, int, org.telegram.ui.ActionBar.e, android.widget.FrameLayout, boolean, boolean, java.lang.Runnable, boolean):void");
    }

    public final SharedPreferences l() {
        if (this.v1 == null) {
            SharedPreferences l = xr1.l(new StringBuilder("ai_chat_styles"), this.currentAccount, a.b, 0);
            this.v1 = l;
            for (Map.Entry<String, ?> entry : l.getAll().entrySet()) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.v((String) entry.getValue()));
                    q3c a = q3c.a(serializedData, serializedData.readInt32(true), true);
                    serializedData.cleanup();
                    if (a != null) {
                        this.u1.k(Utilities.A(entry.getKey()).longValue(), a);
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        }
        return this.v1;
    }

    public final int l0() {
        ArrayList arrayList = this.d1;
        boolean isEmpty = arrayList.isEmpty();
        int[] iArr = this.a1;
        if (isEmpty) {
            return Math.max(Math.max(iArr[0] + iArr[1], this.Z0), arrayList.size());
        }
        return Math.max(iArr[0] + iArr[1], arrayList.size());
    }

    public final void l1(String str, TLRPC.Document document, boolean z) {
        this.d0.remove(str);
        c4a c4aVar = this.D0;
        ArrayList arrayList = c4aVar.e;
        boolean z2 = true;
        if (z) {
            int i = 0;
            while (true) {
                if (i < arrayList.size()) {
                    if (((b4a) arrayList.get(i)).d && str.equals(((b4a) arrayList.get(i)).b)) {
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
            int i3 = 0;
            while (true) {
                if (i3 < arrayList.size()) {
                    if (((b4a) arrayList.get(i3)).d && str.equals(((b4a) arrayList.get(i3)).b)) {
                        ((b4a) arrayList.get(i3)).d = false;
                        ((b4a) arrayList.get(i3)).a = document;
                        break;
                    }
                    i3++;
                } else {
                    z2 = false;
                    break;
                }
            }
            if (z2) {
                c4aVar.h();
            }
        }
        if (z2) {
            e38.f(c4aVar.c).k(e38.n5, new Object[0]);
        }
    }

    public final void l2(final Context context, int i, final e eVar, final FrameLayout frameLayout, final boolean z, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final int i3, final boolean z2) {
        boolean z3;
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
        long j = stickerSet.id;
        tL_inputStickerSetID.id = j;
        if (i != 0) {
            ?? tLMethod = new TLMethod();
            tLMethod.stickerset = tL_inputStickerSetID;
            if (i == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            tLMethod.archived = z3;
            i1(stickerSet.id, true);
            getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                    final q57 q57Var = q57.this;
                    final TLRPC.StickerSet stickerSet2 = stickerSet;
                    final e eVar2 = eVar;
                    final boolean z4 = z;
                    final byte b = i3;
                    final boolean z5 = z2;
                    final FrameLayout frameLayout2 = frameLayout;
                    final Context context2 = context;
                    final TLObject tLObject3 = tLObject;
                    final TLRPC.Document document2 = document;
                    an.h3(new Runnable() {
                        @Override
                        public final void run() {
                            q57 q57Var2 = q57.this;
                            fv6 fv6Var = q57Var2.X;
                            TLRPC.StickerSet stickerSet3 = stickerSet2;
                            fv6Var.l(stickerSet3.id);
                            TLObject tLObject4 = tLObject2;
                            boolean z6 = tLObject4 instanceof nnc;
                            e eVar3 = eVar2;
                            byte b3 = b;
                            if (z6) {
                                q57Var2.E1(eVar3, z4, b3, (nnc) tLObject4);
                            }
                            q57Var2.e1(b3, false, false, true, new l47(q57Var2, stickerSet3, (byte) 0));
                            if (tL_error == null && z5) {
                                FrameLayout frameLayout3 = frameLayout2;
                                Context context3 = context2;
                                TLObject tLObject5 = tLObject3;
                                TLRPC.Document document3 = document2;
                                if (frameLayout3 != null) {
                                    q51.f(frameLayout3, new vmb(context3, tLObject5, 1, 2, document3, eVar3.getResourceProvider()), 1500).j();
                                } else if (eVar3 != null) {
                                    q51.g(eVar3, new vmb(context3, tLObject5, 1, 2, document3, eVar3.getResourceProvider()), 1500).j();
                                }
                            }
                        }
                    });
                }
            });
            return;
        }
        j1(j, true);
        ?? tLMethod2 = new TLMethod();
        tLMethod2.stickerset = tL_inputStickerSetID;
        getConnectionsManager().sendRequest(tLMethod2, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                an.h3(new ck4(q57.this, stickerSet, i3, (byte) 8));
            }
        });
    }

    public final boolean m(long j) {
        for (int i = 0; i < this.b.bots.size(); i++) {
            if (this.b.bots.get(i).bot_id == j) {
                return true;
            }
        }
        return false;
    }

    public final void m2(int r7, long r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q57.m2(int, long):void");
    }

    public final ArrayList n(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, boolean z, boolean z2) {
        boolean z3;
        if (arrayList.isEmpty()) {
            return null;
        }
        fv6 fv6Var = new fv6();
        for (int i = 0; i < arrayList2.size(); i++) {
            TLRPC.User user = (TLRPC.User) arrayList2.get(i);
            fv6Var.k(user.id, user);
        }
        fv6 fv6Var2 = new fv6();
        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList3.get(i3);
            fv6Var2.k(chat.id, chat);
        }
        ArrayList arrayList4 = new ArrayList();
        if (z2) {
            an.h3(new fi(this, arrayList2, z, arrayList3, (byte) 24));
            int size = arrayList.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i5);
                if ((vh7.r1(message) instanceof TLRPC.TL_messageMediaDocument) || (vh7.r1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                    i4++;
                }
                fv6 fv6Var3 = fv6Var2;
                int i6 = i4;
                int i7 = this.currentAccount;
                if (i6 < 30) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                arrayList4.add(new vh7(i7, message, fv6Var, fv6Var3, false, z3));
                i5++;
                fv6Var2 = fv6Var3;
                i4 = i6;
            }
            return arrayList4;
        }
        an.h3(new q37(this, arrayList2, z, arrayList3, arrayList, arrayList4, fv6Var, fv6Var2, (byte) 0));
        return null;
    }

    public final org.telegram.tgnet.TLRPC.TL_messages_stickerSet n0(final org.telegram.tgnet.TLRPC.InputStickerSet r11, final java.lang.Integer r12, final boolean r13, boolean r14, final defpackage.qhe r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q57.n0(org.telegram.tgnet.TLRPC$InputStickerSet, java.lang.Integer, boolean, boolean, qhe):org.telegram.tgnet.TLRPC$TL_messages_stickerSet");
    }

    public final void n1() {
        ArrayList arrayList = this.h;
        if (arrayList != null && !this.y && il6.e(8200) && this.currentAccount == mfe.w0) {
            this.y = true;
            ArrayList arrayList2 = new ArrayList(arrayList);
            int min = Math.min(arrayList2.size(), 10);
            for (int i = 0; i < min; i++) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) arrayList2.get(i);
                o1(oz5.b(tL_availableReaction.activate_animation), 0);
                o1(oz5.b(tL_availableReaction.appear_animation), 0);
            }
            for (int i3 = 0; i3 < min; i3++) {
                o1(oz5.b(((TLRPC.TL_availableReaction) arrayList2.get(i3)).effect_animation), 0);
            }
        }
    }

    public final void n2(long j, bac bacVar) {
        TL_bots.BotInfo botInfo = (TL_bots.BotInfo) this.B1.get(bacVar.bot_id + "_" + j);
        if (botInfo != null) {
            botInfo.commands = bacVar.commands;
            getNotificationCenter().k(e38.F0, botInfo, 0);
        }
        getMessagesStorage().a.b(new zo6(this, bacVar, j, (byte) 3));
    }

    public final void o(ArrayList arrayList, fv6 fv6Var, ArrayList arrayList2, ArrayList arrayList3, long j, boolean z) {
        fv6 fv6Var2 = new fv6();
        for (int i = 0; i < arrayList2.size(); i++) {
            TLRPC.User user = (TLRPC.User) arrayList2.get(i);
            fv6Var2.k(user.id, user);
        }
        fv6 fv6Var3 = new fv6();
        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList3.get(i3);
            fv6Var3.k(chat.id, chat);
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList4.add(new vh7(this.currentAccount, (TLRPC.Message) arrayList.get(i4), fv6Var2, fv6Var3, false, false));
        }
        an.h3(new kv0(this, arrayList2, z, arrayList3, arrayList4, fv6Var, j));
    }

    public final TLRPC.TL_messages_stickerSet o0(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        return n0(inputStickerSet, null, z, false, null);
    }

    public final void o1(oz5 oz5Var, int i) {
        getFileLoader().Y(oz5Var, null, null, i, 11);
    }

    public final void o2() {
        vh7 vh7Var;
        ArrayList arrayList = this.c1;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.d1;
            vh7 vh7Var2 = null;
            if (i >= arrayList3.size()) {
                break;
            }
            vh7 vh7Var3 = (vh7) arrayList3.get(i);
            if ((!vh7Var3.J2() || vh7Var3.V2) && !hashSet.contains(Integer.valueOf(vh7Var3.i1()))) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList2.size()) {
                        break;
                    } else if (((vh7) arrayList2.get(i3)).i1() == vh7Var3.i1()) {
                        vh7Var2 = (vh7) arrayList2.get(i3);
                        break;
                    } else {
                        i3++;
                    }
                }
                if (vh7Var2 != null) {
                    vh7Var3.O(vh7Var2);
                    vh7Var3.z0 = vh7Var2.z0;
                    vh7Var3.y0 = vh7Var2.y0;
                }
                vh7Var3.p2 = true;
                arrayList.add(vh7Var3);
                hashSet.add(Integer.valueOf(vh7Var3.i1()));
            }
            i++;
        }
        for (int i4 = 0; i4 < this.e1.size(); i4++) {
            vh7 vh7Var4 = (vh7) this.e1.get(i4);
            if (!hashSet.contains(Integer.valueOf(vh7Var4.i1()))) {
                int i5 = 0;
                while (true) {
                    if (i5 < arrayList2.size()) {
                        if (((vh7) arrayList2.get(i5)).i1() == vh7Var4.i1()) {
                            vh7Var = (vh7) arrayList2.get(i5);
                            break;
                        }
                        i5++;
                    } else {
                        vh7Var = null;
                        break;
                    }
                }
                if (vh7Var != null) {
                    vh7Var4.O(vh7Var);
                    vh7Var4.z0 = vh7Var.z0;
                    vh7Var4.y0 = vh7Var.y0;
                }
                vh7Var4.p2 = true;
                arrayList.add(vh7Var4);
                hashSet.add(Integer.valueOf(vh7Var4.i1()));
            }
        }
    }

    public final void p() {
        int h = y2b.h(a.b) - 2;
        if (h <= 0) {
            h = 5;
        }
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        if (pxa.q.length() <= 0) {
            for (int i = 0; i < this.m1.size(); i++) {
                arrayList.add((t9c) this.m1.get(i));
                if (arrayList.size() == h - 2) {
                    break;
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 30) {
            z = true;
        }
        Utilities.e.b(new y47(this, z, arrayList, (byte) 1));
    }

    public final TLRPC.TL_messages_stickerSet p0(String str) {
        return (TLRPC.TL_messages_stickerSet) this.U.get(str);
    }

    public final void p2(String str) {
        HashMap hashMap = this.d0;
        if (hashMap.containsKey(str)) {
            return;
        }
        hashMap.put(str, new d4a(str, this.currentAccount));
        c4a c4aVar = this.D0;
        c4aVar.getClass();
        ?? obj = new Object();
        obj.b = str;
        int i = c4aVar.d;
        c4aVar.d = i + 1;
        obj.c = i;
        obj.d = true;
        c4aVar.e.add(obj);
    }

    public final TLRPC.TL_messages_stickerSet q0(long j) {
        return (TLRPC.TL_messages_stickerSet) this.M.f(j);
    }

    public final void q1() {
        ArrayList[] arrayListArr = this.j0;
        if (arrayListArr[3].isEmpty()) {
            return;
        }
        ArrayList arrayList = arrayListArr[3];
        this.C0 = (TLRPC.Document) arrayList.get(Utilities.b.nextInt(arrayList.size()));
        getFileLoader().Y(oz5.b(this.C0), this.C0, null, 0, 1);
    }

    public final void q2(TLRPC.Message message) {
        r2(message, false);
    }

    public final long r(ArrayList arrayList, boolean z) {
        long j = 0;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                TLRPC.StickerSet stickerSet = ((TLRPC.StickerSetCovered) arrayList.get(i)).set;
                if (!stickerSet.archived) {
                    j = s(j, stickerSet.id);
                    if (this.y0[z ? 1 : 0].contains(Long.valueOf(stickerSet.id))) {
                        j = s(j, 1L);
                    }
                }
            }
        }
        return j;
    }

    public final TLRPC.TL_messages_stickerSet r0(String str) {
        if (str == null) {
            return null;
        }
        return (TLRPC.TL_messages_stickerSet) this.R.get(str.toLowerCase());
    }

    public final void r1() {
        int i;
        boolean z = this.G0;
        ArrayList arrayList = this.F0;
        if (!z && arrayList.isEmpty()) {
            ?? tLMethod = new TLMethod();
            tLMethod.emoticon = p24.c("⭐").concat(p24.c("⭐"));
            tLMethod.hash = 0L;
            this.G0 = true;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new m27(this, (byte) 3));
            return;
        }
        for (int i3 = 0; i3 < Math.min(arrayList.size(), 3); i3++) {
            if (i3 == 2) {
                i = arrayList.size() - 1;
            } else {
                i = i3;
            }
            TLRPC.Document document = (TLRPC.Document) arrayList.get(i);
            if (vh7.i4(document)) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.C1 = false;
                imageReceiver.c0(oz5.b(document), null, null, "webp", null, 1);
                nz5.z().J(imageReceiver, null);
                ImageReceiver imageReceiver2 = new ImageReceiver(null);
                imageReceiver2.C1 = false;
                imageReceiver2.a0(oz5.d(vh7.J1(document), document), null, null, null, "tgs", null, 1);
                nz5.z().J(imageReceiver2, null);
            }
        }
    }

    public final void r2(TLRPC.Message message, boolean z) {
        if (message != null) {
            TLRPC.Document J0 = vh7.J0(message);
            String str = null;
            if (J0 != null) {
                int i = 0;
                while (true) {
                    if (i >= J0.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = J0.attributes.get(i);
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
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.R.get(str);
                if (tL_messages_stickerSet != null) {
                    int size = tL_messages_stickerSet.documents.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        TLRPC.Document document = tL_messages_stickerSet.documents.get(i3);
                        if (document.id == J0.id && document.dc_id == J0.dc_id) {
                            message.stickerVerified = 1;
                            return;
                        }
                    }
                } else if (z) {
                    an.h3(new rt6(this, message, str, (byte) 9));
                } else {
                    s2(message, str);
                }
            }
        }
    }

    public final void s1(TLRPC.StickerSetCovered stickerSetCovered) {
        TLRPC.StickerSet stickerSet;
        TLRPC.PhotoSize y;
        String str;
        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && (y = hk4.y(stickerSet.thumbs, 90, false, null, false)) != null) {
            TLRPC.Document document = stickerSetCovered.cover;
            if (document == null) {
                if (!stickerSetCovered.covers.isEmpty()) {
                    document = stickerSetCovered.covers.get(0);
                } else {
                    return;
                }
            }
            oz5 k = oz5.k(y, document, stickerSetCovered.set.thumb_version);
            if (k != null) {
                if (k.p == 1) {
                    str = "tgs";
                } else {
                    str = "webp";
                }
                getFileLoader().Y(k, stickerSetCovered, str, 3, 1);
            }
        }
    }

    public final void s2(TLRPC.Message message, String str) {
        HashMap hashMap = this.e0;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(message);
        ?? tLMethod = new TLMethod();
        tLMethod.stickerset = vh7.n1(message);
        getConnectionsManager().sendRequest(tLMethod, new f37(this, str, (byte) 0));
    }

    public final String t0(long j) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.M.f(j);
        if (tL_messages_stickerSet != null) {
            return tL_messages_stickerSet.set.short_name;
        }
        fv6[] fv6VarArr = this.x0;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) fv6VarArr[0].f(j);
        if (stickerSetCovered != null) {
            return stickerSetCovered.set.short_name;
        }
        TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) fv6VarArr[1].f(j);
        if (stickerSetCovered2 != null) {
            return stickerSetCovered2.set.short_name;
        }
        return null;
    }

    public final void t1(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        TLRPC.StickerSet stickerSet;
        TLRPC.PhotoSize y;
        ArrayList<TLRPC.Document> arrayList;
        oz5 k;
        String str;
        if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && (y = hk4.y(stickerSet.thumbs, 90, false, null, false)) != null && (arrayList = tL_messages_stickerSet.documents) != null && !arrayList.isEmpty() && (k = oz5.k(y, arrayList.get(0), tL_messages_stickerSet.set.thumb_version)) != null) {
            if (k.p == 1) {
                str = "tgs";
            } else {
                str = "webp";
            }
            getFileLoader().Y(k, tL_messages_stickerSet, str, 3, 1);
        }
    }

    public final ArrayList u0(int i) {
        ArrayList[] arrayListArr = this.K;
        if (i == 3) {
            return arrayListArr[2];
        }
        return arrayListArr[i];
    }

    public final void u1(int i, TLRPC.TL_messages_allStickers tL_messages_allStickers, Runnable runnable) {
        final fv6 fv6Var;
        final TLRPC.TL_messages_allStickers tL_messages_allStickers2;
        final int i3;
        final ArrayList arrayList = new ArrayList();
        if (tL_messages_allStickers.sets.isEmpty()) {
            C1(i, arrayList, false, (int) (System.currentTimeMillis() / 1000), tL_messages_allStickers.hash2, runnable);
            return;
        }
        q57 q57Var = this;
        int i4 = i;
        fv6 fv6Var2 = new fv6();
        int i5 = 0;
        while (i5 < tL_messages_allStickers.sets.size()) {
            final TLRPC.StickerSet stickerSet = tL_messages_allStickers.sets.get(i5);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) q57Var.M.f(stickerSet.id);
            if (tL_messages_stickerSet != null) {
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
                if (stickerSet2.hash == stickerSet.hash) {
                    stickerSet2.archived = stickerSet.archived;
                    stickerSet2.installed = stickerSet.installed;
                    stickerSet2.official = stickerSet.official;
                    fv6Var2.k(stickerSet2.id, tL_messages_stickerSet);
                    arrayList.add(tL_messages_stickerSet);
                    if (fv6Var2.m() == tL_messages_allStickers.sets.size()) {
                        q57Var.C1(i4, arrayList, false, (int) (System.currentTimeMillis() / 1000), tL_messages_allStickers.hash2, null);
                    }
                    fv6Var = fv6Var2;
                    tL_messages_allStickers2 = tL_messages_allStickers;
                    i3 = i5;
                    i5 = i3 + 1;
                    fv6Var2 = fv6Var;
                    tL_messages_allStickers = tL_messages_allStickers2;
                }
            }
            arrayList.add(null);
            ?? tLMethod = new TLMethod();
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            tLMethod.stickerset = tL_inputStickerSetID;
            tL_inputStickerSetID.id = stickerSet.id;
            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
            ConnectionsManager connectionsManager = q57Var.getConnectionsManager();
            final int i6 = i4;
            final q57 q57Var2 = q57Var;
            fv6Var = fv6Var2;
            tL_messages_allStickers2 = tL_messages_allStickers;
            i3 = i5;
            RequestDelegate requestDelegate = new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    an.h3(new nr3(q57.this, tLObject, arrayList, i3, fv6Var, stickerSet, tL_messages_allStickers2, i6));
                }
            };
            q57Var = q57Var2;
            i4 = i6;
            connectionsManager.sendRequest(tLMethod, requestDelegate);
            i5 = i3 + 1;
            fv6Var2 = fv6Var;
            tL_messages_allStickers = tL_messages_allStickers2;
        }
        runnable.run();
    }

    public final boolean v() {
        if (this.a0[0] && this.K[0].size() < 5 && this.j0[2].isEmpty()) {
            return false;
        }
        return true;
    }

    public final void v1(String str, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z2, int i) {
        an.h3(new e37(this, str, (byte) 5));
        Utilities.d.b(new p47(this, z2, tL_messages_stickerSet, i, str, z));
    }

    public final void w0(long j) {
        x0(j, true);
    }

    public final void w1(final boolean z, final ArrayList arrayList, final ArrayList arrayList2, final boolean z2, final boolean z3, final int i, final long j) {
        an.h3(new n47(this, z, (byte) 0));
        Utilities.d.b(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.o47.run():void");
            }
        });
    }

    public final void x(boolean z) {
        if (z) {
            this.x = 0;
            int[] iArr = this.u0;
            iArr[0] = 0;
            iArr[1] = 0;
        }
        Z0(false, true, false, 2);
        Z0(false, true, false, 3);
        Z0(false, false, true, 7);
        A();
        z();
        D();
        if (!this.c && (!this.d || Math.abs((System.currentTimeMillis() / 1000) - this.e) >= 3600)) {
            I0(true, false, null);
        }
        if (!this.I && (this.H == null || Math.abs((System.currentTimeMillis() / 1000) - this.J) >= 3600)) {
            V0(true);
        }
        C();
        F();
        if (getUserConfig().h0 != null) {
            String str = getUserConfig().h0;
            TLRPC.TL_messages_stickerSet r0 = r0(str);
            if (r0 == null) {
                r0 = p0(str);
            }
            if (r0 == null) {
                e0(this.currentAccount).f1(str, false, true);
            }
        }
        if (!this.r0 && System.currentTimeMillis() - getUserConfig().l0 >= 86400000) {
            this.r0 = true;
            ?? tLMethod = new TLMethod();
            tLMethod.stickerset = new TLRPC.TL_inputStickerSetEmojiGenericAnimations();
            getConnectionsManager().sendRequest(tLMethod, new m27(this, (byte) 0));
        }
        getMessagesController().G0();
    }

    public final void x0(long j, boolean z) {
        int i;
        int i3;
        ArrayList arrayList;
        t9c t9cVar;
        int i4;
        if (!getUserConfig().Z) {
            return;
        }
        mfe userConfig = getUserConfig();
        if (z) {
            i = userConfig.J;
        } else {
            i = userConfig.I;
        }
        int i5 = 1;
        if (i != 0) {
            i3 = Math.max(1, ((int) (System.currentTimeMillis() / 1000)) - i);
        } else {
            i3 = 60;
        }
        if (z) {
            arrayList = this.o1;
        } else {
            arrayList = this.n1;
        }
        int i6 = 0;
        while (true) {
            if (i6 < arrayList.size()) {
                t9cVar = (t9c) arrayList.get(i6);
                if (t9cVar.peer.user_id == j) {
                    break;
                }
                i6++;
            } else {
                t9cVar = 0;
                break;
            }
        }
        if (t9cVar == 0) {
            t9cVar = new TLObject();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            t9cVar.peer = tL_peerUser;
            tL_peerUser.user_id = j;
            arrayList.add(t9cVar);
        }
        t9cVar.rating = Math.exp(i3 / getMessagesController().X2) + t9cVar.rating;
        Collections.sort(arrayList, new cm6((byte) 5));
        if (arrayList.size() > 20) {
            kl4.v(1, arrayList);
        }
        if (z) {
            i5 = 3;
        }
        getMessagesStorage().a.b(new e47(this, j, i5, t9cVar.rating));
        e38 notificationCenter = getNotificationCenter();
        if (z) {
            i4 = e38.W0;
        } else {
            i4 = e38.V0;
        }
        notificationCenter.k(i4, new Object[0]);
    }

    public final void x1(final TLRPC.messages_Messages messages_messages, final long j, int i, int i3, final int i4, final int i5, long j3, final int i6, final int i7, final boolean z, final int i8) {
        long j4;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z2;
        ArrayList<TLRPC.Message> arrayList;
        int i13;
        if (a41.a) {
            ArrayList<TLRPC.Message> arrayList2 = messages_messages.messages;
            if (arrayList2 != null) {
                i13 = arrayList2.size();
            } else {
                i13 = 0;
            }
            StringBuilder sb = new StringBuilder("process load media messagesCount ");
            sb.append(i13);
            sb.append(" did ");
            j4 = j;
            sb.append(j4);
            sb.append(" topicId ");
            sb.append(j3);
            sb.append(" count = ");
            i9 = i;
            i10 = i3;
            sw2.w(sb, i9, " max_id=", i10, " min_id=");
            i11 = i5;
            sw2.w(sb, i4, " type = ", i11, " cache = ");
            i12 = i7;
            sw2.w(sb, i6, " classGuid = ", i12, " topReached=");
            z2 = z;
            sb.append(z2);
            mk4.b(sb.toString());
        } else {
            j4 = j;
            i9 = i;
            i10 = i3;
            i11 = i5;
            i12 = i7;
            z2 = z;
        }
        if (i6 != 0 && (arrayList = messages_messages.messages) != null && (((arrayList.isEmpty() && i4 == 0) || (messages_messages.messages.size() <= 1 && i4 != 0)) && !dm3.B(j4))) {
            if (i6 == 2) {
                return;
            }
            R0(j, i9, i10, i4, i11, j3, 0, i12, i8, null, null);
            return;
        }
        if (i6 == 0) {
            nz5.T(messages_messages.messages);
            getMessagesStorage().r1(messages_messages.users, messages_messages.chats, true, true);
            getMessagesStorage().a.b(new z37(this, i4, messages_messages.messages, z2, j, i3, i5, j3));
        }
        Utilities.g.b(new Runnable() {
            @Override
            public final void run() {
                TLRPC.messages_Messages messages_messages2;
                q57 q57Var;
                fv6 fv6Var = new fv6();
                int i14 = 0;
                while (true) {
                    messages_messages2 = messages_messages;
                    if (i14 >= messages_messages2.users.size()) {
                        break;
                    }
                    TLRPC.User user = messages_messages2.users.get(i14);
                    fv6Var.k(user.id, user);
                    i14++;
                }
                ArrayList arrayList3 = new ArrayList();
                int i15 = 0;
                while (true) {
                    int size = messages_messages2.messages.size();
                    q57Var = q57.this;
                    if (i15 >= size) {
                        break;
                    }
                    vh7 vh7Var = new vh7(q57Var.currentAccount, messages_messages2.messages.get(i15), fv6Var, (fv6) null, true, false);
                    vh7Var.R();
                    arrayList3.add(vh7Var);
                    i15++;
                }
                q57Var.getFileLoader().m(arrayList3);
                boolean z3 = i6;
                long j5 = j;
                k37 k37Var = new k37(q57Var, messages_messages2, z3 ? 1 : 0, j5, arrayList3, i7, i5, z, i4, i8, (byte) 0);
                if (q57Var.getMessagesController().o4.w(j5)) {
                    q57Var.getMessagesStorage().a.b(new rt6(q57Var, arrayList3, k37Var, (byte) 10));
                } else {
                    k37Var.run();
                }
            }
        });
    }

    public final void y() {
        if (getUserConfig().i0 != null) {
            String str = getUserConfig().i0;
            TLRPC.TL_messages_stickerSet r0 = r0(str);
            if (r0 == null) {
                r0 = p0(str);
            }
            if (r0 == null) {
                e0(this.currentAccount).f1(str, false, true);
            }
        }
        if (!this.s0 && System.currentTimeMillis() - getUserConfig().m0 >= 86400000) {
            this.s0 = true;
            ?? tLMethod = new TLMethod();
            tLMethod.stickerset = new TLRPC.TL_inputStickerSetEmojiDefaultTopicIcons();
            getConnectionsManager().sendRequest(tLMethod, new m27(this, (byte) 6));
        }
    }

    public final void y0(long j) {
        TLRPC.User b22;
        if (getUserConfig().Z && dm3.D(j) && (b22 = getMessagesController().b2(Long.valueOf(j))) != null && !b22.bot && !b22.self) {
            getMessagesStorage().a.b(new n37(this, j, (byte) 2));
        }
    }

    public final void y1(TLRPC.TL_attachMenuBots tL_attachMenuBots, long j, int i, boolean z) {
        boolean z2;
        if (tL_attachMenuBots != null && i != 0) {
            this.b = tL_attachMenuBots;
            this.a = j;
        }
        SharedPreferences.Editor edit = getMessagesController().d4.edit();
        this.e = i;
        edit.putInt("menuBotsUpdateDate", i).commit();
        this.d = true;
        if (tL_attachMenuBots != null) {
            if (!z) {
                getMessagesStorage().r1(tL_attachMenuBots.users, null, true, true);
            }
            getMessagesController().q4(tL_attachMenuBots.users, z);
            an.h3(new p27(this, (byte) 0));
            z2 = false;
            for (int i3 = 0; i3 < tL_attachMenuBots.bots.size(); i3++) {
                if (tL_attachMenuBots.bots.get(i3) instanceof TLRPC.TL_attachMenuBot_layer162) {
                    tL_attachMenuBots.bots.get(i3).show_in_attach_menu = true;
                    z2 = true;
                }
            }
        } else {
            z2 = false;
        }
        if (!z) {
            getMessagesStorage().a.b(new zk7(this, tL_attachMenuBots, j, i, (byte) 7));
        } else if (z2 || Math.abs((System.currentTimeMillis() / 1000) - i) >= 3600) {
            I0(false, true, null);
        }
    }

    public final void z() {
        if (!this.A0[1]) {
            if (!this.B0[1] || Math.abs((System.currentTimeMillis() / 1000) - this.u0[1]) >= 3600) {
                O0(true, true);
            }
        }
    }

    public final void z1(TLRPC.TL_help_premiumPromo tL_help_premiumPromo, int i, boolean z) {
        if (tL_help_premiumPromo != null) {
            this.H = tL_help_premiumPromo;
            this.J = i;
            getMessagesController().q4(tL_help_premiumPromo.users, z);
            an.h3(new p27(this, (byte) 3));
        }
        if (!z) {
            if (tL_help_premiumPromo != null) {
                getMessagesStorage().a.b(new pf5(this, tL_help_premiumPromo, i, (byte) 9));
            }
            this.I = false;
        } else if (tL_help_premiumPromo != null && Math.abs((System.currentTimeMillis() / 1000) - i) < 86400) {
            this.I = false;
        } else {
            V0(false);
        }
    }
}
