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
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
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
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.xmlpull.v1.XmlPullParserException;
public final class e29 implements zzc, en8, kr9, b6a, uc9, tc9, yg5, ch5, kpb, owb, OnCompleteListener, qp9 {
    public static e29 e;
    public final byte a;
    public final Object b;
    public Object c;
    public Object d;

    public e29(ArrayList arrayList) {
        this.a = (byte) 24;
        this.b = DesugarCollections.unmodifiableList(new ArrayList(arrayList));
        this.c = new long[arrayList.size() << 1];
        for (int i = 0; i < arrayList.size(); i++) {
            zkd zkdVar = (zkd) arrayList.get(i);
            int i2 = i << 1;
            long[] jArr = (long[]) this.c;
            jArr[i2] = zkdVar.b;
            jArr[i2 + 1] = zkdVar.c;
        }
        long[] jArr2 = (long[]) this.c;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.d = copyOf;
        Arrays.sort(copyOf);
    }

    public static Object[] B(Object[] objArr, int[] iArr) {
        int length = objArr.length;
        Class<?> componentType = objArr.getClass().getComponentType();
        v0c v0cVar = j1c.a0;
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

    public static e29 C(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        e29 e29Var = new e29(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) e29Var.c)) {
            ((ArrayDeque) e29Var.c).clear();
            String string = ((SharedPreferences) e29Var.b).getString("topic_operation_queue", "");
            if (!TextUtils.isEmpty(string) && string.contains(",")) {
                String[] split = string.split(",", -1);
                if (split.length == 0) {
                    Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                }
                for (String str : split) {
                    if (!TextUtils.isEmpty(str)) {
                        ((ArrayDeque) e29Var.c).add(str);
                    }
                }
                return e29Var;
            }
            return e29Var;
        }
    }

    public static int P(ug7 ug7Var, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ug7 ug7Var2 = (ug7) arrayList.get(i);
            if (ug7Var2 == ug7Var || (ug7Var2.f1() == ug7Var.f1() && ug7.B0(ug7Var2.k) == ug7.B0(ug7Var.k))) {
                return i;
            }
        }
        return -1;
    }

    public static boolean S() {
        if (!Log.isLoggable("FirebaseMessaging", 3)) {
            if (Build.VERSION.SDK_INT != 23 || !Log.isLoggable("FirebaseMessaging", 3)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static e29 T(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new e29(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public static e29 w(View view) {
        return new e29(view);
    }

    public static Object z(Task task) {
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

    public final String A(int i, long j, long j2, String str) {
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.c;
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            int size = arrayList2.size();
            ArrayList arrayList3 = (ArrayList) this.b;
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

    public final ColorStateList D(int i) {
        int resourceId;
        ColorStateList g;
        TypedArray typedArray = (TypedArray) this.c;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0 && (g = ud.g((Context) this.b, resourceId)) != null) {
            return g;
        }
        return typedArray.getColorStateList(i);
    }

    @Override
    public final void E() {
        m0b m0bVar = (m0b) this.d;
        qxa qxaVar = (qxa) this.b;
        m0bVar.G1(qxaVar, true);
        int i = hza.T;
        qxaVar.g();
        qxaVar.h.invalidate();
        b95 b95Var = m0bVar.V1;
        if (b95Var != null) {
            b95Var.g();
        }
    }

    @Override
    public final void F() {
        ((qxa) this.b).h.O0(true);
    }

    public final Drawable G(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.c;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0) {
            return tce.a((Context) this.b, resourceId);
        }
        return typedArray.getDrawable(i);
    }

    public final Drawable H(int i) {
        int resourceId;
        Drawable f;
        if (((TypedArray) this.c).hasValue(i) && (resourceId = ((TypedArray) this.c).getResourceId(i, 0)) != 0) {
            gq a = gq.a();
            Context context = (Context) this.b;
            synchronized (a) {
                f = a.a.f(resourceId, context, true);
            }
            return f;
        }
        return null;
    }

    public final Typeface I(int i, int i2, jr jrVar) {
        jr jrVar2;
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
            ThreadLocal threadLocal = tt9.a;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence != null) {
                    String charSequence2 = charSequence.toString();
                    if (!charSequence2.startsWith("res/")) {
                        jrVar.f();
                        return null;
                    }
                    int i3 = typedValue.assetCookie;
                    mu6 mu6Var = pqc.b;
                    Typeface typeface = (Typeface) mu6Var.a(pqc.b(resources, resourceId, charSequence2, i3, i2));
                    if (typeface != null) {
                        new Handler(Looper.getMainLooper()).post(new of9(jrVar, typeface, (byte) 24));
                        return typeface;
                    }
                    try {
                        if (charSequence2.toLowerCase().endsWith(".xml")) {
                            vv4 a = c9f.a(resources.getXml(resourceId), resources);
                            if (a == null) {
                                try {
                                    Log.e("ResourcesCompat", "Failed to find font-family tag");
                                    jrVar.f();
                                    return null;
                                } catch (IOException e2) {
                                    iOException = e2;
                                    jrVar2 = jrVar;
                                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                                    jrVar2.f();
                                    return null;
                                } catch (XmlPullParserException e3) {
                                    xmlPullParserException = e3;
                                    jrVar2 = jrVar;
                                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                                    jrVar2.f();
                                    return null;
                                }
                            }
                            try {
                                return pqc.a(context, a, resources, resourceId, charSequence2, typedValue.assetCookie, i2, jrVar);
                            } catch (IOException e4) {
                                e = e4;
                                jrVar2 = jrVar;
                                iOException = e;
                                Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                                jrVar2.f();
                                return null;
                            } catch (XmlPullParserException e5) {
                                e = e5;
                                jrVar2 = jrVar;
                                xmlPullParserException = e;
                                Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                                jrVar2.f();
                                return null;
                            }
                        }
                        jrVar2 = jrVar;
                        try {
                            int i4 = typedValue.assetCookie;
                            Typeface d = pqc.a.d(context, resources, resourceId, charSequence2, i2);
                            if (d != null) {
                                mu6Var.b(pqc.b(resources, resourceId, charSequence2, i4, i2), d);
                                new Handler(Looper.getMainLooper()).post(new of9(jrVar2, d, (byte) 24));
                            } else {
                                jrVar2.f();
                            }
                            return d;
                        } catch (IOException e6) {
                            e = e6;
                            iOException = e;
                            Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                            jrVar2.f();
                            return null;
                        } catch (XmlPullParserException e7) {
                            e = e7;
                            xmlPullParserException = e;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                            jrVar2.f();
                            return null;
                        }
                    } catch (IOException e8) {
                        e = e8;
                        jrVar2 = jrVar;
                    } catch (XmlPullParserException e9) {
                        e = e9;
                        jrVar2 = jrVar;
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

    public final void J(lb5 lb5Var) {
        try {
            kmf kmfVar = (kmf) this.c;
            cvd cvdVar = new cvd(lb5Var);
            Parcel R = kmfVar.R();
            u6e.c(R, cvdVar);
            kmfVar.V(R, 9);
        } catch (RemoteException e2) {
            hpd.i(e2);
        }
    }

    @Override
    public final int K(Object obj) {
        onb onbVar;
        b0b[] b0bVarArr = ((m0b) this.d).g1;
        gn9 adapter = ((qxa) this.b).h.getAdapter();
        if (adapter instanceof j0b) {
            j0b j0bVar = (j0b) adapter;
            ArrayList arrayList = j0bVar.r;
            int indexOf = arrayList.indexOf(obj);
            if (indexOf >= 0) {
                return indexOf;
            }
            if ((obj instanceof ug7) && (onbVar = j0bVar.s) != null) {
                int P = P((ug7) obj, onbVar.i);
                if (P >= 0) {
                    return arrayList.size() + P;
                }
                return Integer.MIN_VALUE;
            }
            return Integer.MIN_VALUE;
        } else if (obj instanceof ug7) {
            int P2 = P((ug7) obj, b0bVarArr[0].a);
            if (P2 >= 0) {
                return b0bVarArr[0].m + P2;
            }
            return Integer.MIN_VALUE;
        } else {
            return Integer.MIN_VALUE;
        }
    }

    public final h2d L(xl2 xl2Var, String str) {
        boolean isInstance;
        h2d q;
        k2d k2dVar = (k2d) this.c;
        m2d m2dVar = (m2d) this.b;
        m2dVar.getClass();
        LinkedHashMap linkedHashMap = m2dVar.a;
        h2d h2dVar = (h2d) linkedHashMap.get(str);
        Class cls = xl2Var.a;
        cls.getClass();
        Map map = xl2.b;
        map.getClass();
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            isInstance = oqc.g(num.intValue(), h2dVar);
        } else {
            if (cls.isPrimitive()) {
                cls = ldf.a(po9.a(cls));
            }
            isInstance = cls.isInstance(h2dVar);
        }
        if (isInstance) {
            if (k2dVar instanceof laa) {
                laa laaVar = (laa) k2dVar;
                h2dVar.getClass();
                we6 we6Var = laaVar.d;
                if (we6Var != null) {
                    pp ppVar = laaVar.e;
                    ppVar.getClass();
                    eef.a(h2dVar, ppVar, we6Var);
                }
            }
            h2dVar.getClass();
            return h2dVar;
        }
        cw7 cw7Var = new cw7((b63) this.d);
        ((LinkedHashMap) cw7Var.a).put(pvf.e, str);
        try {
            q = k2dVar.q(xl2Var, cw7Var);
        } catch (Error unused) {
            q = k2dVar.q(xl2Var, z53.b);
        }
        q.getClass();
        h2d h2dVar2 = (h2d) linkedHashMap.put(str, q);
        if (h2dVar2 != null) {
            h2dVar2.a();
        }
        return q;
    }

    @Override
    public final void M(bh5 bh5Var) {
        int i;
        int[] iArr;
        int i2;
        z32 z32Var = (z32) this.c;
        qxa qxaVar = (qxa) this.b;
        gn9 adapter = qxaVar.h.getAdapter();
        if (adapter == null || ((i = adapter.b()) == 1 && adapter.d(0) == 2)) {
            i = 0;
        }
        int paddingBottom = qxaVar.h.getPaddingBottom();
        bh5Var.j = false;
        bh5Var.k = false;
        bh5Var.l = i;
        bh5Var.m = 0;
        bh5Var.n = paddingBottom;
        int width = qxaVar.h.getWidth();
        for (int i3 : (int[]) bh5Var.c.clone()) {
            int d0 = m0b.d0(i3);
            z32Var.b(width, d0, i3, d0);
            int i4 = z32Var.c;
            if (qxaVar.h.getAdapter() instanceof j0b) {
                i2 = (int) (i4 * 1.25f);
            } else {
                i2 = i4;
            }
            int i5 = z32Var.b;
            int i6 = z32Var.d;
            int i7 = z32Var.c;
            int i8 = z32Var.a;
            bh5Var.p(i3, i4, i2, i5, i6, fr1.i(i8, 1, i5, i7 * i8), 0);
        }
    }

    @Override
    public final float N() {
        return ((qxa) this.b).h.getPaddingTop();
    }

    @Override
    public final int Q() {
        return ((qxa) this.b).s.J;
    }

    @Override
    public final void R(int i, boolean z) {
        m0b m0bVar = (m0b) this.d;
        qxa qxaVar = (qxa) this.b;
        if (z) {
            boolean l0 = m0b.l0(qxaVar.y);
            m0bVar.d1[l0 ? 1 : 0] = i;
            if (!l0) {
                hwa.A(i);
            } else if (m0bVar.W(qxaVar.y) >= 5 || m0b.y0(qxaVar.y)) {
                hwa.E(i);
            }
        }
        qxaVar.h.I1();
        cm.Y3(qxaVar.h);
        qxaVar.g();
        m0bVar.G1(qxaVar, true);
        qxaVar.h.invalidate();
        b95 b95Var = m0bVar.V1;
        if (b95Var != null) {
            b95Var.g();
        }
    }

    public final String U() {
        String str;
        synchronized (((ArrayDeque) this.c)) {
            str = (String) ((ArrayDeque) this.c).peek();
        }
        return str;
    }

    public final void V(String str, String str2, String str3, String str4) {
        aq4 aq4Var = (aq4) this.c;
        if (str2 != null && str3 != null) {
            aq4Var.a();
            pq4 pq4Var = aq4Var.c;
            String str5 = pq4Var.h;
            aq4Var.a();
            String str6 = pq4Var.a;
            if (str5 != null) {
                URL url = new URL(ny6.o(str, ":", str4, cyb.j("https://fcmregistrations.googleapis.com/v1/projects/", str5, "/registrations/", str3, "/topicSubscriptions/")));
                if (S()) {
                    StringBuilder j = cyb.j("Topic ", str4, " for: ", str, " with url: ");
                    j.append(url);
                    Log.d("FirebaseMessaging", j.toString());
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
                            if (S()) {
                                Log.d("FirebaseMessaging", y40.j("Topic ", str4, " for: ", str, " succeeded."));
                                return;
                            }
                            return;
                        } else if (responseCode != 404 && responseCode != 403) {
                            if (responseCode >= 500) {
                                nn6.o("INTERNAL_SERVER_ERROR");
                                return;
                            }
                            throw new IOException("Topic " + str4 + " failed with status: " + responseCode);
                        } else {
                            if (S()) {
                                Log.d("FirebaseMessaging", "Topic " + str4 + " failed: " + responseMessage);
                            }
                            nn6.o(ny6.n("Topic ", str4, " failed: ", responseMessage));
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
            nn6.o("Project ID or API Key is missing");
            return;
        }
        nn6.o("FIS auth token or FIS ID is empty");
    }

    public final void W(fu9 fu9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(fu9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) fu9Var, (fu9) serializable);
    }

    public final void X() {
        ((TypedArray) this.c).recycle();
    }

    public final boolean Y(Object obj) {
        boolean remove;
        synchronized (((ArrayDeque) this.c)) {
            remove = ((ArrayDeque) this.c).remove(obj);
            if (remove) {
                ((ScheduledThreadPoolExecutor) this.d).execute(new cla(this, (byte) 19));
            }
        }
        return remove;
    }

    @Override
    public final int a(long j) {
        long[] jArr = (long[]) this.d;
        int b = ovc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z;
        c5e c5eVar = (c5e) this.b;
        String str = (String) this.c;
        be6 be6Var = (be6) this.d;
        l7g l7gVar = (l7g) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        if (c5eVar.G == 2) {
            z = true;
        } else {
            z = false;
        }
        mif.j("Not connected to device", z);
        exd exdVar = (exd) l7gVar.k();
        Parcel R = exdVar.R();
        R.writeString(str);
        l6e.c(R, be6Var);
        exdVar.W(R, 13);
        synchronized (c5eVar.s) {
            if (c5eVar.p != null) {
                c5eVar.i(2477);
            }
            c5eVar.p = taskCompletionSource;
        }
    }

    @Override
    public final void b() {
        yvc yvcVar;
        boolean[] zArr = (boolean[]) this.b;
        if (!zArr[0] && (yvcVar = (yvc) this.c) != null) {
            zArr[0] = true;
            yvcVar.a(Boolean.TRUE);
        }
        cm.g3(new h((d51) this.d, (byte) 1), 200L);
    }

    @Override
    public final int c(View view) {
        if ((view instanceof p0b) && (view.getLayoutParams() instanceof on9)) {
            ((qxa) this.b).h.getClass();
            int U = RecyclerView.U(view);
            if (U != -1) {
                return U;
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final long d(int i) {
        boolean z;
        long[] jArr = (long[]) this.d;
        boolean z2 = false;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        nif.f(z);
        if (i < jArr.length) {
            z2 = true;
        }
        nif.f(z2);
        return jArr[i];
    }

    @Override
    public final boolean g() {
        return !((m0b) this.d).a;
    }

    @Override
    public final Object mo4get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                return new re3((Context) ((v9) obj).a, (p8a) ((uc9) this.c).mo4get(), (fc0) ((ipf) this.d).mo4get(), (byte) 17);
            case 9:
                return new eta((i13) ((x16) obj).a, (lac) ((tc9) this.c).mo4get(), (pb3) ((tc9) this.d).mo4get());
            default:
                return new ioc(new Object(), new ipf((byte) 29), (jh3) ((pp2) obj).mo4get(), (vb0) ((igc) this.c).mo4get(), (zjd) ((zpa) this.d).mo4get());
        }
    }

    @Override
    public final List h(long j) {
        List list = (List) this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            long[] jArr = (long[]) this.c;
            int i2 = i << 1;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                zkd zkdVar = (zkd) list.get(i);
                k83 k83Var = zkdVar.a;
                if (k83Var.e == -3.4028235E38f) {
                    arrayList2.add(zkdVar);
                } else {
                    arrayList.add(k83Var);
                }
            }
        }
        Collections.sort(arrayList2, new lfa((byte) 26));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            k83 k83Var2 = ((zkd) arrayList2.get(i3)).a;
            arrayList.add(new k83(k83Var2.a, k83Var2.b, k83Var2.c, k83Var2.d, (-1) - i3, 1, k83Var2.g, k83Var2.h, k83Var2.i, k83Var2.n, k83Var2.o, k83Var2.j, k83Var2.k, k83Var2.l, k83Var2.m, k83Var2.p, k83Var2.q, k83Var2.r));
        }
        return arrayList;
    }

    @Override
    public final void i(ArrayList arrayList) {
        String str;
        if (!arrayList.isEmpty()) {
            str = ((moa) arrayList.get(0)).c;
        } else {
            str = null;
        }
        if (str == null) {
            return;
        }
        Utilities.e.b(new y49(str, (zvc) this.b, (e) this.c, (yvc) this.d));
    }

    @Override
    public final int j() {
        return 0;
    }

    @Override
    public final Object k(int i) {
        if (i >= 0) {
            gn9 adapter = ((qxa) this.b).h.getAdapter();
            if (adapter instanceof j0b) {
                j0b j0bVar = (j0b) adapter;
                ArrayList arrayList = j0bVar.r;
                if (i < arrayList.size()) {
                    return arrayList.get(i);
                }
                int size = i - arrayList.size();
                onb onbVar = j0bVar.s;
                if (onbVar != null && size < onbVar.i.size()) {
                    return j0bVar.s.i.get(size);
                }
                return null;
            }
            b0b b0bVar = ((m0b) this.d).g1[0];
            ArrayList arrayList2 = b0bVar.a;
            int i2 = i - b0bVar.m;
            if (i2 >= 0 && i2 < arrayList2.size()) {
                return arrayList2.get(i2);
            }
            return null;
        }
        return null;
    }

    @Override
    public final int l() {
        return ((long[]) this.d).length;
    }

    @Override
    public final void m(ArrayList arrayList) {
        d0d d0dVar = (d0d) this.d;
        if (d0dVar.b == ((ppb) this.c)) {
            d0dVar.g = arrayList;
        }
    }

    @Override
    public final int n() {
        return cm.M(18.0f);
    }

    @Override
    public final void onComplete(Task task) {
        String str = (String) this.c;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.d;
        j3b j3bVar = ((i6a) this.b).a;
        synchronized (j3bVar) {
            j3bVar.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    @Override
    public final void onError(b0d b0dVar, Exception exc) {
        zrb zrbVar = ((f29) this.d).R;
        if (zrbVar != null) {
            zrbVar.run();
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        aqb aqbVar = (aqb) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        f29 f29Var = (f29) this.d;
        f20 f20Var = f29Var.L;
        if (f20Var != null && f20Var.g) {
            int i = f29Var.f;
            int i2 = f29Var.h;
            f20Var.d = true;
            f20Var.e = i;
            f20Var.f = i2;
            k25 k25Var = (k25) f20Var.c;
            if (k25Var != null) {
                k25Var.a(Integer.valueOf(i), Integer.valueOf(f20Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable != null) {
            f29Var.post(runnable);
            runnableArr[0] = null;
            Bitmap bitmap = f29Var.a;
            if (bitmap != null) {
                bitmap.recycle();
                if (aqbVar.M0 == f29Var.a) {
                    aqbVar.M0 = null;
                }
                f29Var.a = null;
                f29Var.invalidate();
                return;
            }
            return;
        }
        xxc xxcVar = f29Var.n;
        if (xxcVar != null) {
            if (f20Var == null || !f20Var.g) {
                xxcVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new ik8(this, aqbVar, (byte) 24)).start();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        f29 f29Var = (f29) this.d;
        b0d b0dVar = f29Var.e;
        if (b0dVar == null) {
            return;
        }
        boolean c0 = b0dVar.c0();
        d29 d29Var = f29Var.O;
        if (c0) {
            cm.f3(d29Var);
        } else {
            cm.r(d29Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((f29) this.d).h();
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        f29 f29Var = (f29) this.d;
        aqb aqbVar = (aqb) this.b;
        if (aqbVar != null) {
            zpb V = f29Var.e.V(aqbVar.d1);
            aqbVar.d1 = V;
            xxc xxcVar = f29Var.n;
            if (xxcVar != null) {
                xxcVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        f29Var.f = i4;
        int i5 = (int) (i2 * f);
        f29Var.h = i5;
        if (aqbVar != null && (aqbVar.k0 != i4 || aqbVar.l0 != i5)) {
            aqbVar.k0 = i4;
            aqbVar.l0 = i5;
            aqbVar.z();
        }
        f29Var.a();
        xxc xxcVar2 = f29Var.n;
        if (xxcVar2 != null) {
            int i6 = f29Var.f;
            int i7 = f29Var.h;
            xxcVar2.d = i6;
            xxcVar2.e = i7;
            gn4 gn4Var = xxcVar2.b;
            if (gn4Var != null) {
                gn4Var.postRunnable(new cn4(gn4Var, i6, i7, (byte) 0));
            }
        }
    }

    @Override
    public final void p(long j, long j2, boolean z) {
        ((le1) this.b).i(j, j2, z);
    }

    @Override
    public final void q(Canvas canvas, View view, long j) {
        ((qxa) this.b).h.drawChild(canvas, view, j);
    }

    @Override
    public final void r() {
        d0d d0dVar = (d0d) this.d;
        if (d0dVar.b != ((ppb) this.c)) {
            return;
        }
        d0dVar.d();
        d0dVar.a.a();
    }

    @Override
    public final void t() {
        ((qxa) this.b).h.I1();
        m0b m0bVar = (m0b) this.d;
        m0bVar.C();
        b95 b95Var = m0bVar.V1;
        if (b95Var != null) {
            b95Var.g();
        }
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                return (String) obj;
            case 29:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) obj);
                sb.append('{');
                hsa hsaVar = (hsa) this.c;
                String str = "";
                while (true) {
                    hsaVar = (hsa) hsaVar.c;
                    if (hsaVar != null) {
                        Object obj2 = hsaVar.b;
                        sb.append(str);
                        if (obj2 != null && obj2.getClass().isArray()) {
                            String deepToString = Arrays.deepToString(new Object[]{obj2});
                            sb.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                        } else {
                            sb.append(obj2);
                        }
                        str = ", ";
                    } else {
                        sb.append('}');
                        return sb.toString();
                    }
                }
                break;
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
        ((ArrayList) this.b).add(allocateDirect);
        ((ArrayList) this.c).add(bufferInfo2);
    }

    @Override
    public final void v(float f, float f2, int i, int i2) {
        qxa qxaVar = (qxa) this.b;
        qxaVar.s.x1(i);
        m0b.J1(qxaVar, qxaVar.h.getWidth());
        qxaVar.h.e0();
        if (i2 >= 0) {
            f = f2;
        } else {
            i2 = 0;
        }
        qxaVar.s.g1(i2, Math.round(f) - qxaVar.h.getPaddingTop());
    }

    @Override
    public final boolean x(float f) {
        int i;
        int i2;
        qxa qxaVar = (qxa) this.b;
        m0b m0bVar = (m0b) this.d;
        if (qxaVar != m0bVar.b0[0] || !m0b.q0(qxaVar) || ((i = qxaVar.y) != 0 && !m0b.l0(i))) {
            return false;
        }
        if ((!m0bVar.b1 || !m0b.l0(qxaVar.y)) && !m0bVar.X0 && !m0bVar.p0() && !m0bVar.s0() && !qxaVar.h.getFastScroll().n && f >= qxaVar.h.getPaddingTop() - m0b.d0(qxaVar.s.J)) {
            gn9 adapter = qxaVar.h.getAdapter();
            if (adapter == null || ((i2 = adapter.b()) == 1 && adapter.d(0) == 2)) {
                i2 = 0;
            }
            if (i2 > 0 && !PhotoViewer.q0().V0()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void y(MediaFormat mediaFormat) {
        this.d = mediaFormat;
    }

    @Override
    public final void O() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void o() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void onSeekFinished(pk pkVar) {
    }

    @Override
    public final void onSeekStarted(pk pkVar) {
    }

    public e29(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public e29(gfa gfaVar, kmf kmfVar) {
        this.a = (byte) 26;
        this.c = kmfVar;
        mif.h(gfaVar);
        this.b = gfaVar;
    }

    public e29(String str) {
        this.a = (byte) 29;
        hsa hsaVar = new hsa((byte) 17, false);
        this.c = hsaVar;
        this.d = hsaVar;
        this.b = str;
    }

    public e29(m2d m2dVar, k2d k2dVar, b63 b63Var) {
        this.a = (byte) 21;
        m2dVar.getClass();
        k2dVar.getClass();
        b63Var.getClass();
        this.b = m2dVar;
        this.c = k2dVar;
        this.d = b63Var;
    }

    public e29(String str, Boolean bool, ef1 ef1Var, String str2) {
        this.a = (byte) 14;
        this.b = str;
        this.c = str2;
        this.d = ef1Var;
    }

    public e29(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public e29(View view) {
        this.a = (byte) 19;
        this.d = view;
        nxc nxcVar = new nxc(this, view);
        this.b = nxcVar;
        view.addOnLayoutChangeListener(nxcVar);
    }

    public e29(String str, gu9[] gu9VarArr) {
        this.a = (byte) 4;
        System.currentTimeMillis();
        this.b = str;
        this.c = gu9VarArr;
        this.d = null;
    }

    public e29(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.a = (byte) 11;
        this.c = new ArrayDeque();
        this.b = sharedPreferences;
        this.d = scheduledThreadPoolExecutor;
    }

    public e29(Context context, TypedArray typedArray) {
        this.a = (byte) 13;
        this.b = context;
        this.c = typedArray;
    }

    public e29(Context context, LocationManager locationManager) {
        this.a = (byte) 17;
        this.d = new Object();
        this.b = context;
        this.c = locationManager;
    }

    public e29(aq4 aq4Var, FirebaseMessaging firebaseMessaging, jq4 jq4Var) {
        this.a = (byte) 15;
        this.b = jq4Var;
        this.c = aq4Var;
        this.d = firebaseMessaging;
    }

    public e29() {
        this.a = (byte) 7;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public e29(View view, s3d s3dVar) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        this.a = (byte) 22;
        jd jdVar = new jd(this, (byte) 21);
        this.b = view;
        this.c = s3dVar;
        view.addOnAttachStateChangeListener(jdVar);
        if (!view.isAttachedToWindow() || (viewTreeObserver2 = (ViewTreeObserver) this.d) == (viewTreeObserver = view.getViewTreeObserver())) {
            return;
        }
        if (viewTreeObserver2 != null) {
            if (viewTreeObserver2.isAlive()) {
                ((ViewTreeObserver) this.d).removeOnPreDrawListener(s3dVar);
            }
            this.d = null;
        }
        this.d = viewTreeObserver;
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnPreDrawListener(s3dVar);
        }
    }

    @Override
    public final void onRenderedFirstFrame(pk pkVar) {
    }

    public e29(String str, String str2) {
        this.a = (byte) 23;
        this.b = str;
        this.c = str2;
        this.d = str2.isEmpty() ? str : ny6.m(str, "/", str2);
    }

    public e29(Object[] objArr, Object[] objArr2) {
        this.a = (byte) 12;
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
        this.c = B(objArr, iArr);
        this.d = B(objArr2, iArr);
    }

    public e29(m0b m0bVar, qxa qxaVar) {
        this.a = (byte) 10;
        this.d = m0bVar;
        this.c = new z32();
        this.b = qxaVar;
    }

    @Override
    public final void f(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
    }
}
