package defpackage;

import android.app.Activity;
import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.URLSpan;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.FrameLayout;
import androidx.core.graphics.drawable.IconCompat;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public class sca implements v19, b99, yf9 {
    public static sca f;
    public static final String[] h = {"Connection", "Upgrade"};
    public static final String[] n = {"Upgrade", "websocket"};
    public static final String[] r = {"Sec-WebSocket-Version", "13"};
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public sca(File file) {
        String str;
        String str2;
        this.a = (byte) 9;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        HashMap hashMap2 = new HashMap();
        this.d = hashMap2;
        long[] jArr = new long[1];
        this.e = jArr;
        this.b = file;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
        hashMap.putAll(B(bufferedReader));
        qm6 qm6Var = (qm6) hashMap.get("content-type");
        if (qm6Var == null) {
            str = null;
        } else {
            str = (String) qm6Var.b.get("boundary");
        }
        if (str != null) {
            int length = str.length() + 2;
            pm6 pm6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (pm6Var != null) {
                        pm6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(pm6Var);
                        qm6 qm6Var2 = (qm6) pm6Var.a.get("content-location");
                        if (qm6Var2 == null) {
                            str2 = null;
                        } else {
                            str2 = qm6Var2.a;
                        }
                        hashMap2.put(str2, pm6Var);
                    }
                    pm6Var = new pm6();
                    pm6Var.b = (File) this.b;
                    pm6Var.a.putAll(B(bufferedReader));
                    pm6Var.c = jArr[0];
                }
            }
            if (pm6Var != null && pm6Var.c != 0 && pm6Var.d != 0) {
                arrayList.add(pm6Var);
                qm6 qm6Var3 = (qm6) pm6Var.a.get("content-location");
                hashMap2.put(qm6Var3 != null ? qm6Var3.a : null, pm6Var);
            }
        }
        bufferedReader.close();
    }

    public static void F(long j, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            hashMap.remove(arrayList.get(i));
        }
    }

    public static void b(String str, String str2, HashMap hashMap) {
        qm6 qm6Var = new qm6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i != 0 && indexOf >= 0) {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = os2.n(1, 1, trim3);
                    }
                    qm6Var.b.put(trim2, trim3);
                } else {
                    qm6Var.a = trim;
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), qm6Var);
    }

    public static synchronized sca p() {
        sca scaVar;
        synchronized (sca.class) {
            scaVar = f;
            if (scaVar == null) {
                scaVar = new sca((byte) 0);
                f = scaVar;
            }
        }
        return scaVar;
    }

    public final void A(aa6 aa6Var, z77 z77Var, ArrayList arrayList, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        e eVar = (e) this.b;
        if (characterStyle != null && eVar.getParentActivity() != null) {
            if (characterStyle instanceof dff) {
                l(z77Var, (dff) characterStyle);
                return;
            }
            boolean z3 = false;
            if (characterStyle instanceof hff) {
                s8d b2 = j().b2(Utilities.B(((hff) characterStyle).getURL()));
                if (b2 != null) {
                    d();
                    j().N3(b2, null, eVar, 0);
                }
            } else if (characterStyle instanceof tq4) {
                tq4 tq4Var = (tq4) characterStyle;
                M(aa6Var, z77Var, arrayList, tq4Var, tq4Var.b);
            } else if (characterStyle instanceof eff) {
                String url = ((eff) characterStyle).getURL();
                if (url != null) {
                    if (url.startsWith("tel:")) {
                        P(aa6Var, characterStyle, url.substring(4));
                    } else if (url.startsWith("tonaddress:")) {
                        Q(aa6Var, characterStyle, url.substring(11));
                    } else if (url.startsWith("card:")) {
                        L(aa6Var, characterStyle, url.substring(5));
                    } else if (!url.startsWith("/") && !url.startsWith("video") && !url.startsWith("audio")) {
                        String c = j4h.c(url);
                        if (c != null) {
                            String lowerCase = c.toLowerCase();
                            if (url.startsWith("@")) {
                                d();
                                j().M3(lowerCase, eVar, 0, v(aa6Var, characterStyle));
                                return;
                            }
                            D(url, characterStyle, aa6Var, false);
                        } else if (!url.startsWith("#") && !url.startsWith("$")) {
                            D(url, characterStyle, aa6Var, false);
                        } else {
                            C(new hi5(url, (wue) this.c));
                        }
                    }
                }
            } else if (characterStyle instanceof URLSpan) {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (url2 != null) {
                    if (url2.startsWith("tel:")) {
                        P(aa6Var, characterStyle, url2.substring(4));
                    } else if (url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                        d();
                        Activity parentActivity = eVar.getParentActivity();
                        if (!url2.contains("://")) {
                            url2 = "https://".concat(url2);
                        }
                        j4h.u(parentActivity, url2);
                    } else {
                        if (!z && (((characterStyle instanceof gff) && !url2.startsWith("mailto:")) || pm.I3(url2))) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!j4h.A(url2)) {
                            z3 = z2;
                        }
                        D(url2, characterStyle, aa6Var, z3);
                    }
                }
            } else if (characterStyle instanceof ClickableSpan) {
                ((ClickableSpan) characterStyle).onClick(aa6Var);
            }
        }
    }

    public final HashMap B(BufferedReader bufferedReader) {
        String str;
        StringBuilder sb;
        HashMap hashMap = new HashMap();
        loop0: while (true) {
            str = null;
            sb = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break loop0;
                }
                long[] jArr = (long[]) this.e;
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                String trim = readLine.trim();
                if (trim.isEmpty()) {
                    break loop0;
                } else if (str != null && sb != null) {
                    sb.append(trim);
                    if (!trim.endsWith(";")) {
                        break;
                    }
                } else {
                    int indexOf = trim.indexOf(58);
                    if (indexOf >= 0) {
                        String trim2 = trim.substring(0, indexOf).trim();
                        String trim3 = trim.substring(indexOf + 1).trim();
                        if (trim3.endsWith(";")) {
                            sb = of4.t(trim3);
                            str = trim2;
                        } else {
                            b(trim2, trim3, hashMap);
                        }
                    }
                }
            }
            b(str, sb.toString(), hashMap);
        }
        if (str != null && sb != null) {
            b(str, sb.toString(), hashMap);
        }
        return hashMap;
    }

    public final void C(e eVar) {
        d();
        ((e) this.b).presentFragment(eVar);
    }

    @Override
    public final boolean C0() {
        return false;
    }

    public final void D(String str, CharacterStyle characterStyle, aa6 aa6Var, boolean z) {
        qte qteVar;
        d();
        boolean z2 = true;
        if (!z && !pm.I3(str)) {
            j4h.s(((e) this.b).getParentActivity(), Uri.parse(str), true, true, v(aa6Var, characterStyle));
        } else {
            sk.o0((e) this.b, str, true, true, true, (!(characterStyle instanceof gff) || (qteVar = ((gff) characterStyle).a) == null || (qteVar.a & 1024) == 0) ? false : false, v(aa6Var, characterStyle), null, (wue) this.c);
        }
    }

    public final void E(int i, vw9 vw9Var) {
        boolean z;
        SparseArray sparseArray = (SparseArray) this.c;
        String str = pjf.a;
        if (sparseArray.indexOfKey(i) >= 0) {
            z = true;
        } else {
            z = false;
        }
        a7i.p("Exactly one SampleExporter can be added for each track type.", !z);
        sparseArray.put(i, vw9Var);
    }

    public int G() {
        return ave.u0(ave.X5, (wue) this.c);
    }

    public final qi0 H(List list) {
        qi0 qi0Var;
        HashMap hashMap = (HashMap) this.d;
        ArrayList c = c(list);
        if (c.size() < 2) {
            return (qi0) m1i.b(c, null);
        }
        Collections.sort(c, new wa((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((qi0) c.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= c.size()) {
                break;
            }
            qi0 qi0Var2 = (qi0) c.get(i3);
            if (i2 != qi0Var2.c) {
                if (arrayList.size() == 1) {
                    return (qi0) c.get(0);
                }
            } else {
                arrayList.add(new Pair(qi0Var2.b, Integer.valueOf(qi0Var2.d)));
                i3++;
            }
        }
        qi0 qi0Var3 = (qi0) hashMap.get(arrayList);
        if (qi0Var3 == null) {
            List subList = c.subList(0, arrayList.size());
            int i4 = 0;
            for (int i5 = 0; i5 < subList.size(); i5++) {
                i4 += ((qi0) subList.get(i5)).d;
            }
            int nextInt = ((Random) this.e).nextInt(i4);
            int i6 = 0;
            while (true) {
                if (i < subList.size()) {
                    qi0Var = (qi0) subList.get(i);
                    i6 += qi0Var.d;
                    if (nextInt < i6) {
                        break;
                    }
                    i++;
                } else {
                    qi0Var = (qi0) m1i.c(subList);
                    break;
                }
            }
            hashMap.put(arrayList, qi0Var);
            return qi0Var;
        }
        return qi0Var3;
    }

    public final synchronized void I(Exception exc) {
        CountDownLatch countDownLatch = (CountDownLatch) this.b;
        if (countDownLatch != null && ((ArrayList) this.c) != null) {
            if (((Exception) this.e) == null) {
                this.e = exc;
            }
            countDownLatch.countDown();
        } else {
            throw new IllegalStateException("Cannot set exception before awaiting!");
        }
    }

    public final synchronized void J(dra draVar, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.b) != null && (arrayList = (ArrayList) this.c) != null) {
            if (((Socket) this.d) == null) {
                this.d = socket;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    dra draVar2 = (dra) obj;
                    if (draVar2 != draVar) {
                        draVar2.a(new InterruptedException());
                        draVar2.interrupt();
                    }
                }
            } else {
                try {
                    socket.close();
                } catch (IOException unused) {
                }
            }
            ((CountDownLatch) this.b).countDown();
        } else {
            throw new IllegalStateException("Cannot set socket before awaiting!");
        }
    }

    public final void K(ny9 ny9Var, wx5 wx5Var, aa6 aa6Var, CharacterStyle characterStyle, SpannableString spannableString) {
        Layout layout;
        RectF rectF;
        StaticLayout staticLayout;
        ?? r13;
        StaticLayout build;
        CharacterStyle R = R(aa6Var, characterStyle);
        if (R == null) {
            return;
        }
        ny9Var.e(wx5Var);
        int G = G();
        if (aa6Var != null && (layout = aa6Var.getLayout()) != null && (layout.getText() instanceof Spanned)) {
            int spanStart = ((Spanned) layout.getText()).getSpanStart(R);
            int spanEnd = ((Spanned) layout.getText()).getSpanEnd(R);
            if (spanStart >= 0 && spanEnd > spanStart) {
                float totalPaddingLeft = aa6Var.getTotalPaddingLeft() - aa6Var.getScrollX();
                float totalPaddingTop = aa6Var.getTotalPaddingTop() - aa6Var.getScrollY();
                if (spannableString != null) {
                    int lineForOffset = layout.getLineForOffset(spanStart);
                    totalPaddingTop += layout.getLineTop(lineForOffset);
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float lineWidth = layout.getLineWidth(lineForOffset);
                    q96 q96Var = new q96(true);
                    q96Var.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, q96Var);
                    RectF rectF2 = new RectF();
                    q96Var.computeBounds(rectF2, true);
                    StaticLayout w5 = z77.w5(spannableString, layout.getPaint(), layout.getWidth(), 0.0f, false);
                    int length = spannableString.length();
                    float width = w5.getWidth();
                    float f2 = 0.0f;
                    for (int i = 0; i < w5.getLineCount(); i++) {
                        width = Math.min(width, w5.getLineLeft(i));
                        f2 = Math.max(f2, w5.getLineRight(i));
                    }
                    totalPaddingLeft += Math.max(0.0f, Math.min(primaryHorizontal, lineWidth - Math.max(0.0f, f2 - width)));
                    rectF = rectF2;
                    spanEnd = length;
                    spanStart = 0;
                    staticLayout = w5;
                } else {
                    rectF = null;
                    staticLayout = layout;
                }
                Paint paint = new Paint(1);
                paint.setColor(G);
                paint.setPathEffect(new CornerPathEffect(pm.M(5.0f)));
                ?? q96Var2 = new q96(true);
                q96Var2.c = true;
                q96Var2.d(staticLayout, spanStart, 0.0f);
                staticLayout.getSelectionPath(spanStart, spanEnd, q96Var2);
                q96Var2.a();
                RectF rectF3 = new RectF();
                q96Var2.computeBounds(rectF3, true);
                TextPaint textPaint = new TextPaint(staticLayout.getPaint());
                textPaint.set(staticLayout.getPaint());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pn.cloneSpans(staticLayout.getText(), -1, textPaint.getFontMetricsInt()));
                if (spanStart > 0) {
                    r13 = 0;
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(0), 0, spanStart, 33);
                } else {
                    r13 = 0;
                }
                if (spanEnd < spannableStringBuilder.length()) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan((int) r13), spanEnd, spannableStringBuilder.length(), 33);
                }
                if (spannableString != null) {
                    build = z77.w5(spannableStringBuilder, textPaint, staticLayout.getWidth(), 0.0f, r13);
                } else {
                    build = StaticLayout.Builder.obtain(spannableStringBuilder, r13, spannableStringBuilder.length(), textPaint, Math.max(1, staticLayout.getWidth())).setAlignment(staticLayout.getAlignment()).setLineSpacing(aa6Var.getLineSpacingExtra(), aa6Var.getLineSpacingMultiplier()).setIncludePad(aa6Var.getIncludeFontPadding()).setBreakStrategy(aa6Var.getBreakStrategy()).setHyphenationFrequency(aa6Var.getHyphenationFrequency()).build();
                }
                int[] iArr = new int[2];
                aa6Var.getLocationOnScreen(iArr);
                ny9Var.I = new ly9((q96) q96Var2, new int[]{iArr[0] + ((int) totalPaddingLeft), iArr[1] + ((int) totalPaddingTop)}, paint, build);
                int M = (int) ((pm.M(5.0f) / 2.0f) + iArr[0] + totalPaddingLeft + rectF3.left);
                int i2 = (int) (iArr[1] + totalPaddingTop + rectF3.top);
                ny9Var.I.setBounds(M, i2, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i2);
                if (spannableString != null) {
                    float f3 = M;
                    Point point = pm.q;
                    if (rectF3.width() + f3 > point.x - pm.M(8.0f)) {
                        ny9Var.L -= (rectF3.width() + f3) - (point.x - pm.M(8.0f));
                    }
                    float f4 = i2;
                    if (rectF3.height() + f4 > ((point.y - pm.m) - pm.n) - pm.M(8.0f)) {
                        ny9Var.M -= (rectF3.height() + f4) - (((point.y - pm.m) - pm.n) - pm.M(8.0f));
                    }
                    if (rectF != null) {
                        ny9Var.N = rectF.width() / rectF3.width();
                        ny9Var.O = rectF.height() / rectF3.height();
                    }
                }
            }
        }
        O(ny9Var);
    }

    public final void L(aa6 aa6Var, CharacterStyle characterStyle, String str) {
        fv v = v(aa6Var, characterStyle);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(((e) this.b).getCurrentAccount());
        ?? tLMethod = new TLMethod();
        tLMethod.number = str;
        v.b = new kt2(connectionsManager, connectionsManager.sendRequest(tLMethod, new zo0(this, v, aa6Var, str, characterStyle, (byte) 11), null, null, 0, j().x3, 1, true), (byte) 2);
        v.d();
    }

    public final void M(aa6 aa6Var, z77 z77Var, ArrayList arrayList, CharacterStyle characterStyle, sec secVar) {
        ArrayList arrayList2;
        e eVar = (e) this.b;
        if (secVar == null) {
            return;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            arrayList2 = arrayList;
        } else if (z77Var != null) {
            arrayList2 = new ArrayList(Collections.singletonList(z77Var));
        } else {
            arrayList2 = null;
        }
        long e = zhf.h(eVar.getCurrentAccount()).e();
        String A = rf6.A(secVar, System.currentTimeMillis(), Locale.getDefault(), true);
        wx5 L = wx5.L(eVar, aa6Var);
        ny9 w = w(L);
        L.b(2131232118, rf6.M0(2131745863, null), new zq7(this, w, A, (byte) 0), false);
        ny9 ny9Var = w;
        L.b(2131232092, rf6.M0(2131745864, null), new vb7((Object) this, (Object) L, (Object) z77Var, A, (TLObject) secVar, (Object) w, (byte) 24), false);
        if (arrayList2 != null) {
            String M0 = rf6.M0(2131745862, null);
            xn1 xn1Var = new xn1(this, L, e, secVar, arrayList2, ny9Var, (byte) 3);
            ny9Var = ny9Var;
            L.b(2131232277, M0, xn1Var, false);
        }
        SpannableString spannableString = new SpannableString(A);
        spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
        K(ny9Var, L, aa6Var, characterStyle, spannableString);
    }

    public final void N(aa6 aa6Var, z77 z77Var, ArrayList arrayList, CharacterStyle characterStyle, final String str) {
        xc7 xc7Var;
        boolean z;
        boolean z2;
        CharacterStyle characterStyle2;
        boolean z3;
        final xc7 xc7Var2;
        final Activity activity;
        e eVar;
        int i;
        int i2;
        FrameLayout frameLayout;
        SpannableString spannableString;
        aa6 aa6Var2;
        sca scaVar;
        SpannableString spannableString2;
        CharacterStyle characterStyle3;
        wx5 wx5Var;
        ny9 ny9Var;
        SpannableString spannableString3;
        int i3;
        int i4;
        e eVar2 = (e) this.b;
        Activity parentActivity = eVar2.getParentActivity();
        xc7 xc7Var3 = new xc7(this, z77Var, characterStyle, (byte) 25);
        wx5 L = wx5.L(eVar2, aa6Var);
        ny9 w = w(L);
        boolean g = j4h.g(Uri.parse(str), false, null);
        boolean V2 = j().V2(str);
        if (V2 && !g) {
            xc7Var = xc7Var3;
            z = true;
        } else {
            xc7Var = xc7Var3;
            z = false;
        }
        if (!str.startsWith("#") && !str.startsWith("$")) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean startsWith = str.startsWith("mailto:");
        if (!startsWith) {
            if (z && !z2) {
                i3 = 2131231938;
            } else {
                i3 = 2131232280;
            }
            if (z && !z2) {
                i4 = 2131747323;
            } else {
                i4 = 2131747349;
            }
            String M0 = rf6.M0(i4, null);
            boolean z4 = z2;
            characterStyle2 = characterStyle;
            eVar = eVar2;
            i = 2131232280;
            cc7 cc7Var = new cc7(this, z, z4, xc7Var, parentActivity, str, z77Var, characterStyle2, aa6Var, arrayList);
            z3 = z;
            z2 = z4;
            xc7Var2 = xc7Var;
            activity = parentActivity;
            L.b(i3, M0, cc7Var, false);
        } else {
            characterStyle2 = characterStyle;
            z3 = z;
            xc7Var2 = xc7Var;
            activity = parentActivity;
            eVar = eVar2;
            i = 2131232280;
        }
        if ((z3 && !z2) || startsWith) {
            L.b(i, rf6.M0(2131747325, null), new Runnable(this) {
                public final sca b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            sca scaVar2 = this.b;
                            boolean T2 = scaVar2.j().T2(true);
                            xc7 xc7Var4 = xc7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (T2) {
                                xc7Var4.run();
                                j4h.o(activity2, str2, false, null);
                                return;
                            }
                            sk.l0(activity2, (wue) scaVar2.c, str2, true, new tv0((Object) scaVar2, str2, (Object) xc7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            sca scaVar3 = this.b;
                            boolean T22 = scaVar3.j().T2(false);
                            xc7 xc7Var5 = xc7Var2;
                            String str3 = str;
                            if (T22) {
                                xc7Var5.run();
                                j4h.p(str3);
                                return;
                            }
                            Activity activity3 = activity;
                            sk.l0(activity3, (wue) scaVar3.c, str3, false, new p(scaVar3, str3, xc7Var5, activity3));
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z2 && !g && !V2) {
            L.b(2131231938, rf6.M0(2131747323, null), new Runnable(this) {
                public final sca b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            sca scaVar2 = this.b;
                            boolean T2 = scaVar2.j().T2(true);
                            xc7 xc7Var4 = xc7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (T2) {
                                xc7Var4.run();
                                j4h.o(activity2, str2, false, null);
                                return;
                            }
                            sk.l0(activity2, (wue) scaVar2.c, str2, true, new tv0((Object) scaVar2, str2, (Object) xc7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            sca scaVar3 = this.b;
                            boolean T22 = scaVar3.j().T2(false);
                            xc7 xc7Var5 = xc7Var2;
                            String str3 = str;
                            if (T22) {
                                xc7Var5.run();
                                j4h.p(str3);
                                return;
                            }
                            Activity activity3 = activity;
                            sk.l0(activity3, (wue) scaVar3.c, str3, false, new p(scaVar3, str3, xc7Var5, activity3));
                            return;
                    }
                }
            }, false);
        }
        if (z2) {
            i2 = 2131751686;
        } else if (startsWith) {
            i2 = 2131751684;
        } else {
            i2 = 2131751685;
        }
        boolean z5 = z2;
        L.b(2131232118, rf6.M0(i2, null), new db1(this, startsWith, str, z5, (byte) 4), false);
        if (g() != null) {
            frameLayout = g();
        } else if (eVar.getFragmentView() instanceof FrameLayout) {
            frameLayout = (FrameLayout) eVar.getFragmentView();
        } else {
            frameLayout = null;
        }
        if (V2 && !z5 && !startsWith && !str.startsWith("tg:") && frameLayout != null) {
            spannableString = null;
            L.b(2131232535, rf6.M0(2131742250, null), new xc7(this, str, frameLayout, (byte) 20), false);
        } else {
            spannableString = null;
        }
        if (startsWith) {
            spannableString3 = new SpannableString(str.substring(7));
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else if (characterStyle2 instanceof gff) {
            String d = j4h.d(((gff) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            spannableString3 = new SpannableString(d);
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else {
            aa6Var2 = aa6Var;
            scaVar = this;
            spannableString2 = spannableString;
            characterStyle3 = characterStyle2;
            wx5Var = L;
            ny9Var = w;
            scaVar.K(ny9Var, wx5Var, aa6Var2, characterStyle3, spannableString2);
        }
        aa6Var2 = aa6Var;
        scaVar = this;
        characterStyle3 = characterStyle2;
        wx5Var = L;
        ny9Var = w;
        spannableString2 = spannableString3;
        scaVar.K(ny9Var, wx5Var, aa6Var2, characterStyle3, spannableString2);
    }

    public void O(ny9 ny9Var) {
        ((e) this.b).showDialog(ny9Var);
    }

    @Override
    public final boolean O1() {
        return false;
    }

    public final void P(aa6 aa6Var, CharacterStyle characterStyle, String str) {
        fv v = v(aa6Var, characterStyle);
        e eVar = (e) this.b;
        uv2 r2 = uv2.r(eVar.getCurrentAccount());
        jub jubVar = (jub) r2.o0.get(oc8.i(str, false));
        o95 o95Var = new o95(this, aa6Var, str, jubVar, r2, characterStyle, (byte) 4);
        if (jubVar != null) {
            s8d b2 = j().b2(Long.valueOf(jubVar.user_id));
            if (b2 != null) {
                o95Var.a(b2);
                return;
            } else {
                eVar.getMessagesStorage().a.b(new xc7(this, jubVar, o95Var, (byte) 21));
                return;
            }
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(eVar.getCurrentAccount());
        ?? tLMethod = new TLMethod();
        tLMethod.phone = oc8.i(str, false);
        v.b = new kt2(connectionsManager, connectionsManager.sendRequest(tLMethod, new ub5(this, v, o95Var, (byte) 27)), (byte) 4);
        v.d();
    }

    public final void Q(aa6 aa6Var, CharacterStyle characterStyle, String str) {
        c F = c.F(((e) this.b).getCurrentAccount());
        boolean isValidAddress = WalletEngine2.isValidAddress(str);
        s8d[] s8dVarArr = new s8d[1];
        oaa oaaVar = new oaa(this, aa6Var, isValidAddress, str, s8dVarArr, characterStyle);
        if (isValidAddress) {
            fv v = v(aa6Var, characterStyle);
            boolean[] zArr = {false};
            if (v != null) {
                v.b = new an1(zArr, (byte) 7);
                v.d();
            }
            F.q0(new bn1(this, zArr, v, s8dVarArr, oaaVar, (byte) 7), str);
            return;
        }
        oaaVar.run();
    }

    public final void a(ys7 ys7Var) {
        ((ArrayList) this.c).add(ys7Var);
    }

    public final ArrayList c(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.b;
        F(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.c;
        F(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            qi0 qi0Var = (qi0) list.get(i);
            if (!hashMap.containsKey(qi0Var.b) && !hashMap2.containsKey(Integer.valueOf(qi0Var.c))) {
                arrayList.add(qi0Var);
            }
        }
        return arrayList;
    }

    public final Object clone() {
        switch (this.a) {
            case 13:
                sca scaVar = new sca((byte) 13);
                scaVar.c = new ArrayList((ArrayList) this.c);
                scaVar.d = new ArrayList((ArrayList) this.d);
                scaVar.b = (String) this.b;
                scaVar.e = (String) this.e;
                return scaVar;
            default:
                return super.clone();
        }
    }

    public final p50 e() {
        k37 k37Var;
        boolean z;
        if (!((zye) this.d).p() && (k37Var = (k37) this.e) != null) {
            if (((zye) this.d).b(k37Var.a) != -1) {
                z = true;
            } else {
                z = false;
            }
            a7i.f(z);
        }
        return new p50(this);
    }

    @Override
    public final void f() {
        pm.i3(new tf9((wu1) this.b, (Activity) this.c, (wue) this.d, (z77) this.e, (byte) 2), 200L);
    }

    public FrameLayout g() {
        return null;
    }

    @Override
    public final Object mo4get() {
        return new ol4((rk4) ((v9) this.b).a, (rea) ((v19) this.c).mo4get(), (ux2) ((v9) this.d).a, (pea) ((v19) this.e).mo4get());
    }

    public final j41 h() {
        FrameLayout g = g();
        if (g != null) {
            return new j41(g, (wue) this.c);
        }
        return j41.b0((e) this.b);
    }

    @Override
    public final void i() {
        pm.i3(new ym1((wu1) this.b, (z77) this.e, (byte) 8), 200L);
    }

    public final gg7 j() {
        return gg7.w1(((e) this.b).getCurrentAccount());
    }

    @Override
    public final void k() {
        wu1 wu1Var = (wu1) this.b;
        wu1Var.showDialog(new gq8((e) wu1Var, 3, true));
    }

    public final void l(z77 z77Var, dff dffVar) {
        if (z77Var != null) {
            fac facVar = z77Var.k;
            if (facVar == null || !facVar.noforwards) {
                gg7 j = j();
                if (j.q2(j.O0(Long.valueOf(-z77.E0(z77Var.k))))) {
                    return;
                }
            } else {
                return;
            }
        }
        dffVar.a();
        h().i(rf6.M0(2131743607, null)).j();
    }

    public final void m(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.d;
        canvas.clipRect(0, 0, i, pm.M(14.66f));
        RectF rectF = pm.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, pm.M(14.66f));
        canvas.saveLayerAlpha(rectF, 255, 31);
        if (rf6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - pm.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            ih3 ih3Var = (ih3) arrayList.get(i2);
            M = qp8.C(4.0f, ih3Var.g, M);
            if (M < 0) {
                break;
            }
            if (rf6.a0) {
                canvas.translate(-ih3Var.g, 0.0f);
                ih3Var.a(canvas);
                canvas.translate(-pm.M(4.0f), 0.0f);
            } else {
                ih3Var.a(canvas);
                canvas.translate(pm.M(4.0f) + ih3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            ih3 ih3Var2 = (ih3) this.e;
            if (ih3Var2 == null || ih3Var2.a != size) {
                ?? obj = new Object();
                obj.a = size;
                ore oreVar = new ore(loa.k(size, "+"), 10.0f, pm.o());
                oreVar.q((hh3) this.b);
                obj.c = oreVar;
                int M2 = pm.M(9.32f);
                ore oreVar2 = obj.c;
                obj.g = M2 + ((int) oreVar2.c);
                oreVar2.h();
                int i3 = ave.h8;
                obj.f = i3;
                obj.e = true;
                obj.d = ave.v0(null, i3, false);
                this.e = obj;
                ih3Var2 = obj;
            }
            if (rf6.a0) {
                canvas.translate(-ih3Var2.g, 0.0f);
                ((ih3) this.e).a(canvas);
                canvas.translate(-pm.M(4.0f), 0.0f);
            } else {
                ih3Var2.a(canvas);
                canvas.translate(pm.M(4.0f) + ((ih3) this.e).g, 0.0f);
            }
        }
        canvas.restore();
    }

    public final void n(jt7 jt7Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.c).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.c).size());
            ArrayList arrayList2 = (ArrayList) this.c;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ys7 ys7Var = (ys7) obj;
                IconCompat a = ys7Var.a();
                boolean z = ys7Var.d;
                Bundle bundle2 = ys7Var.a;
                Icon icon = null;
                if (a != null) {
                    icon = m0i.a(a, null);
                }
                Notification.Action.Builder a2 = ut7.a(icon, ys7Var.h, ys7Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    vt7.a(a2, z);
                }
                if (i2 >= 31) {
                    wt7.a(a2, false);
                }
                tt7.a(a2, bundle3);
                ge9[] ge9VarArr = ys7Var.c;
                if (ge9VarArr != null) {
                    for (RemoteInput remoteInput : ge9.a(ge9VarArr)) {
                        tt7.b(a2, remoteInput);
                    }
                }
                arrayList.add(tt7.c(a2));
            }
            bundle.putParcelableArrayList("actions", arrayList);
        }
        if (!((ArrayList) this.d).isEmpty()) {
            ArrayList arrayList3 = (ArrayList) this.d;
            bundle.putParcelableArray("pages", (Parcelable[]) arrayList3.toArray(new Notification[arrayList3.size()]));
        }
        String str = (String) this.b;
        if (str != null) {
            bundle.putString("dismissalId", str);
        }
        String str2 = (String) this.e;
        if (str2 != null) {
            bundle.putString("bridgeTag", str2);
        }
        Bundle bundle4 = jt7Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            jt7Var.v = bundle4;
        }
        bundle4.putBundle("android.wearable.EXTENSIONS", bundle);
    }

    public final qib o(i9 i9Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            qib qibVar = (qib) arrayList.get(i);
            if (qibVar != null && qibVar.b == i9Var) {
                return qibVar;
            }
        }
        qib qibVar2 = new qib((Context) this.c, i9Var);
        arrayList.add(qibVar2);
        return qibVar2;
    }

    @Override
    public final void o0(android.view.View r14, defpackage.p99 r15, boolean r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sca.o0(android.view.View, p99, boolean, boolean):void");
    }

    @Override
    public final boolean p0() {
        return true;
    }

    public final boolean q(Context context) {
        boolean z;
        if (((Boolean) this.d) == null) {
            if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            this.d = Boolean.valueOf(z);
        }
        if (!((Boolean) this.c).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.d).booleanValue();
    }

    public final boolean r() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sca.r():boolean");
    }

    public final boolean s(Context context) {
        boolean z;
        Boolean bool = (Boolean) this.c;
        if (bool == null) {
            if (context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0) {
                z = true;
            } else {
                z = false;
            }
            bool = Boolean.valueOf(z);
            this.c = bool;
        }
        if (!bool.booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.c).booleanValue();
    }

    public final boolean t(z77 z77Var, CharacterStyle characterStyle) {
        fr7 fr7Var = (fr7) this.d;
        if ((characterStyle instanceof ClickableSpan) && fr7Var.n(z77Var, (ClickableSpan) characterStyle)) {
            return true;
        }
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                return ((lh3) this.e).toString();
            default:
                return super.toString();
        }
    }

    public final boolean u() {
        return ((ArrayList) this.d).isEmpty();
    }

    public final fv v(aa6 aa6Var, CharacterStyle characterStyle) {
        fv fvVar = (fv) this.e;
        if (fvVar != null) {
            fvVar.a(true);
            this.e = null;
        }
        if (aa6Var == null || characterStyle == null) {
            return null;
        }
        fv fvVar2 = new fv(this, aa6Var, characterStyle, (byte) 2);
        this.e = fvVar2;
        return fvVar2;
    }

    public final ny9 w(wx5 wx5Var) {
        ny9 ny9Var = new ny9(((e) this.b).getContext(), (wue) this.c);
        wx5Var.p = new wm1(ny9Var, (byte) 0);
        return ny9Var;
    }

    public final boolean x(i9 i9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.b).onActionItemClicked(o(i9Var), new x57((Context) this.c, (vib) menuItem));
    }

    public final boolean y(i9 i9Var, p57 p57Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.b;
        qib o = o(i9Var);
        zoa zoaVar = (zoa) this.e;
        Menu menu = (Menu) zoaVar.get(p57Var);
        if (menu == null) {
            menu = new n67((Context) this.c, p57Var);
            zoaVar.put(p57Var, menu);
        }
        return callback.onCreateActionMode(o, menu);
    }

    public final void z(aa6 aa6Var, z77 z77Var, ArrayList arrayList, CharacterStyle characterStyle) {
        String url;
        e eVar = (e) this.b;
        if (characterStyle != null && eVar.getParentActivity() != null) {
            if (characterStyle instanceof dff) {
                l(z77Var, (dff) characterStyle);
            } else if (characterStyle instanceof hff) {
                if (!t(z77Var, characterStyle)) {
                    A(aa6Var, z77Var, arrayList, characterStyle, true);
                }
            } else if (characterStyle instanceof tq4) {
                tq4 tq4Var = (tq4) characterStyle;
                M(aa6Var, z77Var, arrayList, tq4Var, tq4Var.b);
            } else if (characterStyle instanceof eff) {
                String url2 = ((eff) characterStyle).getURL();
                if (url2 != null) {
                    if (url2.startsWith("tel:")) {
                        P(aa6Var, characterStyle, url2.substring(4));
                    } else if (url2.startsWith("tonaddress:")) {
                        Q(aa6Var, characterStyle, url2.substring(11));
                    } else if (url2.startsWith("card:")) {
                        L(aa6Var, characterStyle, url2.substring(5));
                    } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                        if (url2.startsWith("@")) {
                            String substring = url2.substring(1);
                            fv v = v(aa6Var, characterStyle);
                            TLObject g2 = j().g2(substring);
                            bn1 bn1Var = new bn1(this, v, aa6Var, substring, characterStyle, (byte) 8);
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(eVar.getCurrentAccount());
                            ?? tLMethod = new TLMethod();
                            tLMethod.username = substring;
                            v.b = new kt2(connectionsManager, connectionsManager.sendRequest(tLMethod, new bp0(this, g2, bn1Var, substring, connectionsManager, v, (byte) 4)), (byte) 5);
                            v.d();
                            return;
                        }
                        N(aa6Var, z77Var, arrayList, characterStyle, url2);
                    }
                }
            } else if ((characterStyle instanceof URLSpan) && (url = ((URLSpan) characterStyle).getURL()) != null) {
                if (url.startsWith("tel:")) {
                    P(aa6Var, characterStyle, url.substring(4));
                } else {
                    N(aa6Var, z77Var, arrayList, characterStyle, url);
                }
            }
        }
    }

    public void d() {
    }

    @Override
    public final void p1() {
    }

    public CharacterStyle R(aa6 aa6Var, CharacterStyle characterStyle) {
        return characterStyle;
    }

    public sca(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public sca(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public sca(byte b, boolean z) {
        this.a = b;
    }

    public sca(hh3 hh3Var) {
        this.a = (byte) 5;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = null;
        this.b = hh3Var;
    }

    public sca(String str, String str2, String str3, boolean z) {
        this.a = (byte) 1;
        this.b = str;
        this.c = str2;
        this.d = str3;
        URI.create((z ? "wss" : "ws") + "://" + str2 + str3);
    }

    public sca(Typeface typeface, mj7 mj7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.a = (byte) 11;
        this.e = typeface;
        this.b = mj7Var;
        this.d = new oj7(1024);
        int a = mj7Var.a(6);
        if (a != 0) {
            int i5 = a + mj7Var.a;
            i = mj7Var.b.getInt(mj7Var.b.getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.c = new char[i << 1];
        int a2 = mj7Var.a(6);
        if (a2 != 0) {
            int i6 = a2 + mj7Var.a;
            i2 = mj7Var.b.getInt(mj7Var.b.getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            vz3 vz3Var = new vz3(this, i7);
            lj7 b = vz3Var.b();
            int a3 = b.a(4);
            Character.toChars(a3 != 0 ? b.b.getInt(a3 + b.a) : 0, (char[]) this.c, i7 << 1);
            lj7 b2 = vz3Var.b();
            int a4 = b2.a(16);
            if (a4 != 0) {
                int i8 = a4 + b2.a;
                i3 = b2.b.getInt(b2.b.getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            if (i3 > 0) {
                oj7 oj7Var = (oj7) this.d;
                lj7 b3 = vz3Var.b();
                int a5 = b3.a(16);
                if (a5 != 0) {
                    int i9 = a5 + b3.a;
                    i4 = b3.b.getInt(b3.b.getInt(i9) + i9);
                } else {
                    i4 = 0;
                }
                oj7Var.a(vz3Var, 0, i4 - 1);
            } else {
                qf6.j("invalid metadata codepoint length");
                throw null;
            }
        }
    }

    public sca(e eVar, wue wueVar, fr7 fr7Var) {
        this.a = (byte) 12;
        this.b = eVar;
        this.c = wueVar;
        this.d = fr7Var;
    }

    public sca(t73 t73Var, z73 z73Var, l48 l48Var) {
        this.a = (byte) 14;
        this.c = t73Var;
        this.d = z73Var;
        this.e = l48Var;
    }

    public sca(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                Random random = new Random();
                this.d = new HashMap();
                this.e = random;
                this.b = new HashMap();
                this.c = new HashMap();
                return;
            case 10:
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.d = new ArrayList();
                this.e = new ArrayList();
                return;
            case 13:
                this.c = new ArrayList();
                this.d = new ArrayList();
                return;
            default:
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = new ArrayDeque();
                return;
        }
    }

    public sca(Context context, ActionMode.Callback callback) {
        this.a = (byte) 19;
        this.c = context;
        this.b = callback;
        this.d = new ArrayList();
        this.e = new zoa(0);
    }

    public sca(qq4 qq4Var) {
        this.a = (byte) 2;
        this.b = qq4Var;
        this.c = null;
        this.d = zye.a;
        this.e = null;
    }

    public sca(sy0 sy0Var) {
        this.a = (byte) 21;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.b = new WeakReference(sy0Var);
    }

    public sca(rr2 rr2Var) {
        this.a = (byte) 20;
        this.b = new ArrayList();
        for (int i = 0; i < rr2Var.b.size(); i++) {
            ((ArrayList) this.b).add(new s9f());
        }
        this.c = new SparseArray();
        this.d = new SparseBooleanArray();
        this.e = new SparseIntArray();
    }

    @Override
    public final void o1(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
