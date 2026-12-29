package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.io.StringReader;
import java.lang.reflect.Array;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.xmlpull.v1.XmlPullParserException;
public final class cc7 implements bk7, j8a, wff, vh8, jl9, sz9, e79, d79, ud5, yd5, ohb, vob {
    public static cc7 e;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public cc7(tm4 tm4Var, fdf fdfVar, zn7 zn7Var, boolean z) {
        jo7 jo7Var;
        int i;
        boolean z2;
        byte b;
        int i2 = 2;
        this.a = (byte) 2;
        this.d = tm4Var;
        this.c = new ArrayList();
        zn7 zn7Var2 = zn7Var;
        byte b2 = 0;
        int i3 = 0;
        while (true) {
            jo7Var = jo7.ECI;
            if (zn7Var2 == null) {
                break;
            }
            int i4 = zn7Var2.c;
            int i5 = b2 + zn7Var2.d;
            zn7 zn7Var3 = zn7Var2.e;
            int i6 = i3;
            jo7 jo7Var2 = zn7Var2.a;
            if ((jo7Var2 == jo7.BYTE && zn7Var3 == null && i4 != 0) || (zn7Var3 != null && i4 != zn7Var3.c)) {
                z2 = true;
            } else {
                z2 = false;
            }
            i = z2 ? 1 : i6;
            if (zn7Var3 != null && zn7Var3.a == jo7Var2 && !z2) {
                b = i5;
            } else {
                ((ArrayList) this.c).add(0, new ao7(this, jo7Var2, zn7Var2.b, i4, i5));
                b = 0;
            }
            if (z2) {
                ((ArrayList) this.c).add(0, new ao7(this, jo7Var, zn7Var2.b, zn7Var2.c, 0));
            }
            i3 = i;
            zn7Var2 = zn7Var3;
            b2 = b;
        }
        int i7 = i3;
        boolean z3 = tm4Var.b;
        y74 y74Var = (y74) tm4Var.e;
        if (z3) {
            ao7 ao7Var = (ao7) ((ArrayList) this.c).get(0);
            if (ao7Var != null && ao7Var.a != jo7Var && i7 != 0) {
                ((ArrayList) this.c).add(0, new ao7(this, jo7Var, 0, 0, 0));
            }
            ((ArrayList) this.c).add(((ao7) ((ArrayList) this.c).get(0)).a == jo7Var ? 1 : 0, new ao7(this, jo7.FNC1_FIRST_POSITION, 0, 0, 0));
        }
        if (z) {
            this.b = fdfVar;
            return;
        }
        int i8 = fdfVar.a;
        int i9 = 26;
        if (i8 <= 9) {
            i2 = 1;
        } else if (i8 > 26) {
            i2 = 3;
        }
        int F = nu8.F(i2);
        if (F != 0) {
            if (F != 1) {
                i = 27;
                i9 = 40;
            } else {
                i = 10;
            }
        } else {
            i9 = 9;
        }
        int C = C(fdfVar);
        while (i8 < i9 && !r64.d(C, fdf.c(i8), y74Var)) {
            i8++;
        }
        while (i8 > i && r64.d(C, fdf.c(i8 - 1), y74Var)) {
            i8--;
        }
        this.b = fdf.c(i8);
    }

    public static int H(dc7 dc7Var, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            dc7 dc7Var2 = (dc7) arrayList.get(i);
            if (dc7Var2 == dc7Var || (dc7Var2.j1() == dc7Var.j1() && dc7.E0(dc7Var2.k) == dc7.E0(dc7Var.k))) {
                return i;
            }
        }
        return -1;
    }

    public static boolean J() {
        if (!Log.isLoggable("FirebaseMessaging", 3)) {
            if (Build.VERSION.SDK_INT != 23 || !Log.isLoggable("FirebaseMessaging", 3)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static cc7 L(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new cc7(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public static StringBuilder M(String str) {
        StringBuilder sb;
        String[] strArr;
        byte b;
        byte[] I;
        byte b2;
        try {
            BufferedReader bufferedReader = new BufferedReader(new StringReader(str));
            byte b3 = 0;
            boolean z = false;
            cc7 cc7Var = null;
            String str2 = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else if (!readLine.startsWith("PHOTO")) {
                    if (readLine.indexOf(58) >= 0) {
                        if (readLine.startsWith("BEGIN:VCARD")) {
                            cc7Var = new cc7(b3);
                            cc7Var.c = new ArrayList();
                            cc7Var.d = new ArrayList();
                        } else if (readLine.startsWith("END:VCARD") && cc7Var != null) {
                            z = true;
                        }
                    }
                    if (str2 != null) {
                        readLine = str2 + readLine;
                        str2 = null;
                    }
                    if (readLine.contains("=QUOTED-PRINTABLE") && readLine.endsWith("=")) {
                        str2 = readLine.substring(b3, readLine.length() - 1);
                    } else {
                        int indexOf = readLine.indexOf(":");
                        if (indexOf >= 0) {
                            strArr = new String[]{readLine.substring(b3, indexOf), readLine.substring(indexOf + 1).trim()};
                        } else {
                            strArr = new String[]{readLine.trim()};
                        }
                        if (strArr.length >= 2 && cc7Var != null) {
                            if (strArr[b3].startsWith("ORG")) {
                                String[] split = strArr[b3].split(";");
                                int length = split.length;
                                int i = b3;
                                String str3 = null;
                                String str4 = null;
                                while (i < length) {
                                    String[] split2 = split[i].split("=");
                                    sb = null;
                                    try {
                                        if (split2.length != 2) {
                                            b2 = b3;
                                        } else {
                                            b2 = b3;
                                            if (split2[b3].equals("CHARSET")) {
                                                str4 = split2[1];
                                            } else if (split2[b2].equals("ENCODING")) {
                                                str3 = split2[1];
                                            }
                                        }
                                        i++;
                                        b3 = b2;
                                    } catch (Throwable unused) {
                                        return sb;
                                    }
                                }
                                b = b3;
                                cc7Var.b = strArr[1];
                                if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = nm.I(nm.k1((String) cc7Var.b))) != null && I.length != 0) {
                                    cc7Var.b = new String(I, str4);
                                }
                                cc7Var.b = ((String) cc7Var.b).replace(';', ' ');
                            } else {
                                b = b3;
                                if (strArr[b].startsWith("TEL")) {
                                    if (strArr[1].length() > 0) {
                                        ((ArrayList) cc7Var.d).add(strArr[1]);
                                    }
                                } else if (strArr[b].startsWith("EMAIL")) {
                                    String str5 = strArr[1];
                                    if (str5.length() > 0) {
                                        ((ArrayList) cc7Var.c).add(str5);
                                    }
                                }
                            }
                        } else {
                            b = b3;
                        }
                        b3 = b;
                    }
                }
                return sb;
            }
            byte b4 = b3;
            sb = null;
            try {
                bufferedReader.close();
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
            if (!z) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i2 = b4; i2 < ((ArrayList) cc7Var.d).size(); i2++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) cc7Var.d).get(i2);
                if (!str6.contains("#") && !str6.contains("*")) {
                    sb2.append(kh8.g().f(str6));
                } else {
                    sb2.append(str6);
                }
            }
            for (int i3 = b4; i3 < ((ArrayList) cc7Var.c).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(kh8.g().f((String) ((ArrayList) cc7Var.c).get(i3)));
            }
            if (!TextUtils.isEmpty((String) cc7Var.b)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) cc7Var.b);
            }
            return sb2;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static void S(Context context, ubf ubfVar, Runnable runnable) {
        cc7 cc7Var = new cc7((byte) 28);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = fj6.M0(2131743610, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        LinearLayout j = y69.j(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        ane.X(textView, yle.d5, null);
        textView.setTextSize(1, 14.0f);
        j.addView(textView, euh.t(-1, -2, 0, 24, 0, 24, 0));
        oi2 oi2Var = new oi2(1, null, context);
        cc7Var.b = oi2Var;
        oi2Var.getTextView().getLayoutParams().width = -1;
        ((oi2) cc7Var.b).getTextView().setTextSize(1, 14.0f);
        j.addView((oi2) cc7Var.b, euh.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(nm.X2(fj6.M0(2131752862, null)));
        ((oi2) cc7Var.b).e(nm.S2(fj6.M0(2131752863, null), -1, 0, new rh1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(fj6.M0(2131751694, null), new ej((byte) 1, ubfVar, zArr));
        alertDialog$Builder.g(fj6.M0(2131752532, null), new Object());
        cc7Var.c = zeVar;
        zeVar.show();
        TextView textView2 = (TextView) ((ze) cc7Var.c).d(-1);
        cc7Var.d = textView2;
        textView2.setEnabled(false);
        ((TextView) cc7Var.d).setAlpha(0.5f);
        ((oi2) cc7Var.b).setOnClickListener(new tve(cc7Var, (byte) 11));
        ((oi2) cc7Var.b).setBackground(yle.d0(yle.v0(null, yle.c6, false), 7, -1));
        ((ze) cc7Var.c).setOnDismissListener(new nh(zArr, runnable));
    }

    public static cc7 b(View view) {
        return new cc7(view);
    }

    public static Object n(Task task) {
        try {
            return Tasks.await(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException e2) {
            e = e2;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e3) {
            Throwable cause = e3.getCause();
            if (!(cause instanceof IOException)) {
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                throw new IOException(e3);
            }
            throw ((IOException) cause);
        } catch (TimeoutException e4) {
            e = e4;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        }
    }

    public static Object[] v(Object[] objArr, int[] iArr) {
        int length = objArr.length;
        Class<?> componentType = objArr.getClass().getComponentType();
        pge pgeVar = che.a0;
        int i = -1;
        for (int i2 : iArr) {
            i = Math.max(i, i2);
        }
        Object[] objArr2 = (Object[]) Array.newInstance(componentType, i + 1);
        for (int i3 = 0; i3 < length; i3++) {
            objArr2[iArr[i3]] = objArr[i3];
        }
        return objArr2;
    }

    public static cc7 w(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        cc7 cc7Var = new cc7(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) cc7Var.c)) {
            ((ArrayDeque) cc7Var.c).clear();
            String string = ((SharedPreferences) cc7Var.b).getString("topic_operation_queue", "");
            if (!TextUtils.isEmpty(string) && string.contains(",")) {
                String[] split = string.split(",", -1);
                if (split.length == 0) {
                    Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                }
                for (String str : split) {
                    if (!TextUtils.isEmpty(str)) {
                        ((ArrayDeque) cc7Var.c).add(str);
                    }
                }
                return cc7Var;
            }
            return cc7Var;
        }
    }

    public final Drawable A(int i) {
        int resourceId;
        Drawable f;
        if (((TypedArray) this.c).hasValue(i) && (resourceId = ((TypedArray) this.c).getResourceId(i, 0)) != 0) {
            rq a = rq.a();
            Context context = (Context) this.b;
            synchronized (a) {
                f = a.a.f(resourceId, context, true);
            }
            return f;
        }
        return null;
    }

    @Override
    public final void A0(Canvas canvas, View view, long j) {
        ((hqa) this.b).h.drawChild(canvas, view, j);
    }

    public final Typeface B(int i, int i2, ur urVar) {
        ur urVar2;
        XmlPullParserException xmlPullParserException;
        IOException iOException;
        int resourceId = ((TypedArray) this.c).getResourceId(i, 0);
        if (resourceId != 0) {
            TypedValue typedValue = (TypedValue) this.d;
            if (typedValue == null) {
                typedValue = new TypedValue();
                this.d = typedValue;
            }
            Context context = (Context) this.b;
            ThreadLocal threadLocal = sn9.a;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence != null) {
                    String charSequence2 = charSequence.toString();
                    if (!charSequence2.startsWith("res/")) {
                        urVar.f();
                        return null;
                    }
                    int i3 = typedValue.assetCookie;
                    cq6 cq6Var = l6f.b;
                    Typeface typeface = (Typeface) cq6Var.a(l6f.b(resources, resourceId, charSequence2, i3, i2));
                    if (typeface != null) {
                        new Handler(Looper.getMainLooper()).post(new n99(urVar, typeface, (byte) 28));
                        return typeface;
                    }
                    try {
                        if (charSequence2.toLowerCase().endsWith(".xml")) {
                            vs4 a = mph.a(resources.getXml(resourceId), resources);
                            if (a == null) {
                                try {
                                    Log.e("ResourcesCompat", "Failed to find font-family tag");
                                    urVar.f();
                                    return null;
                                } catch (IOException e2) {
                                    iOException = e2;
                                    urVar2 = urVar;
                                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                                    urVar2.f();
                                    return null;
                                } catch (XmlPullParserException e3) {
                                    xmlPullParserException = e3;
                                    urVar2 = urVar;
                                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                                    urVar2.f();
                                    return null;
                                }
                            }
                            try {
                                return l6f.a(context, a, resources, resourceId, charSequence2, typedValue.assetCookie, i2, urVar);
                            } catch (IOException e4) {
                                e = e4;
                                urVar2 = urVar;
                                iOException = e;
                                Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                                urVar2.f();
                                return null;
                            } catch (XmlPullParserException e5) {
                                e = e5;
                                urVar2 = urVar;
                                xmlPullParserException = e;
                                Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                                urVar2.f();
                                return null;
                            }
                        }
                        urVar2 = urVar;
                        try {
                            int i4 = typedValue.assetCookie;
                            Typeface d = l6f.a.d(context, resources, resourceId, charSequence2, i2);
                            if (d != null) {
                                cq6Var.b(l6f.b(resources, resourceId, charSequence2, i4, i2), d);
                                new Handler(Looper.getMainLooper()).post(new n99(urVar2, d, (byte) 28));
                            } else {
                                urVar2.f();
                            }
                            return d;
                        } catch (IOException e6) {
                            e = e6;
                            iOException = e;
                            Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                            urVar2.f();
                            return null;
                        } catch (XmlPullParserException e7) {
                            e = e7;
                            xmlPullParserException = e;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                            urVar2.f();
                            return null;
                        }
                    } catch (IOException e8) {
                        e = e8;
                        urVar2 = urVar;
                    } catch (XmlPullParserException e9) {
                        e = e9;
                        urVar2 = urVar;
                    }
                } else {
                    String resourceName = resources.getResourceName(resourceId);
                    String hexString = Integer.toHexString(resourceId);
                    throw new Resources.NotFoundException("Resource \"" + resourceName + "\" (" + hexString + ") is not a Font: " + typedValue);
                }
            }
        }
        return null;
    }

    public final int C(fdf fdfVar) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ao7 ao7Var = (ao7) obj;
            int i3 = ao7Var.d;
            jo7 jo7Var = ao7Var.a;
            int a = jo7Var.a(fdfVar);
            int i4 = a + 4;
            int ordinal = jo7Var.ordinal();
            int i5 = 4;
            if (ordinal != 1) {
                int i6 = 6;
                if (ordinal != 2) {
                    if (ordinal != 4) {
                        if (ordinal != 5) {
                            if (ordinal == 6) {
                                i4 += i3 * 13;
                            }
                        } else {
                            i4 = a + 12;
                        }
                    } else {
                        i4 += ao7Var.a() << 3;
                    }
                } else {
                    int i7 = ((i3 / 2) * 11) + i4;
                    if (i3 % 2 != 1) {
                        i6 = 0;
                    }
                    i4 = i7 + i6;
                }
            } else {
                int i8 = ((i3 / 3) * 10) + i4;
                int i9 = i3 % 3;
                if (i9 != 1) {
                    if (i9 == 2) {
                        i5 = 7;
                    } else {
                        i5 = 0;
                    }
                }
                i4 = i8 + i5;
            }
            i += i4;
        }
        return i;
    }

    @Override
    public final int C0() {
        return ((hqa) this.b).s.J;
    }

    public final hif D(fk2 fk2Var, String str) {
        boolean isInstance;
        hif r1;
        lif lifVar = (lif) this.c;
        nif nifVar = (nif) this.b;
        nifVar.getClass();
        LinkedHashMap linkedHashMap = nifVar.a;
        hif hifVar = (hif) linkedHashMap.get(str);
        Class cls = fk2Var.a;
        cls.getClass();
        Map map = fk2.b;
        map.getClass();
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            isInstance = k6f.b(num.intValue(), hifVar);
        } else {
            if (cls.isPrimitive()) {
                cls = oth.a(pi9.a(cls));
            }
            isInstance = cls.isInstance(hifVar);
        }
        if (isInstance) {
            if (lifVar instanceof w3a) {
                w3a w3aVar = (w3a) lifVar;
                hifVar.getClass();
                z96 z96Var = w3aVar.d;
                if (z96Var != null) {
                    aq aqVar = w3aVar.e;
                    aqVar.getClass();
                    juh.a(hifVar, aqVar, z96Var);
                }
            }
            hifVar.getClass();
            return hifVar;
        }
        kr7 kr7Var = new kr7((a43) this.d);
        ((LinkedHashMap) kr7Var.a).put(jbi.e, str);
        try {
            r1 = lifVar.r1(fk2Var, kr7Var);
        } catch (Error unused) {
            r1 = lifVar.r1(fk2Var, y33.b);
        }
        r1.getClass();
        hif hifVar2 = (hif) linkedHashMap.put(str, r1);
        if (hifVar2 != null) {
            hifVar2.a();
        }
        return r1;
    }

    @Override
    public final void E0(int i, boolean z) {
        nsa nsaVar = (nsa) this.d;
        hqa hqaVar = (hqa) this.b;
        if (z) {
            boolean n0 = nsa.n0(hqaVar.y);
            nsaVar.f1[n0 ? 1 : 0] = i;
            if (!n0) {
                apa.C(i);
            } else if (nsaVar.Y(hqaVar.y) >= 5 || nsa.A0(hqaVar.y)) {
                apa.G(i);
            }
        }
        hqaVar.h.K1();
        nm.a4(hqaVar.h);
        hqaVar.g();
        nsaVar.I1(hqaVar, true);
        hqaVar.h.invalidate();
        d65 d65Var = nsaVar.W1;
        if (d65Var != null) {
            d65Var.g();
        }
    }

    @Override
    public final void F() {
        ((hqa) this.b).h.K1();
        nsa nsaVar = (nsa) this.d;
        nsaVar.C();
        d65 d65Var = nsaVar.W1;
        if (d65Var != null) {
            d65Var.g();
        }
    }

    @Override
    public final long G(int i) {
        boolean z;
        long[] jArr = (long[]) this.d;
        boolean z2 = false;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        wyh.f(z);
        if (i < jArr.length) {
            z2 = true;
        }
        wyh.f(z2);
        return jArr[i];
    }

    @Override
    public final void I(float f, float f2, int i, int i2) {
        hqa hqaVar = (hqa) this.b;
        hqaVar.s.x1(i);
        nsa.L1(hqaVar, hqaVar.h.getWidth());
        hqaVar.h.e0();
        if (i2 >= 0) {
            f = f2;
        } else {
            i2 = 0;
        }
        hqaVar.s.g1(i2, Math.round(f) - hqaVar.h.getPaddingTop());
    }

    @Override
    public final boolean K(float f) {
        int i;
        int i2;
        hqa hqaVar = (hqa) this.b;
        nsa nsaVar = (nsa) this.d;
        if (hqaVar != nsaVar.b0[0] || !nsa.s0(hqaVar) || ((i = hqaVar.y) != 0 && !nsa.n0(i))) {
            return false;
        }
        if ((!nsaVar.d1 || !nsa.n0(hqaVar.y)) && !nsaVar.Z0 && !nsaVar.r0() && !nsaVar.u0() && !hqaVar.h.getFastScroll().n && f >= hqaVar.h.getPaddingTop() - nsa.f0(hqaVar.s.J)) {
            gh9 adapter = hqaVar.h.getAdapter();
            if (adapter == null || ((i2 = adapter.b()) == 1 && adapter.d(0) == 2)) {
                i2 = 0;
            }
            if (i2 > 0 && !PhotoViewer.s0().W0()) {
                return true;
            }
        }
        return false;
    }

    public final String N() {
        String str;
        synchronized (((ArrayDeque) this.c)) {
            str = (String) ((ArrayDeque) this.c).peek();
        }
        return str;
    }

    public final void O(String str, String str2, String str3, String str4) {
        en4 en4Var = (en4) this.c;
        if (str2 != null && str3 != null) {
            en4Var.a();
            tn4 tn4Var = en4Var.c;
            String str5 = tn4Var.h;
            en4Var.a();
            String str6 = tn4Var.a;
            if (str5 != null) {
                URL url = new URL(zt6.q(str, ":", str4, mob.n("https://fcmregistrations.googleapis.com/v1/projects/", str5, "/registrations/", str3, "/topicSubscriptions/")));
                if (J()) {
                    StringBuilder n = mob.n("Topic ", str4, " for: ", str, " with url: ");
                    n.append(url);
                    Log.d("FirebaseMessaging", n.toString());
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("x-goog-api-key", str6);
                httpURLConnection.setRequestProperty("x-goog-firebase-installations-auth", str2);
                httpURLConnection.setDoOutput(false);
                try {
                    try {
                        int responseCode = httpURLConnection.getResponseCode();
                        String responseMessage = httpURLConnection.getResponseMessage();
                        try {
                            InputStream inputStream = httpURLConnection.getInputStream();
                            if (inputStream != null) {
                                inputStream.close();
                            }
                        } catch (IOException unused) {
                        }
                        try {
                            InputStream errorStream = httpURLConnection.getErrorStream();
                            if (errorStream != null) {
                                errorStream.close();
                            }
                        } catch (IOException unused2) {
                        }
                        httpURLConnection.disconnect();
                        if (responseCode >= 200 && responseCode < 300) {
                            if (J()) {
                                Log.d("FirebaseMessaging", h50.j("Topic ", str4, " for: ", str, " succeeded."));
                                return;
                            }
                            return;
                        } else if (responseCode != 404 && responseCode != 403) {
                            if (responseCode >= 500) {
                                ej6.n("INTERNAL_SERVER_ERROR");
                                return;
                            }
                            throw new IOException("Topic " + str4 + " failed with status: " + responseCode);
                        } else {
                            if (J()) {
                                Log.d("FirebaseMessaging", "Topic " + str4 + " failed: " + responseMessage);
                            }
                            ej6.n(zt6.p("Topic ", str4, " failed: ", responseMessage));
                            return;
                        }
                    } catch (IOException e2) {
                        throw new IOException("SERVICE_NOT_AVAILABLE", e2);
                    }
                } catch (Throwable th) {
                    try {
                        InputStream inputStream2 = httpURLConnection.getInputStream();
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                    } catch (IOException unused3) {
                    }
                    try {
                        InputStream errorStream2 = httpURLConnection.getErrorStream();
                        if (errorStream2 != null) {
                            errorStream2.close();
                        }
                    } catch (IOException unused4) {
                    }
                    httpURLConnection.disconnect();
                    throw th;
                }
            }
            ej6.n("Project ID or API Key is missing");
            return;
        }
        ej6.n("FIS auth token or FIS ID is empty");
    }

    public final void P(eo9 eo9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(eo9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) eo9Var, (eo9) serializable);
    }

    public final void Q() {
        ((TypedArray) this.c).recycle();
    }

    public final boolean R(Object obj) {
        boolean remove;
        synchronized (((ArrayDeque) this.c)) {
            remove = ((ArrayDeque) this.c).remove(obj);
            if (remove) {
                ((ScheduledThreadPoolExecutor) this.d).execute(new l8a(this, (byte) 28));
            }
        }
        return remove;
    }

    @Override
    public final void U() {
        nsa nsaVar = (nsa) this.d;
        hqa hqaVar = (hqa) this.b;
        nsaVar.I1(hqaVar, true);
        int i = lra.T;
        hqaVar.g();
        hqaVar.h.invalidate();
        d65 d65Var = nsaVar.W1;
        if (d65Var != null) {
            d65Var.g();
        }
    }

    @Override
    public final List V(long j) {
        List list = (List) this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            long[] jArr = (long[]) this.c;
            int i2 = i << 1;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                z0g z0gVar = (z0g) list.get(i);
                k63 k63Var = z0gVar.a;
                if (k63Var.e == -3.4028235E38f) {
                    arrayList2.add(z0gVar);
                } else {
                    arrayList.add(k63Var);
                }
            }
        }
        Collections.sort(arrayList2, new wxf((byte) 2));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            k63 k63Var2 = ((z0g) arrayList2.get(i3)).a;
            arrayList.add(new k63(k63Var2.a, k63Var2.b, k63Var2.c, k63Var2.d, (-1) - i3, 1, k63Var2.g, k63Var2.h, k63Var2.i, k63Var2.n, k63Var2.o, k63Var2.j, k63Var2.k, k63Var2.l, k63Var2.m, k63Var2.p, k63Var2.q, k63Var2.r));
        }
        return arrayList;
    }

    @Override
    public final void Y() {
        ((hqa) this.b).h.P0(true);
    }

    @Override
    public final void a() {
        ((nr1) this.b).c(false);
        ((e) this.c).presentFragment(new yv1((Bundle) this.d));
    }

    @Override
    public final void c() {
        ubf ubfVar;
        boolean[] zArr = (boolean[]) this.b;
        if (!zArr[0] && (ubfVar = (ubf) this.c) != null) {
            zArr[0] = true;
            ubfVar.a(Boolean.TRUE);
        }
        nm.i3(new h((v41) this.d, (byte) 1), 200L);
    }

    @Override
    public final int d(View view) {
        if ((view instanceof qsa) && (view.getLayoutParams() instanceof oh9)) {
            ((hqa) this.b).h.getClass();
            int U = RecyclerView.U(view);
            if (U != -1) {
                return U;
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final int d0(Object obj) {
        pfb pfbVar;
        dsa[] dsaVarArr = ((nsa) this.d).i1;
        gh9 adapter = ((hqa) this.b).h.getAdapter();
        if (adapter instanceof lsa) {
            lsa lsaVar = (lsa) adapter;
            ArrayList arrayList = lsaVar.r;
            int indexOf = arrayList.indexOf(obj);
            if (indexOf >= 0) {
                return indexOf;
            }
            if ((obj instanceof dc7) && (pfbVar = lsaVar.s) != null) {
                int H = H((dc7) obj, pfbVar.i);
                if (H >= 0) {
                    return arrayList.size() + H;
                }
                return Integer.MIN_VALUE;
            }
            return Integer.MIN_VALUE;
        } else if (obj instanceof dc7) {
            int H2 = H((dc7) obj, dsaVarArr[0].a);
            if (H2 >= 0) {
                return dsaVarArr[0].m + H2;
            }
            return Integer.MIN_VALUE;
        } else {
            return Integer.MIN_VALUE;
        }
    }

    @Override
    public final void e(r88 r88Var) {
        long d;
        long j;
        ((bre) this.c).getClass();
        String str = lbf.a;
        bre breVar = (bre) this.c;
        synchronized (breVar) {
            long j2 = breVar.c;
            if (j2 != -9223372036854775807L) {
                d = j2 + breVar.b;
            } else {
                d = breVar.d();
            }
            j = d;
        }
        long e2 = ((bre) this.c).e();
        if (j != -9223372036854775807L && e2 != -9223372036854775807L) {
            et4 et4Var = (et4) this.b;
            if (e2 != et4Var.y) {
                dt4 a = et4Var.a();
                a.x = e2;
                et4 et4Var2 = new et4(a);
                this.b = et4Var2;
                ((e0f) this.d).g(et4Var2);
            }
            int a2 = r88Var.a();
            ((e0f) this.d).e(a2, r88Var);
            ((e0f) this.d).a(j, 1, a2, 0, null);
        }
    }

    @Override
    public final void f(bre breVar, zb4 zb4Var, g5f g5fVar) {
        this.c = breVar;
        g5fVar.a();
        g5fVar.b();
        e0f Z0 = zb4Var.Z0(g5fVar.d, 5);
        this.d = Z0;
        Z0.g((et4) this.b);
    }

    @Override
    public final int g(long j) {
        long[] jArr = (long[]) this.d;
        int b = lbf.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override
    public final Object mo6get() {
        switch (this.a) {
            case 13:
                return new cl2((Context) ((t9) this.b).a, (a2a) ((e79) this.c).mo6get(), (nc0) ((yji) this.d).mo6get(), (byte) 22);
            case 14:
                return new yla((jz2) ((zd3) this.b).b, (upe) ((d79) this.c).mo6get(), (p93) ((d79) this.d).mo6get());
            default:
                return new h4f(new Object(), new yji((byte) 29), (lf3) ((vn2) this.b).mo6get(), (dc0) ((us2) this.c).mo6get(), (zzf) ((zia) this.d).mo6get());
        }
    }

    @Override
    public final boolean i() {
        return !((nsa) this.d).a;
    }

    @Override
    public final int k0() {
        return nm.M(18.0f);
    }

    @Override
    public final int l() {
        return 0;
    }

    @Override
    public final void m(ArrayList arrayList) {
        String str;
        if (!arrayList.isEmpty()) {
            str = ((nha) arrayList.get(0)).c;
        } else {
            str = null;
        }
        String str2 = str;
        if (str2 == null) {
            return;
        }
        Utilities.e.b(new pz8(str2, (vbf) this.b, (e) this.c, (ubf) this.d, (byte) 8));
    }

    @Override
    public final void o(ArrayList arrayList) {
        bgf bgfVar = (bgf) this.d;
        if (bgfVar.b == ((uhb) this.c)) {
            bgfVar.g = arrayList;
        }
    }

    @Override
    public final int o0() {
        return ((long[]) this.d).length;
    }

    @Override
    public final void onError(yff yffVar, Exception exc) {
        bkb bkbVar = ((tw8) this.d).R;
        if (bkbVar != null) {
            bkbVar.run();
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        fib fibVar = (fib) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        tw8 tw8Var = (tw8) this.d;
        p20 p20Var = tw8Var.L;
        if (p20Var != null && p20Var.g) {
            int i = tw8Var.f;
            int i2 = tw8Var.h;
            p20Var.d = true;
            p20Var.e = i;
            p20Var.f = i2;
            jz4 jz4Var = (jz4) p20Var.c;
            if (jz4Var != null) {
                jz4Var.a(Integer.valueOf(i), Integer.valueOf(p20Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable != null) {
            tw8Var.post(runnable);
            runnableArr[0] = null;
            Bitmap bitmap = tw8Var.a;
            if (bitmap != null) {
                bitmap.recycle();
                if (fibVar.M0 == tw8Var.a) {
                    fibVar.M0 = null;
                }
                tw8Var.a = null;
                tw8Var.invalidate();
                return;
            }
            return;
        }
        udf udfVar = tw8Var.n;
        if (udfVar != null) {
            if (p20Var == null || !p20Var.g) {
                udfVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new oc8(this, fibVar, (byte) 29)).start();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        tw8 tw8Var = (tw8) this.d;
        yff yffVar = tw8Var.e;
        if (yffVar == null) {
            return;
        }
        boolean c0 = yffVar.c0();
        sw8 sw8Var = tw8Var.O;
        if (c0) {
            nm.h3(sw8Var);
        } else {
            nm.r(sw8Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((tw8) this.d).h();
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        tw8 tw8Var = (tw8) this.d;
        fib fibVar = (fib) this.b;
        if (fibVar != null) {
            eib V = tw8Var.e.V(fibVar.d1);
            fibVar.d1 = V;
            udf udfVar = tw8Var.n;
            if (udfVar != null) {
                udfVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        tw8Var.f = i4;
        int i5 = (int) (i2 * f);
        tw8Var.h = i5;
        if (fibVar != null && (fibVar.k0 != i4 || fibVar.l0 != i5)) {
            fibVar.k0 = i4;
            fibVar.l0 = i5;
            fibVar.z();
        }
        tw8Var.a();
        udf udfVar2 = tw8Var.n;
        if (udfVar2 != null) {
            int i6 = tw8Var.f;
            int i7 = tw8Var.h;
            udfVar2.d = i6;
            udfVar2.e = i7;
            mk4 mk4Var = udfVar2.b;
            if (mk4Var != null) {
                mk4Var.postRunnable(new jk4(mk4Var, i6, i7, (byte) 0));
            }
        }
    }

    @Override
    public final void p(long j, long j2, boolean z) {
        ((xd1) this.b).f(j, j2, z);
    }

    @Override
    public final void p0(xd5 xd5Var) {
        int i;
        int[] iArr;
        int i2;
        s22 s22Var = (s22) this.c;
        hqa hqaVar = (hqa) this.b;
        gh9 adapter = hqaVar.h.getAdapter();
        if (adapter == null || ((i = adapter.b()) == 1 && adapter.d(0) == 2)) {
            i = 0;
        }
        int paddingBottom = hqaVar.h.getPaddingBottom();
        xd5Var.j = false;
        xd5Var.k = false;
        xd5Var.l = i;
        xd5Var.m = 0;
        xd5Var.n = paddingBottom;
        int width = hqaVar.h.getWidth();
        for (int i3 : (int[]) xd5Var.c.clone()) {
            int f0 = nsa.f0(i3);
            s22Var.b(width, f0, i3, f0);
            int i4 = s22Var.c;
            if (hqaVar.h.getAdapter() instanceof lsa) {
                i2 = (int) (i4 * 1.25f);
            } else {
                i2 = i4;
            }
            int i5 = s22Var.b;
            int i6 = s22Var.d;
            int i7 = s22Var.c;
            int i8 = s22Var.a;
            xd5Var.p(i3, i4, i2, i5, i6, oq1.i(i8, 1, i5, i7 * i8), 0);
        }
    }

    @Override
    public final Object q(int i) {
        if (i >= 0) {
            gh9 adapter = ((hqa) this.b).h.getAdapter();
            if (adapter instanceof lsa) {
                lsa lsaVar = (lsa) adapter;
                ArrayList arrayList = lsaVar.r;
                if (i < arrayList.size()) {
                    return arrayList.get(i);
                }
                int size = i - arrayList.size();
                pfb pfbVar = lsaVar.s;
                if (pfbVar != null && size < pfbVar.i.size()) {
                    return lsaVar.s.i.get(size);
                }
                return null;
            }
            dsa dsaVar = ((nsa) this.d).i1[0];
            ArrayList arrayList2 = dsaVar.a;
            int i2 = i - dsaVar.m;
            if (i2 >= 0 && i2 < arrayList2.size()) {
                return arrayList2.get(i2);
            }
            return null;
        }
        return null;
    }

    @Override
    public final void r(boolean z) {
        ((nr1) this.b).c(false);
        ((e) this.c).presentFragment(new yv1((Bundle) this.d));
    }

    @Override
    public final float r0() {
        return ((hqa) this.b).h.getPaddingTop();
    }

    public final String s(int i, long j, long j2, String str) {
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.d;
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            int size = arrayList2.size();
            ArrayList arrayList3 = (ArrayList) this.c;
            if (i2 < size) {
                sb.append((String) arrayList3.get(i2));
                if (((Integer) arrayList2.get(i2)).intValue() == 1) {
                    sb.append(str);
                } else if (((Integer) arrayList2.get(i2)).intValue() == 2) {
                    sb.append(String.format(Locale.US, (String) arrayList.get(i2), Long.valueOf(j)));
                } else if (((Integer) arrayList2.get(i2)).intValue() == 3) {
                    sb.append(String.format(Locale.US, (String) arrayList.get(i2), Integer.valueOf(i)));
                } else if (((Integer) arrayList2.get(i2)).intValue() == 4) {
                    sb.append(String.format(Locale.US, (String) arrayList.get(i2), Long.valueOf(j2)));
                }
                i2++;
            } else {
                sb.append((String) arrayList3.get(arrayList2.size()));
                return sb.toString();
            }
        }
    }

    @Override
    public final void t() {
        bgf bgfVar = (bgf) this.d;
        if (bgfVar.b != ((uhb) this.c)) {
            return;
        }
        bgfVar.m();
        bgfVar.a.a();
    }

    public final String toString() {
        int i = 0;
        switch (this.a) {
            case 2:
                StringBuilder sb = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                ao7 ao7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ao7 ao7Var2 = (ao7) obj;
                    if (ao7Var != null) {
                        sb.append(",");
                    }
                    sb.append(ao7Var2.toString());
                    ao7Var = ao7Var2;
                }
                return sb.toString();
            case 3:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                ey3 ey3Var = (ey3) this.c;
                String str = "";
                while (true) {
                    ey3Var = (ey3) ey3Var.c;
                    if (ey3Var != null) {
                        Object obj2 = ey3Var.b;
                        sb2.append(str);
                        if (obj2 != null && obj2.getClass().isArray()) {
                            String deepToString = Arrays.deepToString(new Object[]{obj2});
                            sb2.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                        } else {
                            sb2.append(obj2);
                        }
                        str = ", ";
                    } else {
                        sb2.append('}');
                        return sb2.toString();
                    }
                }
                break;
            case 9:
                return (String) this.b;
            default:
                return super.toString();
        }
    }

    @Override
    public final void u(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bufferInfo.size);
        byteBuffer.position(bufferInfo.offset);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        allocateDirect.put(byteBuffer).flip();
        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
        bufferInfo2.set(0, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
        ((ArrayList) this.c).add(allocateDirect);
        ((ArrayList) this.d).add(bufferInfo2);
    }

    public final ColorStateList x(int i) {
        int resourceId;
        ColorStateList g;
        TypedArray typedArray = (TypedArray) this.c;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0 && (g = pe.g((Context) this.b, resourceId)) != null) {
            return g;
        }
        return typedArray.getColorStateList(i);
    }

    @Override
    public final void y(MediaFormat mediaFormat) {
        this.b = mediaFormat;
    }

    public final Drawable z(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.c;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0) {
            return wsg.a((Context) this.b, resourceId);
        }
        return typedArray.getDrawable(i);
    }

    @Override
    public final void E() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void k() {
    }

    @Override
    public final void t0() {
    }

    @Override
    public final void onSeekFinished(al alVar) {
    }

    @Override
    public final void onSeekStarted(al alVar) {
    }

    @Override
    public final void onRenderedFirstFrame(al alVar) {
    }

    public cc7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public cc7(Object obj, Object obj2, Object obj3, byte b, byte b2) {
        this.a = b;
        this.b = obj3;
        this.c = obj;
        this.d = obj2;
    }

    public cc7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public cc7(nif nifVar, lif lifVar, a43 a43Var) {
        this.a = (byte) 26;
        nifVar.getClass();
        lifVar.getClass();
        a43Var.getClass();
        this.b = nifVar;
        this.c = lifVar;
        this.d = a43Var;
    }

    public cc7(String str, Boolean bool, qe1 qe1Var, String str2) {
        this.a = (byte) 19;
        this.b = str;
        this.c = str2;
        this.d = qe1Var;
    }

    public cc7(ArrayList arrayList) {
        this.a = (byte) 29;
        this.b = DesugarCollections.unmodifiableList(new ArrayList(arrayList));
        this.c = new long[arrayList.size() << 1];
        for (int i = 0; i < arrayList.size(); i++) {
            z0g z0gVar = (z0g) arrayList.get(i);
            int i2 = i << 1;
            long[] jArr = (long[]) this.c;
            jArr[i2] = z0gVar.b;
            jArr[i2 + 1] = z0gVar.c;
        }
        long[] jArr2 = (long[]) this.c;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.d = copyOf;
        Arrays.sort(copyOf);
    }

    public cc7(View view) {
        this.a = (byte) 24;
        this.d = view;
        jdf jdfVar = new jdf(this, view);
        this.b = jdfVar;
        view.addOnLayoutChangeListener(jdfVar);
    }

    public cc7(String str, fo9[] fo9VarArr) {
        this.a = (byte) 9;
        System.currentTimeMillis();
        this.b = str;
        this.c = fo9VarArr;
        this.d = null;
    }

    public cc7(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.a = (byte) 16;
        this.c = new ArrayDeque();
        this.b = sharedPreferences;
        this.d = scheduledThreadPoolExecutor;
    }

    public cc7(Context context, TypedArray typedArray) {
        this.a = (byte) 18;
        this.b = context;
        this.c = typedArray;
    }

    public cc7(Context context, LocationManager locationManager) {
        this.a = (byte) 22;
        this.d = new Object();
        this.b = context;
        this.c = locationManager;
    }

    public cc7(String str, byte b) {
        this.a = b;
        switch (b) {
            case 4:
                dt4 dt4Var = new dt4();
                dt4Var.r = xn7.n("video/mp2t");
                dt4Var.s = xn7.n(str);
                this.b = new et4(dt4Var);
                return;
            default:
                ey3 ey3Var = new ey3((byte) 20, false);
                this.c = ey3Var;
                this.d = ey3Var;
                this.b = str;
                return;
        }
    }

    public cc7() {
        this.a = (byte) 12;
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    public cc7(View view, tjf tjfVar) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        this.a = (byte) 27;
        ge geVar = new ge(this, (byte) 21);
        this.b = view;
        this.c = tjfVar;
        view.addOnAttachStateChangeListener(geVar);
        if (!view.isAttachedToWindow() || (viewTreeObserver2 = (ViewTreeObserver) this.d) == (viewTreeObserver = view.getViewTreeObserver())) {
            return;
        }
        if (viewTreeObserver2 != null) {
            if (viewTreeObserver2.isAlive()) {
                ((ViewTreeObserver) this.d).removeOnPreDrawListener(tjfVar);
            }
            this.d = null;
        }
        this.d = viewTreeObserver;
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnPreDrawListener(tjfVar);
        }
    }

    public cc7(byte b) {
        this.a = b;
    }

    public cc7(Object[] objArr, Object[] objArr2) {
        this.a = (byte) 17;
        int length = objArr.length;
        int[] iArr = new int[length];
        HashMap hashMap = new HashMap();
        for (int i = 0; i < length; i++) {
            Object obj = objArr[i];
            Integer num = (Integer) hashMap.get(obj);
            if (num == null) {
                num = Integer.valueOf(hashMap.size());
                hashMap.put(obj, num);
            }
            iArr[i] = num.intValue();
        }
        this.b = iArr;
        this.c = v(objArr, iArr);
        this.d = v(objArr2, iArr);
    }

    public cc7(nsa nsaVar, hqa hqaVar) {
        this.a = (byte) 15;
        this.d = nsaVar;
        this.c = new s22();
        this.b = hqaVar;
    }

    @Override
    public final void h(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
    }
}
