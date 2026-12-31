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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.WalletEngine2;
public final class cw6 extends jh0 {
    public static final Pattern X1 = Pattern.compile("\\*\\*(.+?)\\*\\*");
    public static final Pattern Y1 = Pattern.compile("__(.+?)__");
    public static final Pattern Z1 = Pattern.compile("\\|\\|(.+?)\\|\\|");
    public static final Pattern a2 = Pattern.compile("~~(.+?)~~");
    public static final String b2 = "org.telegram.messenger.SHORTCUT_SHARE";
    public static volatile cw6[] c2 = new cw6[4];
    public static final Object[] d2 = new Object[4];
    public static Paint e2;
    public static Paint f2;
    public static RectF g2;
    private static Path h2;
    public static final boolean i2;
    public static final ic6 j2;
    public static final Pattern k2;
    public final boolean[] A0;
    public boolean A1;
    public final boolean[] B0;
    public final HashMap B1;
    public TLRPC.Document C0;
    public final bm6 C1;
    public final pq9 D0;
    public final HashMap D1;
    public final ArrayList E0;
    public final bm6 E1;
    public final ArrayList F0;
    public final HashMap F1;
    public boolean G0;
    public final HashSet G1;
    public gkd H;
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
    public final bm6[] L;
    public final boolean[] L0;
    public boolean L1;
    public final bm6 M;
    public final HashSet M0;
    public boolean M1;
    public final bm6 N;
    public boolean N0;
    public boolean N1;
    public final ArrayList O;
    public final HashMap O0;
    public boolean O1;
    public final ArrayList P;
    public int P0;
    public pwb P1;
    public final bm6 Q;
    public int Q0;
    public pwb Q1;
    public final ConcurrentHashMap R;
    public long R0;
    public pwb R1;
    public dpd S;
    public long S0;
    public pwb S1;
    public dpd T;
    public long T0;
    public boolean T1;
    public final HashMap U;
    public p99 U0;
    public final bm6 U1;
    public final bm6 V;
    public int V0;
    public final HashMap V1;
    public final HashSet W;
    public int W0;
    public final LruCache W1;
    public final bm6 X;
    public s8d X0;
    public final Runnable[] Y;
    public iqb Y0;
    public final boolean[] Z;
    public int Z0;
    public long a;
    public final boolean[] a0;
    public final int[] a1;
    public ukb b;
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
    public bm6 g0;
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
    public final bm6 t1;
    public final int[] u0;
    public final bm6 u1;
    public boolean v0;
    public SharedPreferences v1;
    public boolean w;
    public final ArrayList[] w0;
    public final bm6 w1;
    public int x;
    public final bm6[] x0;
    public final bm6 x1;
    public boolean y;
    public final ArrayList[] y0;
    public final bm6 y1;
    public final ArrayList[] z0;
    public final SharedPreferences z1;

    static {
        for (int i = 0; i < 4; i++) {
            d2[i] = new Object();
        }
        i2 = true;
        j2 = new ic6((byte) 9);
        k2 = Pattern.compile("(?<![A-Za-z0-9_+/=:-])(?:-?[0-9]{1,10}:[0-9a-fA-F]{64}|[A-Za-z0-9_+/-]{48})(?![A-Za-z0-9_+/=:-])");
    }

    public cw6(int i) {
        super(i);
        SharedPreferences l;
        String key;
        long longValue;
        SerializedData serializedData;
        boolean z;
        int i3;
        long j;
        this.b = new ukb();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.K = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(0), new ArrayList(), new ArrayList(), new ArrayList()};
        this.L = new bm6[]{new bm6(), new bm6(), new bm6(), new bm6(), new bm6(), new bm6()};
        this.M = new bm6();
        this.N = new bm6();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new bm6();
        this.R = new ConcurrentHashMap(100, 1.0f, 1);
        this.S = null;
        this.T = null;
        this.U = new HashMap();
        this.V = new bm6();
        this.W = new HashSet();
        this.X = new bm6();
        this.Y = new Runnable[7];
        this.Z = new boolean[7];
        this.a0 = new boolean[7];
        this.b0 = new long[7];
        this.c0 = new int[7];
        this.d0 = new HashMap();
        this.e0 = new HashMap();
        this.f0 = new int[7];
        this.g0 = new bm6();
        this.h0 = new HashMap();
        this.i0 = new HashMap();
        this.j0 = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList()};
        this.k0 = new boolean[9];
        this.l0 = new boolean[9];
        this.m0 = new ArrayList();
        this.t0 = new long[2];
        this.u0 = new int[2];
        this.w0 = new ArrayList[]{new ArrayList(), new ArrayList()};
        this.x0 = new bm6[]{new bm6(), new bm6()};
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
        this.t1 = new bm6();
        this.u1 = new bm6();
        this.w1 = new bm6();
        this.x1 = new bm6();
        this.y1 = new bm6();
        this.B1 = new HashMap();
        this.C1 = new bm6();
        this.D1 = new HashMap();
        this.E1 = new bm6();
        this.F1 = new HashMap();
        this.G1 = new HashSet();
        this.H1 = false;
        this.I1 = new ArrayList();
        this.J1 = new ArrayList();
        this.K1 = new ArrayList();
        this.T1 = false;
        this.U1 = new bm6();
        this.V1 = new HashMap();
        this.W1 = new LruCache(25);
        if (this.currentAccount == 0) {
            l = a.b.getSharedPreferences("drafts", 0);
            this.z1 = l;
        } else {
            l = vp1.l(new StringBuilder("drafts"), this.currentAccount, a.b, 0);
            this.z1 = l;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ?> entry : l.getAll().entrySet()) {
            try {
                key = entry.getKey();
                longValue = Utilities.B(key).longValue();
                serializedData = new SerializedData(Utilities.w((String) entry.getValue()));
            } catch (Exception unused) {
            }
            if (!key.startsWith("r_")) {
                z = key.startsWith("rt_");
                if (!z) {
                    svb TLdeserialize = svb.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                    if (TLdeserialize != null) {
                        bm6 bm6Var = (bm6) this.x1.f(longValue);
                        if (bm6Var == null) {
                            bm6Var = new bm6();
                            this.x1.k(longValue, bm6Var);
                        }
                        if (key.startsWith("t_")) {
                            j = Utilities.B(key.substring(key.lastIndexOf(95) + 1)).longValue();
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
            fac TLdeserialize2 = fac.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            if (TLdeserialize2 != null) {
                kvd.b(TLdeserialize2, serializedData, getUserConfig().n);
                bm6 bm6Var2 = (bm6) this.y1.f(longValue);
                if (bm6Var2 == null) {
                    bm6Var2 = new bm6();
                    this.y1.k(longValue, bm6Var2);
                }
                if (z) {
                    i3 = Utilities.A(key.substring(key.lastIndexOf(95) + 1)).intValue();
                } else {
                    i3 = 0;
                }
                bm6Var2.k(i3, TLdeserialize2);
                if (TLdeserialize2.reply_to != null) {
                    arrayList.add(TLdeserialize2);
                }
            }
            serializedData.cleanup();
        }
        if (!arrayList.isEmpty()) {
            getMessagesStorage().a.b(new ru6(this, arrayList, (byte) 1));
        }
        f1("tg_placeholders_android", false, true);
        SharedPreferences l2 = vp1.l(new StringBuilder("emojithemes_config_"), this.currentAccount, a.b, 0);
        int i4 = l2.getInt("count", 0);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new ve2(e14.b(this.currentAccount)));
        for (int i5 = 0; i5 < i4; i5++) {
            SerializedData serializedData2 = new SerializedData(Utilities.w(l2.getString("theme_" + i5, "")));
            try {
                e14 c = e14.c(this.currentAccount, c1d.a(serializedData2, serializedData2.readInt32(true), true));
                if (c.f.size() >= 4) {
                    arrayList2.add(new ve2(c));
                }
                gf2.s.b(new kv4((Object) this, (Object) arrayList2, false, (byte) 9));
            } catch (Throwable th) {
                qe4.g(th, true);
            }
        }
        Y0(false);
        J0(false);
        J0(true);
        this.D0 = new pq9(this.currentAccount);
        this.e = getMessagesController().d4.getInt("menuBotsUpdateDate", 0);
    }

    public static boolean B(int r5, java.util.ArrayList r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw6.B(int, java.util.ArrayList, boolean):boolean");
    }

    public static boolean B0(kzb kzbVar) {
        if (kzbVar != null) {
            if (kzbVar.tone != null || !TextUtils.isEmpty(kzbVar.to_lang) || kzbVar.emojify) {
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
            String n = zo6.n(j, str);
            List l = bna.l(a.b, 4);
            for (int i3 = 0; i3 < l.size(); i3++) {
                if (((wma) l.get(i3)).b.equals(n)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharacterStyle M(CharacterStyle characterStyle, qte qteVar, qte qteVar2, boolean z) {
        qte qteVar3 = new qte(qteVar);
        if (qteVar2 != null) {
            if (z) {
                qteVar3.c(qteVar2);
            } else {
                qteVar3.a = qteVar2.a;
                qteVar3.d = qteVar2.d;
            }
        }
        if (characterStyle instanceof rte) {
            return new rte(qteVar3, 0);
        }
        if (characterStyle instanceof gff) {
            return new gff(((gff) characterStyle).getURL(), qteVar3);
        }
        return null;
    }

    public static boolean N(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.size() != arrayList2.size()) {
            return false;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            fec fecVar = (fec) arrayList.get(i);
            fec fecVar2 = (fec) arrayList2.get(i);
            if (fecVar.getClass() != fecVar2.getClass() || fecVar.offset != fecVar2.offset || fecVar.length != fecVar2.length || !TextUtils.equals(fecVar.url, fecVar2.url) || !TextUtils.equals(fecVar.language, fecVar2.language) || (((fecVar instanceof gec) && ((gec) fecVar).user_id != ((gec) fecVar2).user_id) || (((fecVar instanceof wec) && ((wec) fecVar).user_id != ((wec) fecVar2).user_id) || ((fecVar instanceof nec) && ((nec) fecVar).document_id != ((nec) fecVar2).document_id)))) {
                return false;
            }
        }
        return true;
    }

    public static void P1(ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            fac facVar = (fac) arrayList.get(i);
            if (facVar == null || (facVar instanceof uhc) || (facVar.action instanceof bcc)) {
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
                SerializedData serializedData = new SerializedData(Utilities.w(sharedPreferences.getString("object_" + i3, "")));
                try {
                    arrayList.add(qqc.a(serializedData, serializedData.readInt32(true), true));
                } catch (Throwable th) {
                    qe4.g(th, true);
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
        pn[] pnVarArr;
        pn pnVar;
        if (arrayList != null) {
            Spannable spannable = (Spannable) charSequence;
            for (pn pnVar2 : (pn[]) spannable.getSpans(0, spannable.length(), pn.class)) {
                if (pnVar2 != null) {
                    spannable.removeSpan(pnVar2);
                }
            }
            for (int i = 0; i < arrayList.size(); i++) {
                fec fecVar = (fec) arrayList.get(i);
                if (fecVar instanceof nec) {
                    nec necVar = (nec) fecVar;
                    int i3 = fecVar.offset;
                    int i4 = fecVar.length + i3;
                    if (i3 < i4 && i4 <= spannable.length()) {
                        if (necVar.document != null) {
                            pnVar = new pn(necVar.document, fontMetricsInt);
                        } else {
                            pnVar = new pn(necVar.document_id, fontMetricsInt);
                        }
                        spannable.setSpan(pnVar, i3, i4, 33);
                    }
                }
            }
        }
    }

    public static a7c c0(rzc rzcVar) {
        if (rzcVar != null) {
            ?? tLObject = new TLObject();
            tLObject.id = rzcVar.id;
            tLObject.access_hash = rzcVar.access_hash;
            return tLObject;
        }
        return null;
    }

    public static r6c d0(TLRPC.Document document, String str) {
        ?? tLObject = new TLObject();
        d1c d1cVar = new d1c((byte) 0);
        tLObject.document = d1cVar;
        d1cVar.id = document.id;
        d1cVar.access_hash = document.access_hash;
        d1cVar.file_reference = document.file_reference;
        tLObject.emoji = str;
        return tLObject;
    }

    public static void e(int i, int i3, int i4, ArrayList arrayList) {
        if ((i & 256) != 0) {
            ?? tLObject = new TLObject();
            tLObject.offset = i3;
            tLObject.length = i4 - i3;
            arrayList.add(tLObject);
        }
        if ((i & 1) != 0) {
            ?? tLObject2 = new TLObject();
            tLObject2.offset = i3;
            tLObject2.length = i4 - i3;
            arrayList.add(tLObject2);
        }
        if ((i & 2) != 0) {
            ?? tLObject3 = new TLObject();
            tLObject3.offset = i3;
            tLObject3.length = i4 - i3;
            arrayList.add(tLObject3);
        }
        if ((i & 4) != 0) {
            ?? tLObject4 = new TLObject();
            tLObject4.offset = i3;
            tLObject4.length = i4 - i3;
            arrayList.add(tLObject4);
        }
        if ((i & 8) != 0) {
            ?? tLObject5 = new TLObject();
            tLObject5.offset = i3;
            tLObject5.length = i4 - i3;
            arrayList.add(tLObject5);
        }
        if ((i & 16) != 0) {
            ?? tLObject6 = new TLObject();
            tLObject6.offset = i3;
            tLObject6.length = i4 - i3;
            arrayList.add(tLObject6);
        }
    }

    public static cw6 e0(int i) {
        cw6 cw6Var;
        cw6 cw6Var2 = c2[i];
        if (cw6Var2 == null) {
            synchronized (d2) {
                cw6Var = c2[i];
                if (cw6Var == null) {
                    cw6[] cw6VarArr = c2;
                    cw6 cw6Var3 = new cw6(i);
                    cw6VarArr[i] = cw6Var3;
                    cw6Var = cw6Var3;
                }
            }
            return cw6Var;
        }
        return cw6Var2;
    }

    public static void f(defpackage.rte r16, int r17, int r18, android.text.Spannable r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw6.f(rte, int, int, android.text.Spannable, boolean):void");
    }

    public static void g(z77 z77Var, Spannable spannable) {
        j(z77Var.k.entities, z77Var.v, spannable, -1);
    }

    public static void h(svb svbVar, SpannableString spannableString) {
        j(svbVar.entities, svbVar.message, spannableString, 264);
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

    public static void i(ArrayList arrayList, CharSequence charSequence, Spannable spannable) {
        j(arrayList, charSequence, spannable, -1);
    }

    public static int i0(fac facVar) {
        if (facVar == null) {
            return -1;
        }
        mfc s1 = z77.s1(facVar);
        if (s1 instanceof hgc) {
            return 8;
        }
        if (s1 instanceof fgc) {
            return 0;
        }
        if (s1 instanceof rfc) {
            TLRPC.Document document = s1.document;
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
                jvb jvbVar = document.attributes.get(i);
                if (jvbVar instanceof qvb) {
                    z = jvbVar.round_message;
                    z3 = !z;
                    z2 = z;
                } else if (jvbVar instanceof kvb) {
                    z4 = true;
                } else if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                    z = jvbVar.voice;
                    z6 = !z;
                } else if (jvbVar instanceof pvb) {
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
        if (!facVar.entities.isEmpty()) {
            for (int i3 = 0; i3 < facVar.entities.size(); i3++) {
                fec fecVar = facVar.entities.get(i3);
                if ((fecVar instanceof ffc) || (fecVar instanceof bfc) || (fecVar instanceof rec)) {
                    return 3;
                }
            }
        }
        return -1;
    }

    public static void j(ArrayList arrayList, CharSequence charSequence, Spannable spannable, int i) {
        int i3;
        ArrayList arrayList2;
        ArrayList v0;
        int i4;
        int i5;
        int i6;
        int i7;
        for (rte rteVar : (rte[]) spannable.getSpans(0, spannable.length(), rte.class)) {
            spannable.removeSpan(rteVar);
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
                    fec fecVar = (fec) arrayList.get(i10);
                    if (fecVar != null) {
                        arrayList3.add(fecVar);
                    }
                }
                Collections.sort(arrayList3, new ic6((byte) 14));
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList3.size();
                int i11 = 0;
                int i12 = 0;
                loop3: while (true) {
                    if (i11 < size2) {
                        fec fecVar2 = (fec) arrayList3.get(i11);
                        if (fecVar2.length > 0 && (i6 = fecVar2.offset) >= 0 && i6 < charSequence.length() && !(fecVar2 instanceof nec)) {
                            ?? obj = new Object();
                            int i13 = fecVar2.offset;
                            obj.b = i13;
                            obj.c = Math.min(fecVar2.length, charSequence.length() - obj.b) + i13;
                            if (fecVar2 instanceof zec) {
                                i7 = 256;
                                obj.a = 256;
                            } else if (fecVar2 instanceof afc) {
                                i7 = 8;
                                obj.a = 8;
                            } else if (fecVar2 instanceof dfc) {
                                i7 = 16;
                                obj.a = 16;
                            } else if (fecVar2 instanceof jec) {
                                obj.a = i8;
                                i7 = i8;
                            } else if (fecVar2 instanceof uec) {
                                i7 = 2;
                                obj.a = 2;
                            } else if (!(fecVar2 instanceof mec) && !(fecVar2 instanceof yec)) {
                                if (fecVar2 instanceof wec) {
                                    obj.a = 64;
                                    obj.d = fecVar2;
                                } else if (fecVar2 instanceof gec) {
                                    obj.a = 64;
                                    obj.d = fecVar2;
                                } else {
                                    i7 = 128;
                                    obj.a = 128;
                                    obj.d = fecVar2;
                                }
                                i7 = 64;
                            } else {
                                i7 = 4;
                                obj.a = 4;
                            }
                            if (fecVar2 instanceof bfc) {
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
                                    qte qteVar = (qte) arrayList4.get(i14);
                                    int i15 = obj.b;
                                    i3 = i8;
                                    int i16 = qteVar.b;
                                    if (i15 > i16) {
                                        int i17 = qteVar.c;
                                        if (i15 >= i17) {
                                            continue;
                                        } else if (obj.c < i17) {
                                            if (arrayList4.size() > 98) {
                                                break loop3;
                                            }
                                            qte qteVar2 = new qte(obj);
                                            qteVar2.c(qteVar);
                                            arrayList4.add(i14 + 1, qteVar2);
                                            qte qteVar3 = new qte(qteVar);
                                            qteVar3.b = obj.c;
                                            i14 += 2;
                                            arrayList4.add(i14, qteVar3);
                                            size3 += 2;
                                            int i18 = obj.b;
                                            obj.b = qteVar.c;
                                            qteVar.c = i18;
                                        } else if (arrayList4.size() >= i9) {
                                            break loop3;
                                        } else {
                                            qte qteVar4 = new qte(obj);
                                            qteVar4.c(qteVar);
                                            qteVar4.c = qteVar.c;
                                            i14++;
                                            arrayList4.add(i14, qteVar4);
                                            size3++;
                                            int i182 = obj.b;
                                            obj.b = qteVar.c;
                                            qteVar.c = i182;
                                        }
                                        i14++;
                                        i8 = i3;
                                        i9 = 100;
                                    } else {
                                        int i19 = obj.c;
                                        if (i16 >= i19) {
                                            continue;
                                        } else {
                                            int i20 = qteVar.c;
                                            if (i19 == i20) {
                                                qteVar.c(obj);
                                            } else if (i19 < i20) {
                                                if (arrayList4.size() >= 100) {
                                                    break loop3;
                                                }
                                                qte qteVar5 = new qte(qteVar);
                                                qteVar5.c(obj);
                                                qteVar5.c = obj.c;
                                                i14++;
                                                arrayList4.add(i14, qteVar5);
                                                size3++;
                                                qteVar.b = obj.c;
                                            } else if (arrayList4.size() >= 100) {
                                                break loop3;
                                            } else {
                                                qte qteVar6 = new qte(obj);
                                                qteVar6.b = qteVar.c;
                                                i14++;
                                                arrayList4.add(i14, qteVar6);
                                                size3++;
                                                qteVar.c(obj);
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
                            qte qteVar7 = (qte) arrayList4.get(i21);
                            int i22 = qteVar7.b;
                            if (i22 >= 0 && i22 < (i4 = qteVar7.c) && i4 <= charSequence.length()) {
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
            qte qteVar8 = (qte) v0.get(i23);
            f(new rte(qteVar8, 0), qteVar8.b, qteVar8.c, spannable, i3);
        }
    }

    public static boolean k(kzb kzbVar, kzb kzbVar2) {
        if (!B0(kzbVar) && !B0(kzbVar2)) {
            if (kzbVar.emojify != kzbVar2.emojify || !TextUtils.equals(kzbVar.to_lang, kzbVar2.to_lang) || !kbi.a(kzbVar.tone, kzbVar2.tone)) {
                return false;
            }
            return true;
        } else if (B0(kzbVar) != B0(kzbVar2)) {
            return false;
        } else {
            return true;
        }
    }

    public static okb m0(mkb mkbVar) {
        ArrayList<okb> arrayList = mkbVar.icons;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            okb okbVar = arrayList.get(i);
            i++;
            okb okbVar2 = okbVar;
            if (okbVar2.name.equals("default_static")) {
                return okbVar2;
            }
        }
        return null;
    }

    public static CharSequence m1(CharSequence charSequence, Pattern pattern, ArrayList arrayList, qx4 qx4Var) {
        boolean z;
        fec fecVar;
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
                fecVar = null;
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    fec fecVar2 = (fec) arrayList.get(i4);
                    if (!(fecVar2 instanceof yec) && !(fecVar2 instanceof mec)) {
                        if ((fecVar2 instanceof ffc) || (fecVar2 instanceof cfc)) {
                            int i5 = fecVar2.offset + fecVar2.length;
                            if (!pm.D1(matcher.start() - i3, matcher.start(1) - i3, fecVar2.offset, i5)) {
                                if (!pm.D1(matcher.end(1) - i3, matcher.end() - i3, fecVar2.offset, i5)) {
                                    continue;
                                } else if ((fecVar2 instanceof ffc) && i5 == matcher.end() - i3 && matcher.end(1) - i3 > fecVar2.offset) {
                                    fecVar = fecVar2;
                                }
                            }
                            z = false;
                            break;
                        }
                    } else {
                        int i6 = fecVar2.offset;
                        if (pm.D1(matcher.start() - i3, matcher.end() - i3, i6, fecVar2.length + i6)) {
                            z = false;
                            break;
                        }
                    }
                }
            } else {
                fecVar = null;
            }
            if (z) {
                str = ((Object) str.subSequence(0, matcher.start() - i3)) + group + ((Object) str.subSequence(matcher.end() - i3, str.length()));
                fec fecVar3 = (fec) qx4Var.k(null);
                fecVar3.offset = matcher.start() - i3;
                int length = group.length();
                fecVar3.length = length;
                int i7 = fecVar3.offset;
                int i8 = length + i7;
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    fec fecVar4 = (fec) arrayList.get(i9);
                    int i10 = fecVar4.offset;
                    if (i10 > i8) {
                        fecVar4.offset = i10 - 4;
                    } else if (i10 > i7) {
                        fecVar4.offset = i10 - 2;
                    }
                }
                if (fecVar != null) {
                    fecVar.length -= matcher.end() - matcher.end(1);
                    String substring = matcher.group().substring(matcher.end(1) - matcher.start());
                    String str2 = fecVar.url;
                    if (str2 != null && str2.endsWith(substring)) {
                        String str3 = fecVar.url;
                        fecVar.url = str3.substring(0, str3.length() - substring.length());
                    }
                }
                arrayList.add(fecVar3);
                i3 += (matcher.end() - matcher.start()) - group.length();
                i = matcher.end();
            } else {
                i = matcher.start() + 1;
            }
        }
        return str;
    }

    public static void p1(ImageReceiver imageReceiver, tq5 tq5Var, String str) {
        if (!a3i.e(8200)) {
            return;
        }
        imageReceiver.y1 = "preload";
        imageReceiver.R(0);
        imageReceiver.b0(tq5Var, str, null, null, 0, 11);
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
            jvb jvbVar = document.attributes.get(i);
            if ((jvbVar instanceof pvb) || (jvbVar instanceof lvb)) {
                q6c q6cVar = jvbVar.stickerset;
                if (!(q6cVar instanceof a7c)) {
                    return -1L;
                }
                return q6cVar.id;
            }
        }
        return -1L;
    }

    public static long t(ArrayList arrayList) {
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null) {
                rzc rzcVar = ((dpd) arrayList.get(i)).set;
                if (!rzcVar.archived) {
                    j = s(j, rzcVar.hash);
                }
            }
        }
        return j;
    }

    public static boolean u(fac facVar) {
        boolean z = facVar instanceof TLRPC.TL_message_secret;
        if (z && (((z77.s1(facVar) instanceof fgc) || z77.Z4(facVar) || z77.H3(facVar)) && z77.s1(facVar).ttl_seconds != 0 && z77.s1(facVar).ttl_seconds <= 60)) {
            return false;
        }
        if ((!z && (facVar instanceof thc) && (((z77.s1(facVar) instanceof fgc) || (z77.s1(facVar) instanceof rfc)) && z77.s1(facVar).ttl_seconds != 0)) || i0(facVar) == -1) {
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
                fec fecVar = (fec) arrayList.get(i6);
                if (fecVar != null) {
                    arrayList3.add(fecVar);
                }
            }
            Collections.sort(arrayList3, new ic6((byte) 13));
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int[] iArr = new int[arrayList3.size() << 1];
            int size2 = arrayList3.size();
            int i7 = 0;
            for (int i8 = 0; i8 < size2; i8++) {
                fec fecVar2 = (fec) arrayList3.get(i8);
                if (fecVar2.length > 0 && (i3 = fecVar2.offset) >= 0 && i3 < charSequence.length()) {
                    int i9 = fecVar2.offset;
                    int min = Math.min(fecVar2.length, charSequence.length() - i9) + i9;
                    if (!(fecVar2 instanceof nec)) {
                        ?? obj = new Object();
                        obj.b = i9;
                        obj.c = min;
                        if (fecVar2 instanceof zec) {
                            i4 = 256;
                            obj.a = 256;
                        } else if (fecVar2 instanceof afc) {
                            i4 = 8;
                            obj.a = 8;
                        } else if (fecVar2 instanceof dfc) {
                            i4 = 16;
                            obj.a = 16;
                        } else if (fecVar2 instanceof jec) {
                            obj.a = 1;
                            i4 = 1;
                        } else if (fecVar2 instanceof uec) {
                            i4 = 2;
                            obj.a = 2;
                        } else if (!(fecVar2 instanceof mec) && !(fecVar2 instanceof yec)) {
                            if (fecVar2 instanceof wec) {
                                obj.a = 64;
                                obj.d = fecVar2;
                            } else if (fecVar2 instanceof gec) {
                                obj.a = 64;
                                obj.d = fecVar2;
                            } else {
                                i4 = 128;
                                obj.a = 128;
                                obj.d = fecVar2;
                            }
                            i4 = 64;
                        } else {
                            i4 = 4;
                            obj.a = 4;
                        }
                        if (fecVar2 instanceof bfc) {
                            i4 |= 1024;
                            obj.a = i4;
                        }
                        obj.a = i4 & i;
                        arrayList4.add(obj);
                        int i10 = i7 + 1;
                        iArr[i7] = i9;
                        i7 += 2;
                        iArr[i10] = min;
                    }
                }
            }
            if (i7 != 0) {
                Arrays.sort(iArr, 0, i7);
                int i11 = 0;
                loop2: while (i11 < i7) {
                    int i12 = iArr[i11];
                    while (i11 < i7) {
                        int i13 = iArr[i11];
                        if (i13 == i12) {
                            i11++;
                        } else {
                            int size3 = arrayList4.size();
                            qte qteVar = null;
                            int i14 = Integer.MIN_VALUE;
                            int i15 = i5;
                            while (i15 < size3) {
                                qte qteVar2 = (qte) arrayList4.get(i15);
                                if (qteVar2.b <= i12) {
                                    qteVar = qteVar;
                                    if (qteVar2.c >= i13) {
                                        if (qteVar == null) {
                                            ?? obj2 = new Object();
                                            obj2.b = i12;
                                            obj2.c = i13;
                                            qteVar = obj2;
                                        }
                                        qteVar.a |= qteVar2.a;
                                        fec fecVar3 = qteVar2.d;
                                        if (fecVar3 != null && (qteVar.d == null || qteVar2.b > i14)) {
                                            qteVar.d = fecVar3;
                                            i14 = qteVar2.b;
                                        }
                                    }
                                }
                                i15++;
                                qteVar = qteVar;
                            }
                            if (qteVar != null) {
                                if (!arrayList2.isEmpty()) {
                                    qte qteVar3 = (qte) c50.g(1, arrayList2);
                                    if (qteVar3.c == qteVar.b && qteVar3.a == qteVar.a && qteVar3.d == qteVar.d) {
                                        qteVar3.c = qteVar.c;
                                    }
                                }
                                if (arrayList2.size() >= 1000) {
                                    arrayList2.clear();
                                    return arrayList2;
                                }
                                arrayList2.add(qteVar);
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

    public static boolean w(mkb mkbVar, TLObject tLObject) {
        s8d s8dVar;
        iqb iqbVar = null;
        if (tLObject instanceof s8d) {
            s8dVar = (s8d) tLObject;
        } else {
            s8dVar = null;
        }
        if (tLObject instanceof iqb) {
            iqbVar = (iqb) tLObject;
        }
        ArrayList<wkb> arrayList = mkbVar.peer_types;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            wkb wkbVar = arrayList.get(i);
            i++;
            wkb wkbVar2 = wkbVar;
            if (wkbVar2 != wkb.attachMenuPeerTypeSameBotPM || s8dVar == null || !s8dVar.bot || s8dVar.id != mkbVar.bot_id) {
                if (wkbVar2 != wkb.attachMenuPeerTypeBotPM || s8dVar == null || !s8dVar.bot || s8dVar.id == mkbVar.bot_id) {
                    if (wkbVar2 != wkb.attachMenuPeerTypePM || s8dVar == null || s8dVar.bot) {
                        if (wkbVar2 != wkb.attachMenuPeerTypeChat || iqbVar == null || gd2.V(iqbVar)) {
                            if (wkbVar2 == wkb.attachMenuPeerTypeBroadcast && iqbVar != null && gd2.V(iqbVar)) {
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

    public static String z0(q6c q6cVar) {
        if (q6cVar instanceof a7c) {
            return "id" + q6cVar.id + "access_hash" + q6cVar.access_hash;
        } else if (q6cVar instanceof c7c) {
            return "short" + q6cVar.short_name;
        } else if (q6cVar instanceof z6c) {
            return "empty";
        } else {
            if (q6cVar instanceof s6c) {
                return "animatedEmoji";
            }
            if (q6cVar instanceof y6c) {
                return "emojiGenericAnimations";
            }
            if (q6cVar instanceof v6c) {
                return "emojiChannelDefaultStatuses";
            }
            if (q6cVar instanceof t6c) {
                return "dice" + ((t6c) q6cVar).emoticon;
            } else if (q6cVar instanceof b7c) {
                return "premiumGifts";
            } else {
                if (q6cVar instanceof x6c) {
                    return "defaultTopicIcons";
                }
                if (q6cVar instanceof w6c) {
                    return "emojiDefaultStatuses";
                }
                if (q6cVar instanceof d7c) {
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

    public final void A0(long r20, int r22, defpackage.fv0 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw6.A0(long, int, fv0):void");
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
                ((blb) arrayList3.get(i4)).positionInList = i4;
                hashMap.put(((blb) arrayList3.get(i4)).reaction, (blb) arrayList3.get(i4));
                if (!((blb) arrayList3.get(i4)).inactive) {
                    arrayList4.add((blb) arrayList3.get(i4));
                }
            }
            this.f = i;
        }
        this.x = i3;
        if (arrayList != null) {
            pm.h3(new rv6(this, (byte) 6));
        }
        this.w = false;
        if (!z) {
            if (arrayList != null) {
                arrayList2 = new ArrayList(arrayList);
            } else {
                arrayList2 = null;
            }
            getMessagesStorage().a.b(new mt6(this, arrayList2, i, i3, (byte) 1));
            return;
        }
        System.currentTimeMillis();
        W0(false, Integer.valueOf(i));
    }

    public final void B1(int i, ArrayList arrayList, boolean z, int i3, final boolean z2) {
        final cw6 cw6Var;
        final int i4;
        final ArrayList arrayList2;
        final boolean z3;
        final int i5;
        if (arrayList != null) {
            cw6Var = this;
            i4 = i;
            arrayList2 = arrayList;
            z3 = z;
            i5 = i3;
            getMessagesStorage().a.b(new Runnable() {
                @Override
                public final void run() {
                    int i6;
                    int i7;
                    cw6 cw6Var2 = cw6.this;
                    ArrayList arrayList3 = arrayList2;
                    try {
                        SQLiteDatabase sQLiteDatabase = cw6Var2.getMessagesStorage().b;
                        boolean z4 = z3;
                        byte b = i4;
                        if (z4) {
                            i6 = cw6Var2.getMessagesController().d3;
                        } else if (b != 3 && b != 7) {
                            if (b == 2) {
                                i6 = cw6Var2.getMessagesController().c3;
                            } else {
                                i6 = cw6Var2.getMessagesController().b3;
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
                        qe4.g(e, true);
                    }
                }
            });
        } else {
            cw6Var = this;
            i4 = i;
            arrayList2 = arrayList;
            z3 = z;
            i5 = i3;
        }
        if (i5 == 0) {
            pm.h3(new vv6(cw6Var, z3, i4, arrayList2));
        }
    }

    public final void C() {
        if (getUserConfig().f0 != null) {
            String str = getUserConfig().f0;
            dpd r0 = r0(str);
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
            tLMethod.stickerset = new TLObject();
            getConnectionsManager().sendRequest(tLMethod, new ys6(this, (byte) 5));
        }
    }

    public final void C1(int i, ArrayList arrayList, boolean z, int i3, long j, Runnable runnable) {
        pm.h3(new w03(this, i, (byte) 24));
        Utilities.d.b(new it6(this, z, arrayList, i3, j, i, runnable));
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

    public final void D1(long j, long j3, svb svbVar) {
        kzb kzbVar;
        if (svbVar != null && (kzbVar = svbVar.ai_style) != null) {
            H1(j, kzbVar);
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

    public final void E1(e eVar, boolean z, int i, fpd fpdVar) {
        e eVar2;
        int size = fpdVar.sets.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.N.l(fpdVar.sets.get(i3).set.id);
        }
        G0(i, false);
        getNotificationCenter().k(ws7.a1, fpdVar.sets);
        if (eVar != null && eVar.getParentActivity() != null) {
            Activity parentActivity = eVar.getParentActivity();
            if (z) {
                eVar2 = eVar;
            } else {
                eVar2 = null;
            }
            ArrayList<szc> arrayList = fpdVar.sets;
            ?? alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            szc szcVar = arrayList.get(0);
            boolean z2 = szcVar.set.masks;
            bf bfVar = alertDialog$Builder.a;
            if (z2) {
                alertDialog$Builder.d = true;
                bfVar.V = rf6.M0(2131754084, null);
            } else {
                alertDialog$Builder.d = false;
                bfVar.V = rf6.M0(2131754079, null);
            }
            alertDialog$Builder.c = new ArrayList(arrayList);
            alertDialog$Builder.e = eVar2;
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(parentActivity);
            bwe.X(textView, ave.A6, null);
            textView.setGravity(g2i.y());
            textView.setTextSize(1, 16.0f);
            textView.setPadding(pm.M(23.0f), pm.M(10.0f), pm.M(23.0f), 0);
            if (szcVar.set.masks) {
                textView.setText(rf6.M0(2131754085, null));
            } else {
                textView.setText(rf6.M0(2131754080, null));
            }
            linearLayout.addView(textView, g2i.o(-2, -2));
            rb9 rb9Var = new rb9(parentActivity, null);
            bfVar.getContext();
            rb9Var.setLayoutManager(new l86(1, false));
            rb9Var.setAdapter(new qma(alertDialog$Builder, parentActivity, (byte) 1));
            rb9Var.setVerticalScrollBarEnabled(false);
            rb9Var.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
            rb9Var.setGlowColor(-657673);
            linearLayout.addView(rb9Var, g2i.k(0.0f, 10.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(rf6.M0(2131751964, null), new qba((byte) 23));
            if (eVar2 != null) {
                alertDialog$Builder.j(rf6.M0(2131745018, null), new uv9(alertDialog$Builder, (byte) 27));
            }
            eVar.showDialog(bfVar);
        }
    }

    public final void F() {
        if (getUserConfig().g0 != null) {
            String str = getUserConfig().g0;
            dpd r0 = r0(str);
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
            tLMethod.stickerset = new TLObject();
            getConnectionsManager().sendRequest(tLMethod, new ys6(this, (byte) 9));
        }
    }

    public final void F0(java.util.ArrayList r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw6.F0(java.util.ArrayList, boolean):void");
    }

    public final void F1(long j, long j3, xv6 xv6Var) {
        SharedPreferences l = vp1.l(new StringBuilder("2voicedrafts_"), this.currentAccount, a.b, 0);
        long hash = Objects.hash(Long.valueOf(j), Long.valueOf(j3));
        String str = hash + "";
        if (xv6Var == null) {
            l.edit().remove(str).apply();
            this.U1.l(hash);
            return;
        }
        l.edit().putString(str, xv6Var.toString()).apply();
        this.U1.k(hash, xv6Var);
    }

    public final void G(long j, long j3, boolean z) {
        svb svbVar;
        bm6 bm6Var = this.x1;
        bm6 bm6Var2 = (bm6) bm6Var.f(j);
        if (bm6Var2 != null) {
            svbVar = (svb) bm6Var2.f(j3);
        } else {
            svbVar = null;
        }
        if (svbVar != null) {
            if (!z) {
                bm6 bm6Var3 = (bm6) bm6Var.f(j);
                if (bm6Var3 != null) {
                    bm6Var3.l(j3);
                    if (bm6Var3.m() == 0) {
                        bm6Var.l(j);
                    }
                }
                bm6 bm6Var4 = this.y1;
                bm6 bm6Var5 = (bm6) bm6Var4.f(j);
                if (bm6Var5 != null) {
                    bm6Var5.l(j3);
                    if (bm6Var5.m() == 0) {
                        bm6Var4.l(j);
                    }
                }
                int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                SharedPreferences sharedPreferences = this.z1;
                if (i == 0) {
                    sharedPreferences.edit().remove(String.valueOf(j)).remove("r_" + j).commit();
                    getMessagesController().m5(null);
                    getNotificationCenter().k(ws7.r, new Object[0]);
                    return;
                }
                SharedPreferences.Editor edit = sharedPreferences.edit();
                StringBuilder o = qp8.o(j, "t_", "_");
                o.append(j3);
                SharedPreferences.Editor remove = edit.remove(o.toString());
                StringBuilder o2 = qp8.o(j, "rt_", "_");
                o2.append(j3);
                remove.remove(o2.toString()).commit();
                return;
            }
            l5c l5cVar = svbVar.reply_to;
            if (l5cVar != null) {
                if (l5cVar.reply_to_msg_id != 0) {
                    l5cVar.reply_to_msg_id = 0;
                } else {
                    return;
                }
            }
            svbVar.flags &= -2;
            W1(j, j3, svbVar.message, svbVar.entities, null, null, null, 0L, svbVar.no_webpage, true, null);
        }
    }

    public final void G0(int i, boolean z) {
        boolean z2;
        boolean z3 = true;
        if (z) {
            int i3 = gg7.w1(this.currentAccount).c4.getInt("archivedStickersCount" + i, -1);
            if (i3 == -1) {
                G0(i, false);
                return;
            }
            this.f0[i] = i3;
            getNotificationCenter().k(ws7.b1, Integer.valueOf(i));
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
        getConnectionsManager().sendRequest(tLMethod, new f22(this, i, (byte) 2));
    }

    public final void G1(swb swbVar) {
        ArrayList<rwb>[] arrayListArr = this.I0;
        if (arrayListArr[0] != null) {
            long j = swbVar.document_id;
            int i = 0;
            while (i < arrayListArr[0].size()) {
                if ((arrayListArr[0].get(i) instanceof swb) && ((swb) arrayListArr[0].get(i)).document_id == j) {
                    arrayListArr[0].remove(i);
                    i--;
                }
                i++;
            }
            arrayListArr[0].add(0, swbVar);
            while (arrayListArr[0].size() > 50) {
                of4.w(1, arrayListArr[0]);
            }
            fed fedVar = new fed();
            fedVar.hash = this.H0[0];
            fedVar.statuses = arrayListArr[0];
            getMessagesStorage().a.b(new he4(this, 0, fedVar, (byte) 7));
        }
    }

    public final void H(boolean z) {
        this.x1.b();
        this.y1.b();
        this.w1.b();
        this.z1.edit().clear().commit();
        if (z) {
            getMessagesController().m5(null);
            getNotificationCenter().k(ws7.r, new Object[0]);
        }
    }

    public final void H0() {
        I0(false, true, null);
    }

    public final void H1(long j, kzb kzbVar) {
        l();
        if (B0(kzbVar)) {
            kzbVar = null;
        }
        bm6 bm6Var = this.u1;
        if (k((kzb) bm6Var.f(j), kzbVar)) {
            return;
        }
        SharedPreferences.Editor edit = l().edit();
        if (kzbVar == null) {
            bm6Var.l(j);
            edit.remove(String.valueOf(j));
        } else {
            bm6Var.k(j, kzbVar);
            try {
                SerializedData serializedData = new SerializedData(kzbVar.getObjectSize());
                kzbVar.serializeToStream(serializedData);
                edit.putString(String.valueOf(j), Utilities.f(serializedData.toByteArray()));
                serializedData.cleanup();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        edit.apply();
        getNotificationCenter().k(ws7.d6, Long.valueOf(j));
    }

    public final void I() {
        this.m1.clear();
        this.n1.clear();
        this.o1.clear();
        this.p1.clear();
        getNotificationCenter().k(ws7.U0, new Object[0]);
        getNotificationCenter().k(ws7.V0, new Object[0]);
        getNotificationCenter().k(ws7.W0, new Object[0]);
        getNotificationCenter().k(ws7.X0, new Object[0]);
        getMessagesStorage().a.b(new rv6(this, (byte) 17));
        p();
    }

    public final void I0(boolean z, boolean z2, t05 t05Var) {
        long j;
        this.c = true;
        if (z) {
            getMessagesStorage().a.b(new rv6(this, (byte) 16));
            return;
        }
        ?? tLMethod = new TLMethod();
        if (z2) {
            j = 0;
        } else {
            j = this.a;
        }
        tLMethod.hash = j;
        getConnectionsManager().sendRequest(tLMethod, new sy3(this, t05Var, (byte) 28));
    }

    public final void I1(long j, qlb qlbVar) {
        if (qlbVar == null) {
            return;
        }
        this.B1.put(qlbVar.user_id + "_" + j, qlbVar);
        getMessagesStorage().a.b(new ag6(this, qlbVar, j, (byte) 1));
    }

    public final boolean J(long j) {
        for (int i = 0; i < this.m1.size(); i++) {
            if (nth.n(((v1d) this.m1.get(i)).peer) == j) {
                return true;
            }
        }
        return false;
    }

    public final void J0(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw6.J0(boolean):void");
    }

    public final void J1(vi7 vi7Var, fac facVar) {
        SQLiteCursor queryFinalized;
        SQLitePreparedStatement executeFast;
        if (vi7Var != null) {
            try {
                int i = 0;
                if (vi7Var.b != 0) {
                    SQLiteDatabase sQLiteDatabase = getMessagesStorage().b;
                    Locale locale = Locale.US;
                    long j = vi7Var.a;
                    long j3 = vi7Var.b;
                    queryFinalized = sQLiteDatabase.queryFinalized("SELECT mid FROM bot_keyboard_topics WHERE uid = " + j + " AND tid = " + j3, new Object[0]);
                } else {
                    SQLiteDatabase sQLiteDatabase2 = getMessagesStorage().b;
                    Locale locale2 = Locale.US;
                    long j4 = vi7Var.a;
                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT mid FROM bot_keyboard WHERE uid = " + j4, new Object[0]);
                }
                if (queryFinalized.next()) {
                    i = queryFinalized.intValue(0);
                }
                queryFinalized.dispose();
                if (i >= facVar.id && !z77.t3(i) && !z77.t3(facVar.id)) {
                    return;
                }
                if (vi7Var.b != 0) {
                    executeFast = getMessagesStorage().b.executeFast("REPLACE INTO bot_keyboard_topics VALUES(?, ?, ?, ?)");
                } else {
                    executeFast = getMessagesStorage().b.executeFast("REPLACE INTO bot_keyboard VALUES(?, ?, ?)");
                }
                executeFast.requery();
                z77.G5(facVar);
                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(facVar.getObjectSize());
                facVar.serializeToStream(nativeByteBuffer);
                int i3 = (vi7Var.b > 0L ? 1 : (vi7Var.b == 0L ? 0 : -1));
                long j5 = vi7Var.a;
                if (i3 != 0) {
                    executeFast.bindLong(1, j5);
                    executeFast.bindLong(2, vi7Var.b);
                    executeFast.bindInteger(3, facVar.id);
                    executeFast.bindByteBuffer(4, nativeByteBuffer);
                } else {
                    executeFast.bindLong(1, j5);
                    executeFast.bindInteger(2, facVar.id);
                    executeFast.bindByteBuffer(3, nativeByteBuffer);
                }
                executeFast.step();
                nativeByteBuffer.reuse();
                executeFast.dispose();
                pm.h3(new qt6(this, vi7Var, facVar));
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    public final Intent K(long j) {
        if (j != 0) {
            Intent intent = new Intent(a.b, OpenAttachedMenuBotReceiver.class);
            if (nth.D(j)) {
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

    public final void K0(long j, long j3, boolean z, int i, dc7 dc7Var) {
        if (z) {
            qlb qlbVar = (qlb) this.B1.get(j + "_" + j3);
            if (qlbVar != null) {
                getNotificationCenter().k(ws7.F0, qlbVar, Integer.valueOf(i));
                return;
            }
        }
        getMessagesStorage().a.b(new tc2(this, j, j3, dc7Var, i, (byte) 1));
    }

    public final void K1(String str, dpd dpdVar, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        getMessagesStorage().a.b(new l76(this, dpdVar, str, i, (byte) 3));
    }

    public final Intent L(long j) {
        Intent intent = new Intent(a.b, OpenChatReceiver.class);
        if (nth.B(j)) {
            int i = (int) (4294967295L & j);
            intent.putExtra("encId", i);
            if (getMessagesController().c1(Integer.valueOf(i)) == null) {
                return null;
            }
        } else if (nth.D(j)) {
            intent.putExtra("userId", j);
        } else if (!nth.y(j)) {
            return null;
        } else {
            intent.putExtra("chatId", -j);
        }
        intent.putExtra("currentAccount", this.currentAccount);
        intent.setAction("com.tmessages.openchat" + j);
        intent.addFlags(67108864);
        return intent;
    }

    public final qlb L0(long j, long j3) {
        qlb qlbVar;
        NativeByteBuffer byteBufferValue;
        SQLiteDatabase sQLiteDatabase = getMessagesStorage().b;
        Locale locale = Locale.US;
        StringBuilder o = qp8.o(j, "SELECT info FROM bot_info_v2 WHERE uid = ", " AND dialogId = ");
        o.append(j3);
        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized(o.toString(), new Object[0]);
        if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
            qlbVar = qlb.a(byteBufferValue, byteBufferValue.readInt32(false), false);
            byteBufferValue.reuse();
        } else {
            qlbVar = null;
        }
        queryFinalized.dispose();
        return qlbVar;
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
                cw6 cw6Var = cw6.this;
                ArrayList arrayList6 = arrayList4;
                boolean z4 = z;
                int i5 = i;
                try {
                    if (arrayList6 != null) {
                        SQLitePreparedStatement executeFast = cw6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_featured VALUES(?, ?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        int i6 = 4;
                        for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                            i6 += ((szc) arrayList6.get(i7)).getObjectSize();
                        }
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(i6);
                        NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer((arrayList5.size() << 3) + 4);
                        nativeByteBuffer.writeInt32(arrayList6.size());
                        for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                            ((szc) arrayList6.get(i8)).serializeToStream(nativeByteBuffer);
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
                    SQLitePreparedStatement executeFast2 = cw6Var.getMessagesStorage().b.executeFast("UPDATE stickers_featured SET date = ? WHERE id = ? AND emoji = ?");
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
                    qe4.g(e, true);
                }
            }
        });
    }

    public final void M0(vi7 vi7Var, boolean z) {
        fac facVar = (fac) this.D1.get(vi7Var);
        if (facVar != null) {
            getNotificationCenter().k(ws7.I0, facVar, vi7Var);
        } else {
            getMessagesStorage().a.b(new pv6(this, vi7Var, z, (byte) 0));
        }
    }

    public final void M1(int i, int i3, long j, long j3) {
        getMessagesStorage().a.b(new zb7(this, j3, j, i, i3, (byte) 2));
    }

    public final void N0() {
        if (!getUserConfig().w && !this.A1) {
            this.A1 = true;
            getConnectionsManager().sendRequest(new e9e((byte) 0), new ys6(this, (byte) 1));
        }
    }

    public final void N1(dpd dpdVar, boolean z) {
        rzc rzcVar;
        int i;
        rzc rzcVar2;
        if (dpdVar != null && (rzcVar = dpdVar.set) != null) {
            this.M.k(rzcVar.id, dpdVar);
            if (!TextUtils.isEmpty(dpdVar.set.short_name)) {
                this.R.put(dpdVar.set.short_name.toLowerCase(), dpdVar);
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
                        dpd dpdVar2 = (dpd) arrayList.get(i4);
                        if (dpdVar2 != null && (rzcVar2 = dpdVar2.set) != null && rzcVar2.id == dpdVar.set.id) {
                            arrayList.set(i4, dpdVar);
                        }
                    }
                }
                i3++;
            }
            long j = dpdVar.set.id;
            bm6 bm6Var = this.Q;
            if (bm6Var.d(j)) {
                bm6Var.k(dpdVar.set.id, dpdVar);
            }
            Z1(dpdVar);
            rzc rzcVar3 = dpdVar.set;
            if (rzcVar3.masks) {
                i = 1;
            } else if (rzcVar3.emojis) {
                i = 5;
            } else {
                i = 0;
            }
            if (z) {
                getNotificationCenter().k(ws7.z0, Integer.valueOf(i), Boolean.TRUE);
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
            getMessagesStorage().a.b(new hw1(this, i, (byte) 4));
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
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new cv6(this, i, (byte) 0));
    }

    public final void O0(boolean z, boolean z2) {
        TLMethod<?> tLMethod;
        long j;
        boolean[] zArr = this.A0;
        if (zArr[z ? 1 : 0]) {
            return;
        }
        zArr[z ? 1 : 0] = true;
        if (z2) {
            getMessagesStorage().a.b(new bt6(this, z, (byte) 0));
            return;
        }
        long[] jArr = this.t0;
        if (z) {
            ?? tLMethod2 = new TLMethod();
            long j3 = jArr[1];
            tLMethod2.hash = j3;
            j = j3;
            tLMethod = tLMethod2;
        } else {
            ?? tLMethod3 = new TLMethod();
            long j4 = jArr[0];
            tLMethod3.hash = j4;
            tLMethod = tLMethod3;
            j = j4;
        }
        getConnectionsManager().sendRequest(tLMethod, new et6(this, z, j, (byte) 0));
    }

    public final void O1(int i, int i3, long j, ArrayList arrayList) {
        ArrayList arrayList2;
        if (arrayList != null) {
            arrayList2 = new ArrayList(arrayList);
        } else {
            arrayList2 = null;
        }
        getMessagesStorage().a.b(new z80(this, arrayList2, i, i3, j));
    }

    public final void P(String[] strArr, boolean z) {
        if (strArr != null) {
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    HashMap hashMap = this.F1;
                    if (hashMap.get(str) == null) {
                        if (!z || !this.G1.contains(str)) {
                            hashMap.put(str, Boolean.TRUE);
                            getMessagesStorage().a.b(new ut6(this, str, (byte) 0));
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

    public final void P0(rzc rzcVar, boolean z) {
        if (z) {
            getMessagesStorage().a.b(new mj6(this, rzcVar, (byte) 24));
            return;
        }
        ?? tLMethod = new TLMethod();
        ?? tLObject = new TLObject();
        tLMethod.stickerset = tLObject;
        tLObject.id = rzcVar.id;
        tLObject.access_hash = rzcVar.access_hash;
        getConnectionsManager().sendRequest(tLMethod, new ys6(this, (byte) 7));
    }

    public final void Q(q6c q6cVar, rjf rjfVar) {
        String z0 = z0(q6cVar);
        HashMap hashMap = this.O0;
        ArrayList arrayList = (ArrayList) hashMap.get(z0);
        if (arrayList != null) {
            if (arrayList.size() > 0) {
                arrayList.add(rjfVar);
                return;
            }
        } else {
            arrayList = new ArrayList();
            hashMap.put(z0, arrayList);
        }
        arrayList.add(rjfVar);
        ?? tLMethod = new TLMethod();
        tLMethod.stickerset = q6cVar;
        getConnectionsManager().sendRequest(tLMethod, new tt6(this, z0, (byte) 1));
    }

    public final void Q0(boolean z) {
        if (!this.r1 && getUserConfig().Z) {
            if (z) {
                if (!this.q1) {
                    this.r1 = true;
                    getMessagesStorage().a.b(new rv6(this, (byte) 14));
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
            getConnectionsManager().sendRequestTyped(tLMethod, new mc((byte) 0), new tw4(this, (byte) 17));
        }
    }

    public final void Q1(long j) {
        ArrayList arrayList = this.n1;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((v1d) arrayList.get(i)).peer.user_id == j) {
                arrayList.remove(i);
                ?? tLMethod = new TLMethod();
                tLMethod.category = w1d.topPeerCategoryBotsInline;
                tLMethod.peer = getMessagesController().n1(j);
                getConnectionsManager().sendRequest(tLMethod, new mf1((byte) 2));
                getMessagesStorage().a.b(new wu6(this, j, 1));
                getNotificationCenter().k(ws7.V0, new Object[0]);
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
        vu6 vu6Var = new vu6(this, num, arrayList, z2, z, arrayListArr, runnable);
        ArrayList arrayList2 = arrayListArr[0];
        if ((arrayList2 == null || arrayList2.isEmpty()) && !this.H1) {
            this.H1 = true;
            boolean[] zArr = new boolean[1];
            pm.h3(new tb5(this, zArr, arrayListArr, vu6Var, (byte) 27));
            pm.i3(new mj6(zArr, vu6Var, (byte) 23), 900L);
            return;
        }
        vu6Var.run();
    }

    public final void R0(final long r17, final int r19, final int r20, final int r21, final int r22, final long r23, int r25, final int r26, final int r27, defpackage.p99 r28, java.lang.String r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw6.R0(long, int, int, int, int, long, int, int, int, p99, java.lang.String):void");
    }

    public final void R1(int i) {
        int i3 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.c1;
            if (i4 >= arrayList.size()) {
                break;
            }
            if (i == ((z77) arrayList.get(i4)).j1()) {
                this.g1.add((z77) arrayList.remove(i4));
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
            if (i == ((z77) arrayList2.get(i5)).j1()) {
                arrayList2.remove(i5);
                i5--;
            }
            i5++;
        }
        while (i3 < this.e1.size()) {
            if (i == ((z77) this.e1.get(i3)).j1()) {
                this.e1.remove(i3);
                i3--;
            }
            i3++;
        }
    }

    public final java.util.ArrayList S() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw6.S():java.util.ArrayList");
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
            if (((v1d) this.m1.get(i)).peer.user_id == j) {
                this.m1.remove(i);
                getNotificationCenter().k(ws7.U0, new Object[0]);
                ?? tLMethod = new TLMethod();
                tLMethod.category = w1d.topPeerCategoryCorrespondents;
                tLMethod.peer = getMessagesController().n1(j);
                getMessagesStorage().a.b(new wu6(this, j, 0));
                getConnectionsManager().sendRequest(tLMethod, new mf1((byte) 2));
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
        String string = gg7.w1(this.currentAccount).e4.getString("reaction_on_double_tap", null);
        if (string != null && (this.r.get(string) != null || string.startsWith("animated_"))) {
            this.s = string;
            return string;
        }
        return ((blb) arrayList.get(0)).reaction;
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
                    fac TLdeserialize = fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r10), r10);
                    if (!(TLdeserialize.action instanceof bcc)) {
                        kvd.b(TLdeserialize, byteBufferValue, j4);
                        TLdeserialize.id = queryFinalized.intValue(i4);
                        TLdeserialize.date = queryFinalized.intValue(2);
                        TLdeserialize.dialog_id = j;
                        wi7.d(TLdeserialize, arrayList8, arrayList9, null);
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
                        fac TLdeserialize2 = fac.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(r11), r11);
                        if (!(TLdeserialize2.action instanceof bcc)) {
                            kvd.b(TLdeserialize2, byteBufferValue2, j4);
                            TLdeserialize2.dialog_id = j;
                            wi7.d(TLdeserialize2, arrayList8, arrayList9, null);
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
                    u2e u2eVar = new u2e();
                    u2eVar.channel = getMessagesController().j1(j3);
                    u2eVar.id = gg7.m1(arrayList4);
                    arrayList2 = arrayList9;
                    getConnectionsManager().sendRequest(u2eVar, new ws6(this, j3, j, arrayList4));
                } else {
                    arrayList2 = arrayList9;
                    zae zaeVar = new zae();
                    zaeVar.id = gg7.m1(arrayList4);
                    getConnectionsManager().sendRequest(zaeVar, new ec7(this, j, arrayList4, (byte) 4));
                }
            } else {
                arrayList2 = arrayList9;
            }
            if (!arrayList5.isEmpty()) {
                if (!arrayList8.isEmpty()) {
                    getMessagesStorage().o0(arrayList8, arrayList6, false);
                }
                if (!arrayList2.isEmpty()) {
                    arrayList3 = arrayList7;
                    getMessagesStorage().T(TextUtils.join(charSequence, arrayList2), arrayList3);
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
            qe4.g(e, true);
            return null;
        }
    }

    public final void T1(int i, ArrayList arrayList) {
        ArrayList[] arrayListArr = this.K;
        Collections.sort(arrayListArr[i], new bw4(arrayList, (byte) 1));
        this.b0[i] = t(arrayListArr[i]);
        getNotificationCenter().k(ws7.z0, Integer.valueOf(i), Boolean.FALSE);
    }

    public final svb U(long j, long j3) {
        bm6 bm6Var = (bm6) this.x1.f(j);
        if (bm6Var == null) {
            return null;
        }
        return (svb) bm6Var.f(j3);
    }

    public final void U0(final int i, final int i3, final long j) {
        bm6 bm6Var = this.t1;
        if (bm6Var.h(j) >= 0) {
            return;
        }
        bm6Var.k(j, Boolean.TRUE);
        final lee leeVar = new lee();
        leeVar.peer = getMessagesController().n1(j);
        leeVar.limit = 40;
        leeVar.offset_id = i;
        leeVar.q = "";
        leeVar.filter = new ric((byte) 5);
        getConnectionsManager().sendRequest(leeVar, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, jxb jxbVar) {
                int i4;
                bm6 bm6Var2;
                bm6 bm6Var3;
                cw6 cw6Var = cw6.this;
                cw6Var.getClass();
                ArrayList arrayList = new ArrayList();
                HashMap hashMap = new HashMap();
                boolean z = tLObject instanceof pnd;
                int i5 = i3;
                boolean z2 = false;
                if (z) {
                    pnd pndVar = (pnd) tLObject;
                    bm6 bm6Var4 = new bm6();
                    for (int i6 = 0; i6 < pndVar.users.size(); i6++) {
                        s8d s8dVar = pndVar.users.get(i6);
                        bm6Var4.k(s8dVar.id, s8dVar);
                    }
                    bm6 bm6Var5 = new bm6();
                    for (int i7 = 0; i7 < pndVar.chats.size(); i7++) {
                        iqb iqbVar = pndVar.chats.get(i7);
                        bm6Var5.k(iqbVar.id, iqbVar);
                    }
                    cw6Var.getMessagesStorage().s1(pndVar.users, pndVar.chats, true, true);
                    cw6Var.getMessagesController().o4(pndVar.users, false);
                    cw6Var.getMessagesController().h4(pndVar.chats, false);
                    int size = pndVar.messages.size();
                    int i8 = 0;
                    while (i8 < size) {
                        fac facVar = pndVar.messages.get(i8);
                        if (!(facVar instanceof whc) && !(facVar instanceof uhc)) {
                            arrayList.add(Integer.valueOf(facVar.id));
                            bm6Var2 = bm6Var4;
                            bm6Var3 = bm6Var5;
                            hashMap.put(Integer.valueOf(facVar.id), new z77(cw6Var.currentAccount, facVar, bm6Var2, bm6Var3, false, false));
                        } else {
                            bm6Var2 = bm6Var4;
                            bm6Var3 = bm6Var5;
                        }
                        i8++;
                        bm6Var4 = bm6Var2;
                        bm6Var5 = bm6Var3;
                    }
                    if (i5 != 0 && arrayList.isEmpty()) {
                        arrayList.add(Integer.valueOf(i5));
                    }
                    if (pndVar.messages.size() < leeVar.limit) {
                        z2 = true;
                    }
                    i4 = Math.max(pndVar.count, pndVar.messages.size());
                } else if (i5 != 0) {
                    arrayList.add(Integer.valueOf(i5));
                    i4 = 1;
                } else {
                    i4 = 0;
                }
                int i9 = i4;
                boolean z3 = z2;
                wi7 messagesStorage = cw6Var.getMessagesStorage();
                long j3 = j;
                messagesStorage.k2(j3, arrayList, true, i9, i, z3, hashMap);
                pm.h3(new cu6(cw6Var, j3, (byte) 1));
            }
        });
    }

    public final void U1(defpackage.dpd r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw6.U1(dpd):void");
    }

    public final xv6 V(long j, long j3) {
        boolean z;
        boolean z2;
        if (!this.T1) {
            Set<Map.Entry<String, ?>> entrySet = a.b.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).getAll().entrySet();
            this.U1.b();
            for (Map.Entry<String, ?> entry : entrySet) {
                String key = entry.getKey();
                String str = (String) entry.getValue();
                xv6 xv6Var = null;
                if (str != null) {
                    try {
                        if (str.startsWith("@")) {
                            String[] split = str.substring(1).split("\n");
                            if (split.length >= 5) {
                                xv6 xv6Var2 = new xv6();
                                xv6Var2.a = split[0];
                                xv6Var2.b = Long.parseLong(split[3]);
                                if (split[4].contains(";")) {
                                    String[] split2 = split[4].split(";");
                                    if (Integer.parseInt(split2[0]) != 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    xv6Var2.c = z2;
                                    xv6Var2.d = Float.parseFloat(split2[1]);
                                    xv6Var2.e = Float.parseFloat(split2[2]);
                                } else {
                                    if (Integer.parseInt(split[4]) != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    xv6Var2.c = z;
                                    xv6Var2.d = 0.0f;
                                    xv6Var2.e = 1.0f;
                                }
                                xv6Var = xv6Var2;
                            }
                        }
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                }
                if (xv6Var != null) {
                    this.U1.k(Long.parseLong(key), xv6Var);
                }
            }
            this.T1 = true;
        }
        return (xv6) this.U1.f(Objects.hash(Long.valueOf(j), Long.valueOf(j3)));
    }

    public final void V0(boolean z) {
        this.I = true;
        if (z) {
            getMessagesStorage().a.b(new rv6(this, (byte) 18));
            return;
        }
        getConnectionsManager().sendRequest(new ewd((byte) 26), new ys6(this, (byte) 8));
    }

    public final void V1(final long j, final long j3, svb svbVar, fac facVar, boolean z) {
        fac facVar2;
        String str;
        l5c l5cVar;
        final long j4;
        iqb O0;
        final long j5;
        String str2;
        if (getMessagesController().z2(j) && j3 == 0 && TextUtils.isEmpty(svbVar.message)) {
            l5c l5cVar2 = svbVar.reply_to;
            if (l5cVar2 instanceof n5c) {
                ((n5c) l5cVar2).reply_to_msg_id = 0;
            }
        }
        SharedPreferences sharedPreferences = this.z1;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        gg7 messagesController = getMessagesController();
        bm6 bm6Var = this.x1;
        bm6 bm6Var2 = this.y1;
        if (svbVar != null && !(svbVar instanceof uvb)) {
            bm6 bm6Var3 = (bm6) bm6Var.f(j);
            if (bm6Var3 == null) {
                bm6Var3 = new bm6();
                bm6Var.k(j, bm6Var3);
            }
            bm6Var3.k(j3, svbVar);
            int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
            if (i == 0) {
                messagesController.j4(j, svbVar);
            }
            try {
                SerializedData serializedData = new SerializedData(svbVar.getObjectSize());
                svbVar.serializeToStream(serializedData);
                if (i == 0) {
                    str2 = String.valueOf(j);
                } else {
                    str2 = "t_" + j + "_" + j3;
                }
                edit.putString(str2, Utilities.f(serializedData.toByteArray()));
                serializedData.cleanup();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        } else {
            bm6 bm6Var4 = (bm6) bm6Var.f(j);
            if (bm6Var4 != null) {
                bm6Var4.l(j3);
                if (bm6Var4.m() == 0) {
                    bm6Var.l(j);
                }
            }
            bm6 bm6Var5 = (bm6) bm6Var2.f(j);
            if (bm6Var5 != null) {
                bm6Var5.l(j3);
                if (bm6Var5.m() == 0) {
                    bm6Var2.l(j);
                }
            }
            if (j3 == 0) {
                sharedPreferences.edit().remove(String.valueOf(j)).remove("r_" + j).commit();
            } else {
                SharedPreferences.Editor edit2 = sharedPreferences.edit();
                StringBuilder o = qp8.o(j, "t_", "_");
                o.append(j3);
                SharedPreferences.Editor remove = edit2.remove(o.toString());
                StringBuilder o2 = qp8.o(j, "rt_", "_");
                o2.append(j3);
                remove.remove(o2.toString()).commit();
            }
            bm6 bm6Var6 = messagesController.W;
            qub qubVar = (qub) bm6Var6.f(j);
            if (qubVar != null && qubVar.top_message == 0) {
                bm6Var6.l(qubVar.id);
                messagesController.y.remove(qubVar);
            }
        }
        bm6 bm6Var7 = (bm6) bm6Var2.f(j);
        s8d s8dVar = null;
        if (facVar == null && svbVar != null && svbVar.reply_to != null) {
            if (bm6Var7 != null) {
                facVar2 = (fac) bm6Var7.f(j3);
            }
            facVar2 = facVar;
        } else {
            if (svbVar != null && svbVar.reply_to == null) {
                facVar2 = null;
            }
            facVar2 = facVar;
        }
        if (facVar2 == null) {
            if (bm6Var7 != null) {
                bm6Var7.l(j3);
                if (bm6Var7.m() == 0) {
                    bm6Var2.l(j);
                }
            }
            if (j3 == 0) {
                edit.remove("r_" + j);
            } else {
                StringBuilder o3 = qp8.o(j, "rt_", "_");
                o3.append(j3);
                edit.remove(o3.toString());
            }
        } else {
            if (bm6Var7 == null) {
                bm6Var7 = new bm6();
                bm6Var2.k(j, bm6Var7);
            }
            bm6Var7.k(j3, facVar2);
            try {
                SerializedData serializedData2 = new SerializedData(facVar2.getObjectSize());
                facVar2.serializeToStream(serializedData2);
                if (j3 == 0) {
                    str = "r_" + j;
                } else {
                    str = "rt_" + j + "_" + j3;
                }
                edit.putString(str, Utilities.f(serializedData2.toByteArray()));
                serializedData2.cleanup();
            } catch (Exception e3) {
                qe4.g(e3, true);
            }
        }
        edit.commit();
        if (z) {
            if (j3 == 0 || getMessagesController().z2(j)) {
                if (svbVar != null && (l5cVar = svbVar.reply_to) != null && l5cVar.reply_to_msg_id != 0 && (facVar2 == 0 || ((facVar2.reply_to instanceof jhc) && facVar2.replyMessage == null))) {
                    if ((l5cVar.flags & 2) != 0) {
                        j4 = nth.m(l5cVar.reply_to_peer_id);
                    } else {
                        j4 = j;
                    }
                    if (nth.D(j4)) {
                        s8dVar = getMessagesController().b2(Long.valueOf(j4));
                        O0 = null;
                    } else {
                        O0 = getMessagesController().O0(Long.valueOf(-j4));
                    }
                    if (s8dVar != null || O0 != null) {
                        if (gd2.T(O0)) {
                            j5 = O0.id;
                        } else {
                            j5 = 0;
                        }
                        final int i3 = svbVar.reply_to.reply_to_msg_id;
                        getMessagesStorage().a.b(new Runnable() {
                            @Override
                            public final void run() {
                                fac facVar3;
                                NativeByteBuffer byteBufferValue;
                                final cw6 cw6Var = cw6.this;
                                int i4 = i3;
                                long j6 = j4;
                                try {
                                    SQLiteDatabase sQLiteDatabase = cw6Var.getMessagesStorage().b;
                                    Locale locale = Locale.US;
                                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, replydata FROM messages_v2 WHERE mid = " + i4 + " and uid = " + j6, new Object[0]);
                                    fac facVar4 = null;
                                    if (queryFinalized.next()) {
                                        NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                        if (byteBufferValue2 != null) {
                                            facVar3 = fac.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                            kvd.b(facVar3, byteBufferValue2, cw6Var.getUserConfig().n);
                                            byteBufferValue2.reuse();
                                        } else {
                                            facVar3 = null;
                                        }
                                        if (facVar3 != null) {
                                            ArrayList arrayList = new ArrayList();
                                            ArrayList arrayList2 = new ArrayList();
                                            bm6 bm6Var8 = new bm6();
                                            bm6 bm6Var9 = new bm6();
                                            try {
                                                ihc ihcVar = facVar3.reply_to;
                                                if (ihcVar != null && ihcVar.reply_to_msg_id != 0) {
                                                    if (!queryFinalized.isNull(1) && (byteBufferValue = queryFinalized.byteBufferValue(1)) != null) {
                                                        fac TLdeserialize = fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                        facVar3.replyMessage = TLdeserialize;
                                                        kvd.b(TLdeserialize, byteBufferValue, cw6Var.getUserConfig().n);
                                                        byteBufferValue.reuse();
                                                        fac facVar5 = facVar3.replyMessage;
                                                        if (facVar5 != null) {
                                                            wi7.d(facVar5, arrayList, arrayList2, null);
                                                        }
                                                    }
                                                    if (facVar3.replyMessage == null) {
                                                        wi7.c(facVar3, bm6Var8, bm6Var9);
                                                    }
                                                }
                                            } catch (Exception e4) {
                                                cw6Var.getMessagesStorage().p(e4, true);
                                            }
                                            cw6Var.getMessagesStorage().P0(bm6Var8, bm6Var9, arrayList, arrayList2, 0);
                                        }
                                        facVar4 = facVar3;
                                    }
                                    queryFinalized.dispose();
                                    final long j7 = j;
                                    final long j8 = j3;
                                    if (facVar4 == null) {
                                        long j9 = j5;
                                        if (j9 != 0) {
                                            u2e u2eVar = new u2e();
                                            u2eVar.channel = cw6Var.getMessagesController().j1(j9);
                                            u2eVar.id.add(gg7.l1(i4));
                                            cw6Var.getConnectionsManager().sendRequest(u2eVar, new RequestDelegate() {
                                                @Override
                                                public final void run(TLObject tLObject, jxb jxbVar) {
                                                    fac facVar6;
                                                    fac facVar7;
                                                    switch (r6) {
                                                        case 0:
                                                            if (jxbVar == null) {
                                                                pnd pndVar = (pnd) tLObject;
                                                                if (!pndVar.messages.isEmpty() && (facVar6 = pndVar.messages.get(0)) != null) {
                                                                    pm.h3(new k50(cw6Var, j7, j8, facVar6, (byte) 7));
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            return;
                                                        default:
                                                            if (jxbVar == null) {
                                                                pnd pndVar2 = (pnd) tLObject;
                                                                if (!pndVar2.messages.isEmpty() && (facVar7 = pndVar2.messages.get(0)) != null) {
                                                                    pm.h3(new k50(cw6Var, j7, j8, facVar7, (byte) 7));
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
                                        zae zaeVar = new zae();
                                        zaeVar.id.add(gg7.l1(i4));
                                        cw6Var.getConnectionsManager().sendRequest(zaeVar, new RequestDelegate() {
                                            @Override
                                            public final void run(TLObject tLObject, jxb jxbVar) {
                                                fac facVar6;
                                                fac facVar7;
                                                switch (r6) {
                                                    case 0:
                                                        if (jxbVar == null) {
                                                            pnd pndVar = (pnd) tLObject;
                                                            if (!pndVar.messages.isEmpty() && (facVar6 = pndVar.messages.get(0)) != null) {
                                                                pm.h3(new k50(cw6Var, j7, j8, facVar6, (byte) 7));
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (jxbVar == null) {
                                                            pnd pndVar2 = (pnd) tLObject;
                                                            if (!pndVar2.messages.isEmpty() && (facVar7 = pndVar2.messages.get(0)) != null) {
                                                                pm.h3(new k50(cw6Var, j7, j8, facVar7, (byte) 7));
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
                                    pm.h3(new k50(cw6Var, j7, j8, facVar4, (byte) 7));
                                } catch (Exception e5) {
                                    qe4.g(e5, true);
                                }
                            }
                        });
                    }
                }
                getNotificationCenter().k(ws7.Y0, Long.valueOf(j));
            }
        }
    }

    public final TLRPC.Document W(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String replace = charSequence.toString().replace("️", "");
        ArrayList u0 = u0(4);
        int size = u0.size();
        for (int i = 0; i < size; i++) {
            dpd dpdVar = (dpd) u0.get(i);
            int size2 = dpdVar.packs.size();
            for (int i3 = 0; i3 < size2; i3++) {
                qzc qzcVar = dpdVar.packs.get(i3);
                if (!qzcVar.documents.isEmpty() && TextUtils.equals(qzcVar.emoticon, replace)) {
                    return (TLRPC.Document) this.L[4].f(qzcVar.documents.get(0).longValue());
                }
            }
        }
        return null;
    }

    public final void W0(boolean z, Integer num) {
        int i;
        this.w = true;
        if (z) {
            getMessagesStorage().a.b(new rv6(this, (byte) 15));
            return;
        }
        ?? tLMethod = new TLMethod();
        if (num != null) {
            i = num.intValue();
        } else {
            i = this.f;
        }
        tLMethod.hash = i;
        getConnectionsManager().sendRequest(tLMethod, new ys6(this, (byte) 4));
    }

    public final void W1(long r23, long r25, java.lang.CharSequence r27, java.util.ArrayList r28, defpackage.fac r29, defpackage.nu1 r30, defpackage.b1d r31, long r32, boolean r34, boolean r35, defpackage.trc r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw6.W1(long, long, java.lang.CharSequence, java.util.ArrayList, fac, nu1, b1d, long, boolean, boolean, trc):void");
    }

    public final void X(String[] strArr, String str, boolean z, zv6 zv6Var, boolean z2) {
        Y(strArr, str, z, zv6Var, z2, false, false, false, null);
    }

    public final void Y(final String[] strArr, final String str, final boolean z, final zv6 zv6Var, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final Integer num) {
        if (!TextUtils.isEmpty(str) && strArr != null) {
            final ArrayList arrayList = new ArrayList(wx3.i);
            getMessagesStorage().a.b(new Runnable() {
                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.nu6.run():void");
                }
            });
            return;
        }
        zv6Var.c(null, new ArrayList());
    }

    public final void Y0(boolean z) {
        if (!this.L1) {
            if (!this.M1 || z) {
                final SharedPreferences l = vp1.l(new StringBuilder("recent_reactions_"), this.currentAccount, a.b, 0);
                final SharedPreferences l2 = vp1.l(new StringBuilder("top_reactions_"), this.currentAccount, a.b, 0);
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
                    public final cw6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final jxb jxbVar) {
                        switch (r4) {
                            case 0:
                                final cw6 cw6Var = this.b;
                                final SharedPreferences sharedPreferences = l;
                                final boolean[] zArr2 = zArr;
                                pm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        boolean[] zArr3 = zArr2;
                                        SharedPreferences sharedPreferences2 = sharedPreferences;
                                        TLObject tLObject2 = tLObject;
                                        jxb jxbVar2 = jxbVar;
                                        cw6 cw6Var2 = cw6Var;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = cw6Var2.J1;
                                                if (jxbVar2 == null && (tLObject2 instanceof fod)) {
                                                    fod fodVar = (fod) tLObject2;
                                                    arrayList.clear();
                                                    arrayList.addAll(fodVar.reactions);
                                                    cw6.X1(sharedPreferences2, fodVar.hash, fodVar.reactions);
                                                }
                                                zArr3[1] = true;
                                                if (zArr3[0]) {
                                                    cw6Var2.L1 = false;
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList2 = cw6Var2.I1;
                                                if (jxbVar2 == null && (tLObject2 instanceof fod)) {
                                                    fod fodVar2 = (fod) tLObject2;
                                                    arrayList2.clear();
                                                    arrayList2.addAll(fodVar2.reactions);
                                                    cw6.X1(sharedPreferences2, fodVar2.hash, fodVar2.reactions);
                                                }
                                                zArr3[0] = true;
                                                if (zArr3[1]) {
                                                    cw6Var2.L1 = false;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final cw6 cw6Var2 = this.b;
                                final SharedPreferences sharedPreferences2 = l;
                                final boolean[] zArr3 = zArr;
                                pm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        boolean[] zArr32 = zArr3;
                                        SharedPreferences sharedPreferences22 = sharedPreferences2;
                                        TLObject tLObject2 = tLObject;
                                        jxb jxbVar2 = jxbVar;
                                        cw6 cw6Var22 = cw6Var2;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = cw6Var22.J1;
                                                if (jxbVar2 == null && (tLObject2 instanceof fod)) {
                                                    fod fodVar = (fod) tLObject2;
                                                    arrayList.clear();
                                                    arrayList.addAll(fodVar.reactions);
                                                    cw6.X1(sharedPreferences22, fodVar.hash, fodVar.reactions);
                                                }
                                                zArr32[1] = true;
                                                if (zArr32[0]) {
                                                    cw6Var22.L1 = false;
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList2 = cw6Var22.I1;
                                                if (jxbVar2 == null && (tLObject2 instanceof fod)) {
                                                    fod fodVar2 = (fod) tLObject2;
                                                    arrayList2.clear();
                                                    arrayList2.addAll(fodVar2.reactions);
                                                    cw6.X1(sharedPreferences22, fodVar2.hash, fodVar2.reactions);
                                                }
                                                zArr32[0] = true;
                                                if (zArr32[1]) {
                                                    cw6Var22.L1 = false;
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
                    public final cw6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final jxb jxbVar) {
                        switch (r4) {
                            case 0:
                                final cw6 cw6Var = this.b;
                                final SharedPreferences sharedPreferences = l2;
                                final boolean[] zArr2 = zArr;
                                pm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        boolean[] zArr32 = zArr2;
                                        SharedPreferences sharedPreferences22 = sharedPreferences;
                                        TLObject tLObject2 = tLObject;
                                        jxb jxbVar2 = jxbVar;
                                        cw6 cw6Var22 = cw6Var;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = cw6Var22.J1;
                                                if (jxbVar2 == null && (tLObject2 instanceof fod)) {
                                                    fod fodVar = (fod) tLObject2;
                                                    arrayList.clear();
                                                    arrayList.addAll(fodVar.reactions);
                                                    cw6.X1(sharedPreferences22, fodVar.hash, fodVar.reactions);
                                                }
                                                zArr32[1] = true;
                                                if (zArr32[0]) {
                                                    cw6Var22.L1 = false;
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList2 = cw6Var22.I1;
                                                if (jxbVar2 == null && (tLObject2 instanceof fod)) {
                                                    fod fodVar2 = (fod) tLObject2;
                                                    arrayList2.clear();
                                                    arrayList2.addAll(fodVar2.reactions);
                                                    cw6.X1(sharedPreferences22, fodVar2.hash, fodVar2.reactions);
                                                }
                                                zArr32[0] = true;
                                                if (zArr32[1]) {
                                                    cw6Var22.L1 = false;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final cw6 cw6Var2 = this.b;
                                final SharedPreferences sharedPreferences2 = l2;
                                final boolean[] zArr3 = zArr;
                                pm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        boolean[] zArr32 = zArr3;
                                        SharedPreferences sharedPreferences22 = sharedPreferences2;
                                        TLObject tLObject2 = tLObject;
                                        jxb jxbVar2 = jxbVar;
                                        cw6 cw6Var22 = cw6Var2;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = cw6Var22.J1;
                                                if (jxbVar2 == null && (tLObject2 instanceof fod)) {
                                                    fod fodVar = (fod) tLObject2;
                                                    arrayList.clear();
                                                    arrayList.addAll(fodVar.reactions);
                                                    cw6.X1(sharedPreferences22, fodVar.hash, fodVar.reactions);
                                                }
                                                zArr32[1] = true;
                                                if (zArr32[0]) {
                                                    cw6Var22.L1 = false;
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList2 = cw6Var22.I1;
                                                if (jxbVar2 == null && (tLObject2 instanceof fod)) {
                                                    fod fodVar2 = (fod) tLObject2;
                                                    arrayList2.clear();
                                                    arrayList2.addAll(fodVar2.reactions);
                                                    cw6.X1(sharedPreferences22, fodVar2.hash, fodVar2.reactions);
                                                }
                                                zArr32[0] = true;
                                                if (zArr32[1]) {
                                                    cw6Var22.L1 = false;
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

    public final void Y1(bm6 bm6Var, ArrayList arrayList, boolean z) {
        getMessagesStorage().a.b(new gi(this, z, arrayList, bm6Var, (byte) 25));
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
                            h22 = pm.C(h22, "\n");
                        } else {
                            i5 = 1;
                        }
                        if (h24.length() > 0 && h24.charAt(0) != '\n') {
                            h24 = pm.C("\n", h24);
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
                            charSequenceArr[0] = pm.C(h22, h23, h24);
                            ?? tLObject = new TLObject();
                            int i16 = i5 ^ 1;
                            tLObject.offset = i9 + i16;
                            tLObject.length = ((((indexOf - i9) - 3) - (str2.length() + (!str2.isEmpty()))) + i16) - i7;
                            if (!TextUtils.isEmpty(str2) && str2.trim().length() != 0) {
                                str3 = str2;
                            }
                            tLObject.language = str3;
                            arrayList.add(tLObject);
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
                        if ((charSequence3 instanceof Spanned) && ((qk2[]) ((Spanned) charSequence3).getSpans(Utilities.j(i9, charSequence3.length(), 0), Utilities.j(i17, charSequenceArr[0].length(), 0), qk2.class)).length > 0) {
                            i10 = i13;
                            i8 = -1;
                        } else {
                            CharSequence h25 = h2(0, i9, charSequenceArr[0]);
                            CharSequence h26 = h2(i17, indexOf, charSequenceArr[0]);
                            CharSequence charSequence4 = charSequenceArr[0];
                            charSequenceArr[0] = pm.C(h25, h26, h2(indexOf + 1, charSequence4.length(), charSequence4));
                            ?? tLObject2 = new TLObject();
                            tLObject2.offset = i9;
                            tLObject2.length = (indexOf - i9) - 1;
                            arrayList.add(tLObject2);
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
            charSequenceArr[0] = pm.C(h27, h2(i9 + 2, charSequence5.length(), charSequence5));
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            ?? tLObject3 = new TLObject();
            tLObject3.offset = i9;
            tLObject3.length = 1;
            arrayList.add(tLObject3);
        }
        CharSequence charSequence6 = charSequenceArr[0];
        if (charSequence6 instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence6;
            rte[] rteVarArr = (rte[]) spanned.getSpans(0, charSequence6.length(), rte.class);
            if (rteVarArr != null && rteVarArr.length > 0) {
                for (rte rteVar : rteVarArr) {
                    int spanStart = spanned.getSpanStart(rteVar);
                    int spanEnd = spanned.getSpanEnd(rteVar);
                    if (!B(spanStart, arrayList, false) && !B(spanEnd, arrayList, true)) {
                        if (arrayList != null && !arrayList.isEmpty()) {
                            int size = arrayList.size();
                            for (int i18 = 0; i18 < size; i18++) {
                                fec fecVar = (fec) arrayList.get(i18);
                                int i19 = fecVar.offset;
                                if (i19 <= spanStart || i19 + fecVar.length > spanEnd) {
                                }
                            }
                        }
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        e(rteVar.b.a, spanStart, spanEnd, arrayList);
                    }
                }
            }
            hff[] hffVarArr = (hff[]) spanned.getSpans(0, charSequenceArr[0].length(), hff.class);
            if (hffVarArr != null && hffVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (int i20 = 0; i20 < hffVarArr.length; i20++) {
                    ?? tLObject4 = new TLObject();
                    gg7 messagesController = getMessagesController();
                    tLObject4.user_id = messagesController.u1(messagesController.b2(Utilities.B(hffVarArr[i20].getURL())));
                    tLObject4.offset = spanned.getSpanStart(hffVarArr[i20]);
                    tLObject4.length = Math.min(spanned.getSpanEnd(hffVarArr[i20]), charSequenceArr[0].length()) - tLObject4.offset;
                    if (charSequenceArr[0].charAt((i + min) - 1) == ' ') {
                        tLObject4.length--;
                    }
                    arrayList.add(tLObject4);
                }
            }
            gff[] gffVarArr = (gff[]) spanned.getSpans(0, charSequenceArr[0].length(), gff.class);
            if (gffVarArr != null && gffVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (int i21 = 0; i21 < gffVarArr.length; i21++) {
                    ?? tLObject5 = new TLObject();
                    tLObject5.offset = spanned.getSpanStart(gffVarArr[i21]);
                    tLObject5.length = Math.min(spanned.getSpanEnd(gffVarArr[i21]), charSequenceArr[0].length()) - tLObject5.offset;
                    tLObject5.url = gffVarArr[i21].getURL();
                    arrayList.add(tLObject5);
                    qte qteVar = gffVarArr[i21].a;
                    if (qteVar != null) {
                        int i22 = qteVar.a;
                        int i23 = tLObject5.offset;
                        e(i22, i23, tLObject5.length + i23, arrayList);
                    }
                }
            }
            pn[] pnVarArr = (pn[]) spanned.getSpans(0, charSequenceArr[0].length(), pn.class);
            if (pnVarArr != null && pnVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (pn pnVar : pnVarArr) {
                    if (pnVar != null) {
                        try {
                            ?? tLObject6 = new TLObject();
                            tLObject6.offset = spanned.getSpanStart(pnVar);
                            tLObject6.length = Math.min(spanned.getSpanEnd(pnVar), charSequenceArr[0].length()) - tLObject6.offset;
                            tLObject6.document_id = pnVar.getDocumentId();
                            tLObject6.document = pnVar.document;
                            arrayList.add(tLObject6);
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                    }
                }
            }
            qk2[] qk2VarArr = (qk2[]) spanned.getSpans(0, charSequenceArr[0].length(), qk2.class);
            if (qk2VarArr != null && qk2VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (qk2 qk2Var : qk2VarArr) {
                    if (qk2Var != null) {
                        try {
                            ?? tLObject7 = new TLObject();
                            tLObject7.offset = spanned.getSpanStart(qk2Var);
                            tLObject7.length = Math.min(spanned.getSpanEnd(qk2Var), charSequenceArr[0].length()) - tLObject7.offset;
                            tLObject7.language = qk2Var.a;
                            arrayList.add(tLObject7);
                        } catch (Exception e3) {
                            qe4.g(e3, true);
                        }
                    }
                }
            }
            q69[] q69VarArr = (q69[]) spanned.getSpans(0, charSequenceArr[0].length(), q69.class);
            if (q69VarArr != null && q69VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (q69 q69Var : q69VarArr) {
                    if (q69Var != null) {
                        try {
                            ?? tLObject8 = new TLObject();
                            tLObject8.offset = spanned.getSpanStart(q69Var);
                            tLObject8.length = Math.min(spanned.getSpanEnd(q69Var), charSequenceArr[0].length()) - tLObject8.offset;
                            tLObject8.collapsed = q69Var.e;
                            arrayList.add(tLObject8);
                        } catch (Exception e4) {
                            qe4.g(e4, true);
                        }
                    }
                }
            }
            tq4[] tq4VarArr = (tq4[]) spanned.getSpans(0, charSequenceArr[0].length(), tq4.class);
            if (tq4VarArr != null && tq4VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (tq4 tq4Var : tq4VarArr) {
                    if (tq4Var != null) {
                        try {
                            ?? tLObject9 = new TLObject();
                            tLObject9.offset = spanned.getSpanStart(tq4Var);
                            tLObject9.length = Math.min(spanned.getSpanEnd(tq4Var), charSequenceArr[0].length()) - tLObject9.offset;
                            sec secVar = tq4Var.b;
                            tLObject9.relative = secVar.relative;
                            tLObject9.short_time = secVar.short_time;
                            tLObject9.long_time = secVar.long_time;
                            tLObject9.long_date = secVar.long_date;
                            tLObject9.short_date = secVar.short_date;
                            tLObject9.day_of_week = secVar.day_of_week;
                            tLObject9.date = secVar.date;
                            arrayList.add(tLObject9);
                        } catch (Exception e5) {
                            qe4.g(e5, true);
                        }
                    }
                }
            }
            if (spanned instanceof Spannable) {
                Spannable spannable = (Spannable) spanned;
                pm.c(spannable, 1, false, false);
                URLSpan[] uRLSpanArr = (URLSpan[]) spannable.getSpans(0, charSequenceArr[0].length(), URLSpan.class);
                if (uRLSpanArr != null && uRLSpanArr.length > 0) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    for (int i24 = 0; i24 < uRLSpanArr.length; i24++) {
                        URLSpan uRLSpan = uRLSpanArr[i24];
                        if (!(uRLSpan instanceof gff) && !(uRLSpan instanceof hff) && !(uRLSpan instanceof tq4)) {
                            ?? tLObject10 = new TLObject();
                            tLObject10.offset = spanned.getSpanStart(uRLSpanArr[i24]);
                            tLObject10.length = Math.min(spanned.getSpanEnd(uRLSpanArr[i24]), charSequenceArr[0].length()) - tLObject10.offset;
                            tLObject10.url = uRLSpanArr[i24].getURL();
                            arrayList.add(tLObject10);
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
                        fec fecVar2 = (fec) arrayList.get(i25);
                        int i26 = fecVar2.offset;
                        if (!pm.D1(start, end, i26, fecVar2.length + i26) || (!(fecVar2 instanceof yec) && !(fecVar2 instanceof mec) && !(fecVar2 instanceof ffc) && !(fecVar2 instanceof cfc) && !(fecVar2 instanceof bfc))) {
                            i25++;
                        }
                    } else {
                        try {
                            z3 = WalletEngine2.isValidAddress(matcher.group());
                        } catch (Throwable th) {
                            qe4.g(th, true);
                            z3 = false;
                        }
                        if (z3) {
                            ?? tLObject11 = new TLObject();
                            tLObject11.offset = start;
                            tLObject11.length = end - start;
                            arrayList.add(tLObject11);
                        }
                    }
                }
            }
        }
        if (z2) {
            charSequence7 = m1(m1(m1(charSequence7, X1, arrayList, new qf6((byte) 13)), Y1, arrayList, new qf6((byte) 14)), Z1, arrayList, new qf6((byte) 15));
            if (z) {
                charSequence7 = m1(charSequence7, a2, arrayList, new qf6((byte) 16));
            }
        }
        while (charSequence7.length() > 0 && (charSequence7.charAt(0) == '\n' || charSequence7.charAt(0) == ' ')) {
            int i27 = 1;
            charSequence7 = charSequence7.subSequence(1, charSequence7.length());
            int i28 = 0;
            while (i28 < arrayList.size()) {
                fec fecVar3 = (fec) arrayList.get(i28);
                int i29 = fecVar3.offset;
                if (i29 == 0) {
                    fecVar3.length -= i27;
                }
                fecVar3.offset = Math.max(0, i29 - 1);
                i28++;
                i27 = 1;
            }
        }
        while (charSequence7.length() > 0 && (charSequence7.charAt(charSequence7.length() - 1) == '\n' || charSequence7.charAt(charSequence7.length() - 1) == ' ')) {
            charSequence7 = charSequence7.subSequence(0, charSequence7.length() - 1);
            for (int i30 = 0; i30 < arrayList.size(); i30++) {
                fec fecVar4 = (fec) arrayList.get(i30);
                if (fecVar4.offset + fecVar4.length > charSequence7.length()) {
                    fecVar4.length--;
                }
            }
        }
        charSequenceArr[0] = charSequence7;
        return arrayList;
    }

    public final void Z0(boolean r8, boolean r9, boolean r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw6.Z0(boolean, boolean, boolean, int):void");
    }

    public final void Z1(dpd dpdVar) {
        if (dpdVar != null && dpdVar.set != null) {
            getMessagesStorage().a.b(new xs6(this, dpdVar, (byte) 4));
            if (!this.N0) {
                this.N0 = true;
                getMessagesStorage().a.b(new rv6(this, (byte) 4));
            }
        }
    }

    public final long a0() {
        long j = 0;
        int i = 0;
        while (true) {
            ArrayList[] arrayListArr = this.w0;
            if (i < arrayListArr[0].size()) {
                rzc rzcVar = ((szc) arrayListArr[0].get(i)).set;
                if (!rzcVar.archived) {
                    j = s(j, rzcVar.id);
                }
                i++;
            } else {
                return j;
            }
        }
    }

    public final void a1(java.util.ArrayList r21, long r22, int r24, long r25, java.lang.Runnable r27, int r28, defpackage.uze r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw6.a1(java.util.ArrayList, long, int, long, java.lang.Runnable, int, uze):void");
    }

    public final boolean a2() {
        boolean[] zArr = this.b1;
        if ((!zArr[0] || this.R0 != 0 || !zArr[1]) && !this.k1 && !this.l1) {
            return false;
        }
        return true;
    }

    public final void b(dpd dpdVar) {
        int i;
        long j = dpdVar.set.id;
        bm6 bm6Var = this.M;
        if (bm6Var.h(j) < 0) {
            String str = dpdVar.set.short_name;
            ConcurrentHashMap concurrentHashMap = this.R;
            if (!concurrentHashMap.containsKey(str)) {
                rzc rzcVar = dpdVar.set;
                if (rzcVar.masks) {
                    i = 1;
                } else if (rzcVar.emojis) {
                    i = 5;
                } else {
                    i = 0;
                }
                ArrayList[] arrayListArr = this.K;
                arrayListArr[i].add(0, dpdVar);
                bm6Var.k(dpdVar.set.id, dpdVar);
                this.N.k(dpdVar.set.id, dpdVar);
                concurrentHashMap.put(dpdVar.set.short_name, dpdVar);
                bm6 bm6Var2 = new bm6();
                for (int i3 = 0; i3 < dpdVar.documents.size(); i3++) {
                    TLRPC.Document document = dpdVar.documents.get(i3);
                    bm6Var2.k(document.id, document);
                }
                for (int i4 = 0; i4 < dpdVar.packs.size(); i4++) {
                    qzc qzcVar = dpdVar.packs.get(i4);
                    String replace = qzcVar.emoticon.replace("️", "");
                    qzcVar.emoticon = replace;
                    ArrayList arrayList = (ArrayList) this.h0.get(replace);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        this.h0.put(qzcVar.emoticon, arrayList);
                    }
                    for (int i5 = 0; i5 < qzcVar.documents.size(); i5++) {
                        Long l = qzcVar.documents.get(i5);
                        if (this.g0.h(l.longValue()) < 0) {
                            this.g0.k(l.longValue(), qzcVar.emoticon);
                        }
                        TLRPC.Document document2 = (TLRPC.Document) bm6Var2.f(l.longValue());
                        if (document2 != null) {
                            arrayList.add(document2);
                        }
                    }
                }
                this.b0[i] = t(arrayListArr[i]);
                getNotificationCenter().k(ws7.z0, Integer.valueOf(i), Boolean.TRUE);
                d1(i, false, true);
            }
        }
    }

    public final dpd b0(rzc rzcVar) {
        rzc rzcVar2;
        dpd dpdVar = (dpd) this.M.f(rzcVar.id);
        if (dpdVar == null) {
            dpdVar = (dpd) this.Q.f(rzcVar.id);
            if (dpdVar != null && (rzcVar2 = dpdVar.set) != null) {
                if (rzcVar2.hash != rzcVar.hash) {
                    P0(rzcVar, false);
                }
                return dpdVar;
            }
            P0(rzcVar, true);
        }
        return dpdVar;
    }

    public final void b1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw6.b1():void");
    }

    public final void b2(java.lang.String r38, final long r39, final long r41, final int r43, final int r44, final long r45, boolean r47, final defpackage.s8d r48, final defpackage.iqb r49, final boolean r50, final defpackage.p99 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw6.b2(java.lang.String, long, long, int, int, long, boolean, s8d, iqb, boolean, p99):void");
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
        if ((this.m0.size() > getMessagesController().r4.l1.f() && !zhf.h(this.currentAccount).p()) || this.m0.size() > getMessagesController().r4.m1.f()) {
            getMessagesStorage().a.b(new ct6(this, (TLRPC.Document) of4.o(1, this.m0), (byte) 1));
            if (z) {
                pm.h3(new pt6(document, (byte) 2));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(document);
        B1(0, arrayList2, true, i, false);
    }

    public final void c1(boolean z) {
        if (!this.N1) {
            if (!this.O1 || z) {
                SharedPreferences l = vp1.l(new StringBuilder("saved_reactions_"), this.currentAccount, a.b, 0);
                this.K1.clear();
                this.K1.addAll(X0(l));
                this.N1 = true;
                this.O1 = true;
                ?? tLMethod = new TLMethod();
                tLMethod.hash = l.getLong("hash", 0L);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new zs6(this, l, (byte) 0));
            }
        }
    }

    public final void c2(boolean z, String str, yjf yjfVar) {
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
        getConnectionsManager().sendRequestTyped(z2, new mc((byte) 0), new my4(yjfVar, (byte) 2));
    }

    public final void d(int i, Object obj, TLRPC.Document document, int i3, boolean z) {
        ArrayList[] arrayListArr;
        int i4;
        TLRPC.Document document2;
        boolean z2;
        int i5;
        if (i != 3) {
            if (z77.H4(document) || z77.W2(document, true)) {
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
                int i7 = ws7.Y4;
                if (i == 2) {
                    if (z) {
                        ws7.e().k(i7, 0, document, 4);
                    } else {
                        if (arrayListArr[i].size() > getMessagesController().c3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ws7 e = ws7.e();
                        if (z2) {
                            i5 = 6;
                        } else {
                            i5 = 5;
                        }
                        e.k(i7, 0, document, Integer.valueOf(i5));
                    }
                    ?? tLMethod = new TLMethod();
                    d1c d1cVar = new d1c((byte) 0);
                    tLMethod.id = d1cVar;
                    d1cVar.id = document.id;
                    d1cVar.access_hash = document.access_hash;
                    byte[] bArr = document.file_reference;
                    d1cVar.file_reference = bArr;
                    if (bArr == null) {
                        d1cVar.file_reference = new byte[0];
                    }
                    tLMethod.unfave = z;
                    getConnectionsManager().sendRequest(tLMethod, new ub5(this, obj, tLMethod, (byte) 14));
                    i4 = getMessagesController().c3;
                } else {
                    if (i == 0 && z) {
                        ws7.e().k(i7, 0, document, 3);
                        ?? tLMethod2 = new TLMethod();
                        d1c d1cVar2 = new d1c((byte) 0);
                        tLMethod2.id = d1cVar2;
                        d1cVar2.id = document.id;
                        d1cVar2.access_hash = document.access_hash;
                        byte[] bArr2 = document.file_reference;
                        d1cVar2.file_reference = bArr2;
                        if (bArr2 == null) {
                            d1cVar2.file_reference = new byte[0];
                        }
                        tLMethod2.unsave = true;
                        getConnectionsManager().sendRequest(tLMethod2, new ub5(this, obj, tLMethod2, (byte) 15));
                    }
                    i4 = getMessagesController().b3;
                }
                if (arrayListArr[i].size() > i4 || z) {
                    if (z) {
                        document2 = document;
                    } else {
                        document2 = (TLRPC.Document) of4.o(1, arrayListArr[i]);
                    }
                    getMessagesStorage().a.b(new he4(this, i, document2, (byte) 6));
                }
                if (!z) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(document);
                    B1(i, arrayList, false, i3, false);
                }
                if (i == 2 || (i == 0 && z)) {
                    getNotificationCenter().k(ws7.Z0, Boolean.FALSE, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d1(int i, boolean z, boolean z2) {
        e1(i, z, z2, false, null);
    }

    public final aw6 d2(boolean z, String str, String str2, yjf yjfVar, boolean z2) {
        aw6 aw6Var = new aw6(str, str2, z);
        bw6 bw6Var = (bw6) this.W1.get(aw6Var);
        if (bw6Var == null || (bw6Var.b != null && z2)) {
            HashMap hashMap = this.V1;
            if (!hashMap.containsKey(aw6Var)) {
                hashMap.put(aw6Var, 0);
                e0(this.currentAccount).X(new String[]{str}, str2, true, new zu(this, aw6Var, bw6Var, yjfVar, (byte) 15), false);
                return aw6Var;
            }
        }
        if (bw6Var != null) {
            yjfVar.a(bw6Var.a);
            return aw6Var;
        }
        yjfVar.a(new ArrayList());
        return aw6Var;
    }

    public final void e1(int i, boolean z, boolean z2, boolean z3, yjf yjfVar) {
        TLMethod<?> tLMethod;
        boolean[] zArr = this.Z;
        if (zArr[i]) {
            if (z3) {
                this.Y[i] = new vs1(this, i, z2, yjfVar);
                return;
            } else if (yjfVar != null) {
                yjfVar.a(null);
                return;
            } else {
                return;
            }
        }
        char c = 1;
        ArrayList[] arrayListArr = this.w0;
        if (i == 3) {
            if (arrayListArr[0].isEmpty() || !getMessagesController().r3) {
                if (yjfVar != null) {
                    yjfVar.a(null);
                    return;
                }
                return;
            }
        } else if (i == 6) {
            if (arrayListArr[1].isEmpty() || !getMessagesController().r3) {
                if (yjfVar != null) {
                    yjfVar.a(null);
                    return;
                }
                return;
            }
        } else if (i != 4) {
            G0(i, z);
        }
        zArr[i] = true;
        if (z) {
            getMessagesStorage().a.b(new t85(this, i, yjfVar, (byte) 8));
        } else if (i != 3 && i != 6) {
            if (i == 4) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.stickerset = new TLObject();
                getConnectionsManager().sendRequest(tLMethod2, new ue7(this, i, yjfVar, (byte) 9));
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
            getConnectionsManager().sendRequest(tLMethod, new ai(this, i, yjfVar, j, (byte) 3));
        } else {
            if (i != 6) {
                c = 0;
            }
            zkd zkdVar = new zkd();
            zkdVar.hash2 = this.t0[c];
            int size = arrayListArr[c].size();
            for (int i3 = 0; i3 < size; i3++) {
                zkdVar.sets.add(((szc) arrayListArr[c].get(i3)).set);
            }
            u1(i, zkdVar, new ap0(yjfVar, (byte) 6));
        }
    }

    public final void e2(String str) {
        gg7.w1(this.currentAccount).e4.edit().putString("reaction_on_double_tap", str).apply();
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
                    getMessagesStorage().a.b(new bv6(this, str, z, (byte) 0));
                    return;
                }
                ?? tLMethod = new TLMethod();
                if (Objects.equals(getUserConfig().f0, str)) {
                    tLMethod.stickerset = new TLObject();
                } else if (z) {
                    ?? tLObject = new TLObject();
                    tLObject.emoticon = str;
                    tLMethod.stickerset = tLObject;
                } else {
                    ?? tLObject2 = new TLObject();
                    tLObject2.short_name = str;
                    tLMethod.stickerset = tLObject2;
                }
                getConnectionsManager().sendRequest(tLMethod, new vj1(this, str, z, (byte) 6));
            }
        }
    }

    public final void f2(float f, float f3, long j, long j3) {
        xv6 V = V(j, j3);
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
        if (!z && !nth.B(j)) {
            ace aceVar = new ace();
            if (i == 0) {
                aceVar.filters.add(new TLObject());
            } else if (i == 1) {
                aceVar.filters.add(new TLObject());
            } else if (i == 2) {
                aceVar.filters.add(new TLObject());
            } else if (i == 3) {
                aceVar.filters.add(new TLObject());
            } else if (i == 4) {
                aceVar.filters.add(new TLObject());
            } else if (i == 5) {
                aceVar.filters.add(new TLObject());
            } else if (i == 8) {
                aceVar.filters.add(new TLObject());
            }
            if (j3 != 0) {
                if (j == getUserConfig().e()) {
                    aceVar.saved_peer_id = getMessagesController().n1(j3);
                    aceVar.flags |= 4;
                } else {
                    aceVar.top_msg_id = (int) j3;
                    aceVar.flags |= 1;
                }
            }
            aceVar.peer = getMessagesController().n1(j);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(aceVar, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, jxb jxbVar) {
                    if (tLObject instanceof Vector) {
                        Vector vector = (Vector) tLObject;
                        if (!vector.objects.isEmpty()) {
                            pm.h3(new zt6(cw6.this, j, false, ((uod) vector.objects.get(0)).count, i, 0, j3, i3));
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
                cw6 cw6Var;
                int i6 = i3;
                long j5 = j3;
                int i7 = (j5 > 0L ? 1 : (j5 == 0L ? 0 : -1));
                cw6 cw6Var2 = cw6.this;
                long j6 = j;
                byte b = i;
                try {
                    if (i7 != 0) {
                        SQLiteDatabase sQLiteDatabase = cw6Var2.getMessagesStorage().b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT count, old FROM media_counts_topics WHERE uid = " + j6 + " AND topic_id = " + j5 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = cw6Var2.getMessagesStorage().b;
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
                    if (i4 == -1 && nth.B(j6)) {
                        SQLiteCursor queryFinalized2 = cw6Var2.getMessagesStorage().b.queryFinalized("SELECT COUNT(mid) FROM media_v4 WHERE uid = " + j6 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                        if (queryFinalized2.next()) {
                            i4 = queryFinalized2.intValue(0);
                        }
                        int i8 = i4;
                        queryFinalized2.dispose();
                        if (i8 != -1) {
                            j4 = j5;
                            cw6Var2.M1(b, i8, j6, j4);
                            cw6Var = cw6Var2;
                        } else {
                            j4 = j5;
                            cw6Var = cw6Var2;
                        }
                        i4 = i8;
                    } else {
                        j4 = j5;
                        cw6Var = cw6Var2;
                    }
                    z2 = true;
                } catch (Exception e) {
                    e = e;
                    z2 = true;
                }
                try {
                    pm.h3(new zt6(cw6Var, j6, true, i4, b, i5, j4, i6));
                } catch (Exception e3) {
                    e = e3;
                    qe4.g(e, z2);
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
            ws7 notificationCenter = getNotificationCenter();
            if (z) {
                i = ws7.C0;
            } else {
                i = ws7.B0;
            }
            notificationCenter.k(i, new Object[0]);
            L1(z, arrayListArr2[z ? 1 : 0], arrayListArr[z ? 1 : 0], this.u0[z ? 1 : 0], jArr[z ? 1 : 0], this.v0);
            if (z2) {
                getConnectionsManager().sendRequest(new dde(), new mf1((byte) 2));
            }
        }
    }

    public final void g2(wf0 wf0Var, String str, String str2, String str3) {
        ?? tLObject = new TLObject();
        tLObject.short_name = str;
        e0(this.currentAccount).n0(tLObject, 0, false, false, new av6(str2, wf0Var, str3, (byte) 1));
    }

    public final void h0(long j, int i, long j3) {
        getMessagesStorage().a.b(new i50(this, j3, j, i, (byte) 3));
    }

    public final void h1(long j) {
        if (this.y0[0].contains(Long.valueOf(j))) {
            ArrayList[] arrayListArr = this.z0;
            if (!arrayListArr[0].contains(Long.valueOf(j))) {
                arrayListArr[0].add(Long.valueOf(j));
                dde ddeVar = new dde();
                ddeVar.id.add(Long.valueOf(j));
                getConnectionsManager().sendRequest(ddeVar, new mf1((byte) 2));
                pm.i3(new cu6(this, j, (byte) 2), 1000L);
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
        xv6 V = V(j, j3);
        if (V != null && V.c != z) {
            V.c = z;
            Context context = a.b;
            SharedPreferences.Editor edit = context.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).edit();
            edit.putString(Objects.hash(Long.valueOf(j), Long.valueOf(j3)) + "", V.toString()).apply();
        }
    }

    public final Integer j0(boolean z) {
        gkd gkdVar;
        ArrayList<rpc> arrayList;
        double d;
        int i;
        double d3;
        zt8 zt8Var;
        yt8 yt8Var;
        yt8 yt8Var2;
        double d4;
        int i3;
        zt8 zt8Var2;
        yt8 yt8Var3;
        if ((z && (!wj0.h().j() || wj0.h().e == null)) || (gkdVar = this.H) == null) {
            return null;
        }
        ArrayList<rpc> arrayList2 = gkdVar.period_options;
        int size = arrayList2.size();
        int i4 = 0;
        double d5 = 0.0d;
        boolean z2 = false;
        int i5 = 0;
        while (i5 < size) {
            rpc rpcVar = arrayList2.get(i5);
            i5++;
            rpc rpcVar2 = rpcVar;
            if (z) {
                if (rpcVar2.current) {
                    yt8Var2 = null;
                    if (Objects.equals(rpcVar2.transaction.replaceAll("^(.*?)(?:\\.\\.\\d*|)$", "$1"), wj0.h().e)) {
                        if (n21.b() && (zt8Var2 = wj0.l) != null) {
                            ArrayList arrayList3 = zt8Var2.h;
                            int size2 = arrayList3.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size2) {
                                    Object obj = arrayList3.get(i6);
                                    i6++;
                                    yt8Var3 = (yt8) obj;
                                    String str = ((xt8) yt8Var3.b.a.get(0)).d;
                                    int i7 = rpcVar2.months;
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
                                    yt8Var3 = yt8Var2;
                                    break;
                                }
                            }
                            if (yt8Var3 == null) {
                                d4 = rpcVar2.amount;
                                i3 = rpcVar2.months;
                            } else {
                                d4 = ((xt8) yt8Var3.b.a.get(0)).b;
                                i3 = rpcVar2.months;
                            }
                        } else {
                            d4 = rpcVar2.amount;
                            i3 = rpcVar2.months;
                        }
                        d5 = d4 / i3;
                        z2 = true;
                    }
                }
            } else {
                yt8Var2 = null;
                if (rpcVar2.months == 1) {
                    if (n21.b()) {
                    }
                    d4 = rpcVar2.amount;
                    i3 = rpcVar2.months;
                    d5 = d4 / i3;
                    z2 = true;
                }
            }
        }
        ArrayList<rpc> arrayList4 = this.H.period_options;
        int size3 = arrayList4.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size3) {
            rpc rpcVar3 = arrayList4.get(i9);
            i9++;
            rpc rpcVar4 = rpcVar3;
            if (z2 && rpcVar4.months == 12) {
                if (!n21.b() && (zt8Var = wj0.l) != null) {
                    ArrayList arrayList5 = zt8Var.h;
                    int size4 = arrayList5.size();
                    int i10 = i4;
                    while (true) {
                        if (i10 < size4) {
                            Object obj2 = arrayList5.get(i10);
                            i10++;
                            yt8Var = (yt8) obj2;
                            String str2 = ((xt8) yt8Var.b.a.get(i4)).d;
                            int i11 = rpcVar4.months;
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
                            yt8Var = null;
                            break;
                        }
                    }
                    if (yt8Var == null) {
                        d3 = rpcVar4.amount / rpcVar4.months;
                        i4 = 0;
                        i8 = (int) ((1.0d - (d3 / d5)) * 100.0d);
                    } else {
                        i4 = 0;
                        d = ((xt8) yt8Var.b.a.get(0)).b;
                        i = rpcVar4.months;
                    }
                } else {
                    arrayList = arrayList4;
                    d = rpcVar4.amount;
                    i = rpcVar4.months;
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
                if (((dpd) u0.get(i3)).set.id == j) {
                    u0.remove(i3);
                    u0.add(0, (dpd) u0.get(i3));
                    getNotificationCenter().k(ws7.z0, Integer.valueOf(i), Boolean.FALSE);
                    return;
                }
            }
        }
    }

    public final void k2(final android.content.Context r22, final org.telegram.tgnet.TLObject r23, final org.telegram.tgnet.TLRPC.Document r24, final int r25, final org.telegram.ui.ActionBar.e r26, final android.widget.FrameLayout r27, final boolean r28, boolean r29, final java.lang.Runnable r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw6.k2(android.content.Context, org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$Document, int, org.telegram.ui.ActionBar.e, android.widget.FrameLayout, boolean, boolean, java.lang.Runnable, boolean):void");
    }

    public final SharedPreferences l() {
        if (this.v1 == null) {
            SharedPreferences l = vp1.l(new StringBuilder("ai_chat_styles"), this.currentAccount, a.b, 0);
            this.v1 = l;
            for (Map.Entry<String, ?> entry : l.getAll().entrySet()) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.w((String) entry.getValue()));
                    kzb a = kzb.a(serializedData, serializedData.readInt32(true), true);
                    serializedData.cleanup();
                    if (a != null) {
                        this.u1.k(Utilities.B(entry.getKey()).longValue(), a);
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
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
        pq9 pq9Var = this.D0;
        ArrayList arrayList = pq9Var.e;
        boolean z2 = true;
        if (z) {
            int i = 0;
            while (true) {
                if (i < arrayList.size()) {
                    if (((oq9) arrayList.get(i)).d && str.equals(((oq9) arrayList.get(i)).b)) {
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
                    if (((oq9) arrayList.get(i3)).d && str.equals(((oq9) arrayList.get(i3)).b)) {
                        ((oq9) arrayList.get(i3)).d = false;
                        ((oq9) arrayList.get(i3)).a = document;
                        break;
                    }
                    i3++;
                } else {
                    z2 = false;
                    break;
                }
            }
            if (z2) {
                pq9Var.h();
            }
        }
        if (z2) {
            ws7.f(pq9Var.c).k(ws7.n5, new Object[0]);
        }
    }

    public final void l2(final Context context, int i, final e eVar, final FrameLayout frameLayout, final boolean z, final TLObject tLObject, final rzc rzcVar, final TLRPC.Document document, final int i3, final boolean z2) {
        boolean z3;
        ?? tLObject2 = new TLObject();
        tLObject2.access_hash = rzcVar.access_hash;
        long j = rzcVar.id;
        tLObject2.id = j;
        if (i != 0) {
            ?? tLMethod = new TLMethod();
            tLMethod.stickerset = tLObject2;
            if (i == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            tLMethod.archived = z3;
            i1(rzcVar.id, true);
            getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject3, final jxb jxbVar) {
                    final cw6 cw6Var = cw6.this;
                    final rzc rzcVar2 = rzcVar;
                    final e eVar2 = eVar;
                    final boolean z4 = z;
                    final byte b = i3;
                    final boolean z5 = z2;
                    final FrameLayout frameLayout2 = frameLayout;
                    final Context context2 = context;
                    final TLObject tLObject4 = tLObject;
                    final TLRPC.Document document2 = document;
                    pm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            cw6 cw6Var2 = cw6.this;
                            bm6 bm6Var = cw6Var2.X;
                            rzc rzcVar3 = rzcVar2;
                            bm6Var.l(rzcVar3.id);
                            TLObject tLObject5 = tLObject3;
                            boolean z6 = tLObject5 instanceof fpd;
                            e eVar3 = eVar2;
                            byte b3 = b;
                            if (z6) {
                                cw6Var2.E1(eVar3, z4, b3, (fpd) tLObject5);
                            }
                            cw6Var2.e1(b3, false, false, true, new zu6(cw6Var2, rzcVar3, (byte) 1));
                            if (jxbVar == null && z5) {
                                FrameLayout frameLayout3 = frameLayout2;
                                Context context3 = context2;
                                TLObject tLObject6 = tLObject4;
                                TLRPC.Document document3 = document2;
                                if (frameLayout3 != null) {
                                    c41.f(frameLayout3, new f6b(context3, tLObject6, 1, 2, document3, eVar3.getResourceProvider()), 1500).j();
                                } else if (eVar3 != null) {
                                    c41.g(eVar3, new f6b(context3, tLObject6, 1, 2, document3, eVar3.getResourceProvider()), 1500).j();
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
        tLMethod2.stickerset = tLObject2;
        getConnectionsManager().sendRequest(tLMethod2, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject3, jxb jxbVar) {
                pm.h3(new he4(cw6.this, rzcVar, i3, (byte) 8));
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

    public final void m2(int r9, long r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw6.m2(int, long):void");
    }

    public final ArrayList n(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, boolean z, boolean z2) {
        boolean z3;
        if (arrayList.isEmpty()) {
            return null;
        }
        bm6 bm6Var = new bm6();
        for (int i = 0; i < arrayList2.size(); i++) {
            s8d s8dVar = (s8d) arrayList2.get(i);
            bm6Var.k(s8dVar.id, s8dVar);
        }
        bm6 bm6Var2 = new bm6();
        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
            iqb iqbVar = (iqb) arrayList3.get(i3);
            bm6Var2.k(iqbVar.id, iqbVar);
        }
        ArrayList arrayList4 = new ArrayList();
        if (z2) {
            pm.h3(new gi(this, arrayList2, z, arrayList3, (byte) 24));
            int size = arrayList.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size) {
                fac facVar = (fac) arrayList.get(i5);
                if ((z77.s1(facVar) instanceof rfc) || (z77.s1(facVar) instanceof fgc)) {
                    i4++;
                }
                bm6 bm6Var3 = bm6Var2;
                int i6 = i4;
                int i7 = this.currentAccount;
                if (i6 < 30) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                arrayList4.add(new z77(i7, facVar, bm6Var, bm6Var3, false, z3));
                i5++;
                bm6Var2 = bm6Var3;
                i4 = i6;
            }
            return arrayList4;
        }
        pm.h3(new eu6(this, arrayList2, z, arrayList3, arrayList, arrayList4, bm6Var, bm6Var2, (byte) 0));
        return null;
    }

    public final defpackage.dpd n0(final defpackage.q6c r11, final java.lang.Integer r12, final boolean r13, boolean r14, final defpackage.yjf r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw6.n0(q6c, java.lang.Integer, boolean, boolean, yjf):dpd");
    }

    public final void n1() {
        ArrayList arrayList = this.h;
        if (arrayList != null && !this.y && a3i.e(8200) && this.currentAccount == zhf.w0) {
            this.y = true;
            ArrayList arrayList2 = new ArrayList(arrayList);
            int min = Math.min(arrayList2.size(), 10);
            for (int i = 0; i < min; i++) {
                blb blbVar = (blb) arrayList2.get(i);
                o1(tq5.c(blbVar.activate_animation), 0);
                o1(tq5.c(blbVar.appear_animation), 0);
            }
            for (int i3 = 0; i3 < min; i3++) {
                o1(tq5.c(((blb) arrayList2.get(i3)).effect_animation), 0);
            }
        }
    }

    public final void n2(long j, e2d e2dVar) {
        qlb qlbVar = (qlb) this.B1.get(e2dVar.bot_id + "_" + j);
        if (qlbVar != null) {
            qlbVar.commands = e2dVar.commands;
            getNotificationCenter().k(ws7.F0, qlbVar, 0);
        }
        getMessagesStorage().a.b(new ag6(this, e2dVar, j, (byte) 3));
    }

    public final void o(ArrayList arrayList, bm6 bm6Var, ArrayList arrayList2, ArrayList arrayList3, long j, boolean z) {
        bm6 bm6Var2 = new bm6();
        for (int i = 0; i < arrayList2.size(); i++) {
            s8d s8dVar = (s8d) arrayList2.get(i);
            bm6Var2.k(s8dVar.id, s8dVar);
        }
        bm6 bm6Var3 = new bm6();
        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
            iqb iqbVar = (iqb) arrayList3.get(i3);
            bm6Var3.k(iqbVar.id, iqbVar);
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList4.add(new z77(this.currentAccount, (fac) arrayList.get(i4), bm6Var2, bm6Var3, false, false));
        }
        pm.h3(new zt0(this, arrayList2, z, arrayList3, arrayList4, bm6Var, j));
    }

    public final dpd o0(q6c q6cVar, boolean z) {
        return n0(q6cVar, null, z, false, null);
    }

    public final void o1(tq5 tq5Var, int i) {
        getFileLoader().Y(tq5Var, null, null, i, 11);
    }

    public final void o2() {
        z77 z77Var;
        ArrayList arrayList = this.c1;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.d1;
            z77 z77Var2 = null;
            if (i >= arrayList3.size()) {
                break;
            }
            z77 z77Var3 = (z77) arrayList3.get(i);
            if ((!z77Var3.L2() || z77Var3.W2) && !hashSet.contains(Integer.valueOf(z77Var3.j1()))) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList2.size()) {
                        break;
                    } else if (((z77) arrayList2.get(i3)).j1() == z77Var3.j1()) {
                        z77Var2 = (z77) arrayList2.get(i3);
                        break;
                    } else {
                        i3++;
                    }
                }
                if (z77Var2 != null) {
                    z77Var3.O(z77Var2);
                    z77Var3.z0 = z77Var2.z0;
                    z77Var3.y0 = z77Var2.y0;
                }
                z77Var3.p2 = true;
                arrayList.add(z77Var3);
                hashSet.add(Integer.valueOf(z77Var3.j1()));
            }
            i++;
        }
        for (int i4 = 0; i4 < this.e1.size(); i4++) {
            z77 z77Var4 = (z77) this.e1.get(i4);
            if (!hashSet.contains(Integer.valueOf(z77Var4.j1()))) {
                int i5 = 0;
                while (true) {
                    if (i5 < arrayList2.size()) {
                        if (((z77) arrayList2.get(i5)).j1() == z77Var4.j1()) {
                            z77Var = (z77) arrayList2.get(i5);
                            break;
                        }
                        i5++;
                    } else {
                        z77Var = null;
                        break;
                    }
                }
                if (z77Var != null) {
                    z77Var4.O(z77Var);
                    z77Var4.z0 = z77Var.z0;
                    z77Var4.y0 = z77Var.y0;
                }
                z77Var4.p2 = true;
                arrayList.add(z77Var4);
                hashSet.add(Integer.valueOf(z77Var4.j1()));
            }
        }
    }

    public final void p() {
        int h = bna.h(a.b) - 2;
        if (h <= 0) {
            h = 5;
        }
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        if (oia.q.length() <= 0) {
            for (int i = 0; i < this.m1.size(); i++) {
                arrayList.add((v1d) this.m1.get(i));
                if (arrayList.size() == h - 2) {
                    break;
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 30) {
            z = true;
        }
        Utilities.e.b(new pv6(this, z, arrayList, (byte) 1));
    }

    public final dpd p0(String str) {
        return (dpd) this.U.get(str);
    }

    public final void p2(String str) {
        HashMap hashMap = this.d0;
        if (hashMap.containsKey(str)) {
            return;
        }
        hashMap.put(str, new qq9(str, this.currentAccount));
        pq9 pq9Var = this.D0;
        pq9Var.getClass();
        ?? obj = new Object();
        obj.b = str;
        int i = pq9Var.d;
        pq9Var.d = i + 1;
        obj.c = i;
        obj.d = true;
        pq9Var.e.add(obj);
    }

    public final dpd q0(long j) {
        return (dpd) this.M.f(j);
    }

    public final void q1() {
        ArrayList[] arrayListArr = this.j0;
        if (arrayListArr[3].isEmpty()) {
            return;
        }
        ArrayList arrayList = arrayListArr[3];
        this.C0 = (TLRPC.Document) arrayList.get(Utilities.b.nextInt(arrayList.size()));
        getFileLoader().Y(tq5.c(this.C0), this.C0, null, 0, 1);
    }

    public final void q2(fac facVar) {
        r2(facVar, false);
    }

    public final long r(ArrayList arrayList, boolean z) {
        long j = 0;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                rzc rzcVar = ((szc) arrayList.get(i)).set;
                if (!rzcVar.archived) {
                    j = s(j, rzcVar.id);
                    if (this.y0[z ? 1 : 0].contains(Long.valueOf(rzcVar.id))) {
                        j = s(j, 1L);
                    }
                }
            }
        }
        return j;
    }

    public final dpd r0(String str) {
        if (str == null) {
            return null;
        }
        return (dpd) this.R.get(str.toLowerCase());
    }

    public final void r1() {
        int i;
        boolean z = this.G0;
        ArrayList arrayList = this.F0;
        if (!z && arrayList.isEmpty()) {
            ?? tLMethod = new TLMethod();
            tLMethod.emoticon = wx3.c("⭐").concat(wx3.c("⭐"));
            tLMethod.hash = 0L;
            this.G0 = true;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ys6(this, (byte) 3));
            return;
        }
        for (int i3 = 0; i3 < Math.min(arrayList.size(), 3); i3++) {
            if (i3 == 2) {
                i = arrayList.size() - 1;
            } else {
                i = i3;
            }
            TLRPC.Document document = (TLRPC.Document) arrayList.get(i);
            if (z77.k4(document)) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.C1 = false;
                imageReceiver.b0(tq5.c(document), null, null, "webp", null, 1);
                sq5.z().J(imageReceiver, null);
                ImageReceiver imageReceiver2 = new ImageReceiver(null);
                imageReceiver2.C1 = false;
                imageReceiver2.Z(tq5.b(z77.K1(document), document), null, null, null, "tgs", null, 1);
                sq5.z().J(imageReceiver2, null);
            }
        }
    }

    public final void r2(fac facVar, boolean z) {
        if (facVar != null) {
            TLRPC.Document J0 = z77.J0(facVar);
            String str = null;
            if (J0 != null) {
                int i = 0;
                while (true) {
                    if (i >= J0.attributes.size()) {
                        break;
                    }
                    jvb jvbVar = J0.attributes.get(i);
                    if (jvbVar instanceof pvb) {
                        q6c q6cVar = jvbVar.stickerset;
                        if (!(q6cVar instanceof z6c)) {
                            str = q6cVar.short_name;
                        }
                    } else {
                        i++;
                    }
                }
            }
            if (!TextUtils.isEmpty(str)) {
                dpd dpdVar = (dpd) this.R.get(str);
                if (dpdVar != null) {
                    int size = dpdVar.documents.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        TLRPC.Document document = dpdVar.documents.get(i3);
                        if (document.id == J0.id && document.dc_id == J0.dc_id) {
                            facVar.stickerVerified = 1;
                            return;
                        }
                    }
                } else if (z) {
                    pm.h3(new dk6(this, facVar, str, (byte) 13));
                } else {
                    s2(facVar, str);
                }
            }
        }
    }

    public final void s1(szc szcVar) {
        rzc rzcVar;
        TLRPC.PhotoSize y;
        String str;
        if (szcVar != null && (rzcVar = szcVar.set) != null && (y = le4.y(rzcVar.thumbs, 90, false, null, false)) != null) {
            TLRPC.Document document = szcVar.cover;
            if (document == null) {
                if (!szcVar.covers.isEmpty()) {
                    document = szcVar.covers.get(0);
                } else {
                    return;
                }
            }
            tq5 k = tq5.k(y, document, szcVar.set.thumb_version);
            if (k != null) {
                if (k.p == 1) {
                    str = "tgs";
                } else {
                    str = "webp";
                }
                getFileLoader().Y(k, szcVar, str, 3, 1);
            }
        }
    }

    public final void s2(fac facVar, String str) {
        HashMap hashMap = this.e0;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(facVar);
        ?? tLMethod = new TLMethod();
        tLMethod.stickerset = z77.n1(facVar);
        getConnectionsManager().sendRequest(tLMethod, new tt6(this, str, (byte) 0));
    }

    public final String t0(long j) {
        dpd dpdVar = (dpd) this.M.f(j);
        if (dpdVar != null) {
            return dpdVar.set.short_name;
        }
        bm6[] bm6VarArr = this.x0;
        szc szcVar = (szc) bm6VarArr[0].f(j);
        if (szcVar != null) {
            return szcVar.set.short_name;
        }
        szc szcVar2 = (szc) bm6VarArr[1].f(j);
        if (szcVar2 != null) {
            return szcVar2.set.short_name;
        }
        return null;
    }

    public final void t1(dpd dpdVar) {
        rzc rzcVar;
        TLRPC.PhotoSize y;
        ArrayList<TLRPC.Document> arrayList;
        tq5 k;
        String str;
        if (dpdVar != null && (rzcVar = dpdVar.set) != null && (y = le4.y(rzcVar.thumbs, 90, false, null, false)) != null && (arrayList = dpdVar.documents) != null && !arrayList.isEmpty() && (k = tq5.k(y, arrayList.get(0), dpdVar.set.thumb_version)) != null) {
            if (k.p == 1) {
                str = "tgs";
            } else {
                str = "webp";
            }
            getFileLoader().Y(k, dpdVar, str, 3, 1);
        }
    }

    public final ArrayList u0(int i) {
        ArrayList[] arrayListArr = this.K;
        if (i == 3) {
            return arrayListArr[2];
        }
        return arrayListArr[i];
    }

    public final void u1(int i, zkd zkdVar, Runnable runnable) {
        final bm6 bm6Var;
        final zkd zkdVar2;
        final int i3;
        final ArrayList arrayList = new ArrayList();
        if (zkdVar.sets.isEmpty()) {
            C1(i, arrayList, false, (int) (System.currentTimeMillis() / 1000), zkdVar.hash2, runnable);
            return;
        }
        cw6 cw6Var = this;
        int i4 = i;
        bm6 bm6Var2 = new bm6();
        int i5 = 0;
        while (i5 < zkdVar.sets.size()) {
            final rzc rzcVar = zkdVar.sets.get(i5);
            dpd dpdVar = (dpd) cw6Var.M.f(rzcVar.id);
            if (dpdVar != null) {
                rzc rzcVar2 = dpdVar.set;
                if (rzcVar2.hash == rzcVar.hash) {
                    rzcVar2.archived = rzcVar.archived;
                    rzcVar2.installed = rzcVar.installed;
                    rzcVar2.official = rzcVar.official;
                    bm6Var2.k(rzcVar2.id, dpdVar);
                    arrayList.add(dpdVar);
                    if (bm6Var2.m() == zkdVar.sets.size()) {
                        cw6Var.C1(i4, arrayList, false, (int) (System.currentTimeMillis() / 1000), zkdVar.hash2, null);
                    }
                    bm6Var = bm6Var2;
                    zkdVar2 = zkdVar;
                    i3 = i5;
                    i5 = i3 + 1;
                    bm6Var2 = bm6Var;
                    zkdVar = zkdVar2;
                }
            }
            arrayList.add(null);
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLMethod.stickerset = tLObject;
            tLObject.id = rzcVar.id;
            tLObject.access_hash = rzcVar.access_hash;
            ConnectionsManager connectionsManager = cw6Var.getConnectionsManager();
            final int i6 = i4;
            final cw6 cw6Var2 = cw6Var;
            bm6Var = bm6Var2;
            zkdVar2 = zkdVar;
            i3 = i5;
            RequestDelegate requestDelegate = new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject2, jxb jxbVar) {
                    pm.h3(new wm3(cw6.this, tLObject2, arrayList, i3, bm6Var, rzcVar, zkdVar2, i6));
                }
            };
            cw6Var = cw6Var2;
            i4 = i6;
            connectionsManager.sendRequest(tLMethod, requestDelegate);
            i5 = i3 + 1;
            bm6Var2 = bm6Var;
            zkdVar = zkdVar2;
        }
        runnable.run();
    }

    public final boolean v() {
        if (this.a0[0] && this.K[0].size() < 5 && this.j0[2].isEmpty()) {
            return false;
        }
        return true;
    }

    public final void v1(String str, boolean z, dpd dpdVar, boolean z2, int i) {
        pm.h3(new ut6(this, str, (byte) 5));
        Utilities.d.b(new mv6(this, z2, dpdVar, i, str, z));
    }

    public final void w0(long j) {
        x0(j, true);
    }

    public final void w1(final boolean z, final ArrayList arrayList, final ArrayList arrayList2, final boolean z2, final boolean z3, final int i, final long j) {
        pm.h3(new bt6(this, z, (byte) 1));
        Utilities.d.b(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.dv6.run():void");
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
            dpd r0 = r0(str);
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
            tLMethod.stickerset = new TLObject();
            getConnectionsManager().sendRequest(tLMethod, new ys6(this, (byte) 0));
        }
        getMessagesController().G0();
    }

    public final void x0(long j, boolean z) {
        int i;
        int i3;
        ArrayList arrayList;
        v1d v1dVar;
        int i4;
        if (!getUserConfig().Z) {
            return;
        }
        zhf userConfig = getUserConfig();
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
                v1dVar = (v1d) arrayList.get(i6);
                if (v1dVar.peer.user_id == j) {
                    break;
                }
                i6++;
            } else {
                v1dVar = 0;
                break;
            }
        }
        if (v1dVar == 0) {
            v1dVar = new TLObject();
            ?? tLObject = new TLObject();
            v1dVar.peer = tLObject;
            tLObject.user_id = j;
            arrayList.add(v1dVar);
        }
        v1dVar.rating = Math.exp(i3 / getMessagesController().X2) + v1dVar.rating;
        Collections.sort(arrayList, new ic6((byte) 10));
        if (arrayList.size() > 20) {
            of4.w(1, arrayList);
        }
        if (z) {
            i5 = 3;
        }
        getMessagesStorage().a.b(new uu6(this, j, i5, v1dVar.rating));
        ws7 notificationCenter = getNotificationCenter();
        if (z) {
            i4 = ws7.W0;
        } else {
            i4 = ws7.V0;
        }
        notificationCenter.k(i4, new Object[0]);
    }

    public final void x1(final pnd pndVar, final long j, int i, int i3, final int i4, final int i5, long j3, final int i6, final int i7, final boolean z, final int i8) {
        long j4;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z2;
        ArrayList<fac> arrayList;
        int i13;
        if (n21.a) {
            ArrayList<fac> arrayList2 = pndVar.messages;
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
            os2.w(sb, i9, " max_id=", i10, " min_id=");
            i11 = i5;
            os2.w(sb, i4, " type = ", i11, " cache = ");
            i12 = i7;
            os2.w(sb, i6, " classGuid = ", i12, " topReached=");
            z2 = z;
            sb.append(z2);
            qe4.b(sb.toString());
        } else {
            j4 = j;
            i9 = i;
            i10 = i3;
            i11 = i5;
            i12 = i7;
            z2 = z;
        }
        if (i6 != 0 && (arrayList = pndVar.messages) != null && (((arrayList.isEmpty() && i4 == 0) || (pndVar.messages.size() <= 1 && i4 != 0)) && !nth.B(j4))) {
            if (i6 == 2) {
                return;
            }
            R0(j, i9, i10, i4, i11, j3, 0, i12, i8, null, null);
            return;
        }
        if (i6 == 0) {
            sq5.T(pndVar.messages);
            getMessagesStorage().s1(pndVar.users, pndVar.chats, true, true);
            getMessagesStorage().a.b(new ou6(this, i4, pndVar.messages, z2, j, i3, i5, j3));
        }
        Utilities.g.b(new Runnable() {
            @Override
            public final void run() {
                pnd pndVar2;
                cw6 cw6Var;
                bm6 bm6Var = new bm6();
                int i14 = 0;
                while (true) {
                    pndVar2 = pndVar;
                    if (i14 >= pndVar2.users.size()) {
                        break;
                    }
                    s8d s8dVar = pndVar2.users.get(i14);
                    bm6Var.k(s8dVar.id, s8dVar);
                    i14++;
                }
                ArrayList arrayList3 = new ArrayList();
                int i15 = 0;
                while (true) {
                    int size = pndVar2.messages.size();
                    cw6Var = cw6.this;
                    if (i15 >= size) {
                        break;
                    }
                    z77 z77Var = new z77(cw6Var.currentAccount, pndVar2.messages.get(i15), bm6Var, (bm6) null, true, false);
                    z77Var.R();
                    arrayList3.add(z77Var);
                    i15++;
                }
                cw6Var.getFileLoader().m(arrayList3);
                boolean z3 = i6;
                long j5 = j;
                ku6 ku6Var = new ku6(cw6Var, pndVar2, z3 ? 1 : 0, j5, arrayList3, i7, i5, z, i4, i8, (byte) 0);
                if (cw6Var.getMessagesController().o4.z(j5)) {
                    cw6Var.getMessagesStorage().a.b(new dk6(cw6Var, arrayList3, ku6Var, (byte) 9));
                } else {
                    ku6Var.run();
                }
            }
        });
    }

    public final void y() {
        if (getUserConfig().i0 != null) {
            String str = getUserConfig().i0;
            dpd r0 = r0(str);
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
            tLMethod.stickerset = new TLObject();
            getConnectionsManager().sendRequest(tLMethod, new ys6(this, (byte) 6));
        }
    }

    public final void y0(long j) {
        s8d b22;
        if (getUserConfig().Z && nth.D(j) && (b22 = getMessagesController().b2(Long.valueOf(j))) != null && !b22.bot && !b22.self) {
            getMessagesStorage().a.b(new cu6(this, j, (byte) 3));
        }
    }

    public final void y1(ukb ukbVar, long j, int i, boolean z) {
        boolean z2;
        if (ukbVar != null && i != 0) {
            this.b = ukbVar;
            this.a = j;
        }
        SharedPreferences.Editor edit = getMessagesController().d4.edit();
        this.e = i;
        edit.putInt("menuBotsUpdateDate", i).commit();
        this.d = true;
        if (ukbVar != null) {
            if (!z) {
                getMessagesStorage().s1(ukbVar.users, null, true, true);
            }
            getMessagesController().o4(ukbVar.users, z);
            pm.h3(new rv6(this, (byte) 0));
            z2 = false;
            for (int i3 = 0; i3 < ukbVar.bots.size(); i3++) {
                if (ukbVar.bots.get(i3) instanceof TLRPC.TL_attachMenuBot_layer162) {
                    ukbVar.bots.get(i3).show_in_attach_menu = true;
                    z2 = true;
                }
            }
        } else {
            z2 = false;
        }
        if (!z) {
            getMessagesStorage().a.b(new bb7(this, ukbVar, j, i, (byte) 8));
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

    public final void z1(gkd gkdVar, int i, boolean z) {
        if (gkdVar != null) {
            this.H = gkdVar;
            this.J = i;
            getMessagesController().o4(gkdVar.users, z);
            pm.h3(new rv6(this, (byte) 2));
        }
        if (!z) {
            if (gkdVar != null) {
                getMessagesStorage().a.b(new t85(this, gkdVar, i, (byte) 9));
            }
            this.I = false;
        } else if (gkdVar != null && Math.abs((System.currentTimeMillis() / 1000) - i) < 86400) {
            this.I = false;
        } else {
            V0(false);
        }
    }
}
