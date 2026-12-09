package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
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
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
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
import java.util.concurrent.atomic.AtomicLong;
import org.xmlpull.v1.XmlPullParserException;
public class kv9 implements mx9, f59, e59, zfb, vmb, OnCompleteListener, vh9 {
    public static kv9 e;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public kv9(ArrayList arrayList) {
        this.a = (byte) 18;
        this.b = DesugarCollections.unmodifiableList(new ArrayList(arrayList));
        this.c = new long[arrayList.size() << 1];
        for (int i = 0; i < arrayList.size(); i++) {
            t8d t8dVar = (t8d) arrayList.get(i);
            int i2 = i << 1;
            long[] jArr = (long[]) this.c;
            jArr[i2] = t8dVar.b;
            jArr[i2 + 1] = t8dVar.c;
        }
        long[] jArr2 = (long[]) this.c;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.d = copyOf;
        Arrays.sort(copyOf);
    }

    public static kv9 d(View view) {
        return new kv9(view);
    }

    public static Object e(Task task) {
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

    public static Object[] h(Object[] objArr, int[] iArr) {
        int length = objArr.length;
        Class<?> componentType = objArr.getClass().getComponentType();
        zqb zqbVar = nrb.U;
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

    public static kv9 j(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        kv9 kv9Var = new kv9(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) kv9Var.c)) {
            ((ArrayDeque) kv9Var.c).clear();
            String string = ((SharedPreferences) kv9Var.b).getString("topic_operation_queue", "");
            if (!TextUtils.isEmpty(string) && string.contains(",")) {
                String[] split = string.split(",", -1);
                if (split.length == 0) {
                    Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                }
                for (String str : split) {
                    if (!TextUtils.isEmpty(str)) {
                        ((ArrayDeque) kv9Var.c).add(str);
                    }
                }
                return kv9Var;
            }
            return kv9Var;
        }
    }

    public static boolean u() {
        if (!Log.isLoggable("FirebaseMessaging", 3)) {
            if (Build.VERSION.SDK_INT != 23 || !Log.isLoggable("FirebaseMessaging", 3)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static kv9 v(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new kv9(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public final void A(int i, String str, String str2) {
        ((HashMap) this.b).put(str, str2);
        ((HashMap) this.c).put(str2, str);
        ((HashMap) this.d).put(str, Integer.valueOf(i));
    }

    public final void B(Object obj, String str) {
        kv9 kv9Var = new kv9((byte) 25, false);
        ((kv9) this.d).d = kv9Var;
        this.d = kv9Var;
        kv9Var.c = obj;
        kv9Var.b = str;
    }

    @Override
    public final void a(ArrayList arrayList) {
        eoc eocVar = (eoc) this.d;
        if (eocVar.b == ((egb) this.c)) {
            eocVar.g = arrayList;
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z;
        xsd xsdVar = (xsd) this.b;
        String str = (String) this.c;
        y76 y76Var = (y76) this.d;
        hvf hvfVar = (hvf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        if (xsdVar.G == 2) {
            z = true;
        } else {
            z = false;
        }
        o5f.j("Not connected to device", z);
        vkd vkdVar = (vkd) hvfVar.k();
        Parcel R = vkdVar.R();
        R.writeString(str);
        fud.c(R, y76Var);
        vkdVar.W(R, 13);
        synchronized (xsdVar.s) {
            if (xsdVar.p != null) {
                xsdVar.i(2477);
            }
            xsdVar.p = taskCompletionSource;
        }
    }

    @Override
    public final void b(long j, long j2, boolean z) {
        ((rd1) this.b).h(j, j2, z);
    }

    @Override
    public final void c() {
        eoc eocVar = (eoc) this.d;
        if (eocVar.b != ((egb) this.c)) {
            return;
        }
        eocVar.c();
        eocVar.a.a();
    }

    public final String f(int i, long j, long j2, String str) {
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

    @Override
    public final int g(long j) {
        long[] jArr = (long[]) this.d;
        int b = wkc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override
    public final Object mo9get() {
        switch (this.a) {
            case 3:
                return new xo3((Context) ((u9) this.b).a, (a0a) ((f59) this.c).mo9get(), (tb0) ((egf) this.d).mo9get(), (byte) 13);
            case 4:
                return new xja((tz2) ((bw5) this.b).a, (g0c) ((e59) this.c).mo9get(), (x93) ((e59) this.d).mo9get());
            default:
                return new udc(new Object(), new egf((byte) 28), (bf3) ((ao2) this.b).mo9get(), (jb0) ((d6c) this.c).mo9get(), (t7d) ((uga) this.d).mo9get());
        }
    }

    @Override
    public final long i(int i) {
        boolean z;
        long[] jArr = (long[]) this.d;
        boolean z2 = false;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        p5f.f(z);
        if (i < jArr.length) {
            z2 = true;
        }
        p5f.f(z2);
        return jArr[i];
    }

    @Override
    public final void k(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bufferInfo.size);
        byteBuffer.position(bufferInfo.offset);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        allocateDirect.put(byteBuffer).flip();
        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
        bufferInfo2.set(0, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
        ((ArrayList) this.b).add(allocateDirect);
        ((ArrayList) this.c).add(bufferInfo2);
    }

    public final ColorStateList l(int i) {
        int resourceId;
        ColorStateList e2;
        TypedArray typedArray = (TypedArray) this.c;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0 && (e2 = td.e((Context) this.b, resourceId)) != null) {
            return e2;
        }
        return typedArray.getColorStateList(i);
    }

    @Override
    public final List m(long j) {
        List list = (List) this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            long[] jArr = (long[]) this.c;
            int i2 = i << 1;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                t8d t8dVar = (t8d) list.get(i);
                v63 v63Var = t8dVar.a;
                if (v63Var.e == -3.4028235E38f) {
                    arrayList2.add(t8dVar);
                } else {
                    arrayList.add(v63Var);
                }
            }
        }
        Collections.sort(arrayList2, new hma((byte) 20));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            v63 v63Var2 = ((t8d) arrayList2.get(i3)).a;
            arrayList.add(new v63(v63Var2.a, v63Var2.b, v63Var2.c, v63Var2.d, (-1) - i3, 1, v63Var2.g, v63Var2.h, v63Var2.i, v63Var2.n, v63Var2.o, v63Var2.j, v63Var2.k, v63Var2.l, v63Var2.m, v63Var2.p, v63Var2.q, v63Var2.r));
        }
        return arrayList;
    }

    public final Drawable n(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.c;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0) {
            return i0e.a((Context) this.b, resourceId);
        }
        return typedArray.getDrawable(i);
    }

    @Override
    public final void o(MediaFormat mediaFormat) {
        this.d = mediaFormat;
    }

    @Override
    public final void onComplete(Task task) {
        String str = (String) this.c;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.d;
        hua huaVar = ((sx9) this.b).a;
        synchronized (huaVar) {
            huaVar.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    public final Drawable p(int i) {
        int resourceId;
        Drawable f;
        if (((TypedArray) this.c).hasValue(i) && (resourceId = ((TypedArray) this.c).getResourceId(i, 0)) != 0) {
            eq a = eq.a();
            Context context = (Context) this.b;
            synchronized (a) {
                f = a.a.f(resourceId, context, true);
            }
            return f;
        }
        return null;
    }

    @Override
    public final int q() {
        return ((long[]) this.d).length;
    }

    public final Typeface r(int i, int i2, hr hrVar) {
        hr hrVar2;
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
            ThreadLocal threadLocal = ul9.a;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence != null) {
                    String charSequence2 = charSequence.toString();
                    if (!charSequence2.startsWith("res/")) {
                        hrVar.e();
                        return null;
                    }
                    int i3 = typedValue.assetCookie;
                    go6 go6Var = igc.b;
                    Typeface typeface = (Typeface) go6Var.a(igc.b(resources, resourceId, charSequence2, i3, i2));
                    if (typeface != null) {
                        new Handler(Looper.getMainLooper()).post(new hj9(hrVar, typeface, (byte) 10));
                        return typeface;
                    }
                    try {
                        if (charSequence2.toLowerCase().endsWith(".xml")) {
                            lr4 a = jwe.a(resources.getXml(resourceId), resources);
                            if (a == null) {
                                try {
                                    Log.e("ResourcesCompat", "Failed to find font-family tag");
                                    hrVar.e();
                                    return null;
                                } catch (IOException e2) {
                                    iOException = e2;
                                    hrVar2 = hrVar;
                                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                                    hrVar2.e();
                                    return null;
                                } catch (XmlPullParserException e3) {
                                    xmlPullParserException = e3;
                                    hrVar2 = hrVar;
                                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                                    hrVar2.e();
                                    return null;
                                }
                            }
                            try {
                                return igc.a(context, a, resources, resourceId, charSequence2, typedValue.assetCookie, i2, hrVar);
                            } catch (IOException e4) {
                                e = e4;
                                hrVar2 = hrVar;
                                iOException = e;
                                Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                                hrVar2.e();
                                return null;
                            } catch (XmlPullParserException e5) {
                                e = e5;
                                hrVar2 = hrVar;
                                xmlPullParserException = e;
                                Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                                hrVar2.e();
                                return null;
                            }
                        }
                        hrVar2 = hrVar;
                        try {
                            int i4 = typedValue.assetCookie;
                            Typeface d = igc.a.d(context, resources, resourceId, charSequence2, i2);
                            if (d != null) {
                                go6Var.b(igc.b(resources, resourceId, charSequence2, i4, i2), d);
                                new Handler(Looper.getMainLooper()).post(new hj9(hrVar2, d, (byte) 10));
                            } else {
                                hrVar2.e();
                            }
                            return d;
                        } catch (IOException e6) {
                            e = e6;
                            iOException = e;
                            Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                            hrVar2.e();
                            return null;
                        } catch (XmlPullParserException e7) {
                            e = e7;
                            xmlPullParserException = e;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                            hrVar2.e();
                            return null;
                        }
                    } catch (IOException e8) {
                        e = e8;
                        hrVar2 = hrVar;
                    } catch (XmlPullParserException e9) {
                        e = e9;
                        hrVar2 = hrVar;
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

    public final void s(c65 c65Var) {
        try {
            gaf gafVar = (gaf) this.c;
            pid pidVar = new pid(c65Var);
            Parcel R = gafVar.R();
            oud.c(R, pidVar);
            gafVar.V(R, 9);
        } catch (RemoteException e2) {
            c9d.j(e2);
        }
    }

    public final fqc t(ik2 ik2Var, String str) {
        boolean isInstance;
        fqc i;
        iqc iqcVar = (iqc) this.c;
        jqc jqcVar = (jqc) this.b;
        jqcVar.getClass();
        LinkedHashMap linkedHashMap = jqcVar.a;
        fqc fqcVar = (fqc) linkedHashMap.get(str);
        Class cls = ik2Var.a;
        cls.getClass();
        Map map = ik2.b;
        map.getClass();
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            isInstance = hgc.b(num.intValue(), fqcVar);
        } else {
            if (cls.isPrimitive()) {
                cls = c0f.a(vg9.a(cls));
            }
            isInstance = cls.isInstance(fqcVar);
        }
        if (isInstance) {
            if (iqcVar instanceof t1a) {
                t1a t1aVar = (t1a) iqcVar;
                fqcVar.getClass();
                t86 t86Var = t1aVar.d;
                if (t86Var != null) {
                    np npVar = t1aVar.e;
                    npVar.getClass();
                    p1f.a(fqcVar, npVar, t86Var);
                }
            }
            fqcVar.getClass();
            return fqcVar;
        }
        op7 op7Var = new op7((m43) this.d);
        ((LinkedHashMap) op7Var.a).put(edf.e, str);
        try {
            i = iqcVar.i(ik2Var, op7Var);
        } catch (Error unused) {
            i = iqcVar.i(ik2Var, k43.b);
        }
        i.getClass();
        fqc fqcVar2 = (fqc) linkedHashMap.put(str, i);
        if (fqcVar2 != null) {
            fqcVar2.a();
        }
        return i;
    }

    public final String toString() {
        String str = "";
        switch (this.a) {
            case 23:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                yxa yxaVar = (yxa) this.c;
                while (true) {
                    yxaVar = (yxa) yxaVar.c;
                    if (yxaVar != null) {
                        Object obj = yxaVar.b;
                        sb.append(str);
                        if (obj != null && obj.getClass().isArray()) {
                            String deepToString = Arrays.deepToString(new Object[]{obj});
                            sb.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                        } else {
                            sb.append(obj);
                        }
                        str = ", ";
                    } else {
                        sb.append('}');
                        return sb.toString();
                    }
                }
                break;
            case 26:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                kv9 kv9Var = (kv9) ((kv9) this.c).d;
                while (kv9Var != null) {
                    Object obj2 = kv9Var.c;
                    sb2.append(str);
                    String str2 = (String) kv9Var.b;
                    if (str2 != null) {
                        sb2.append(str2);
                        sb2.append('=');
                    }
                    if (obj2 != null && obj2.getClass().isArray()) {
                        String deepToString2 = Arrays.deepToString(new Object[]{obj2});
                        sb2.append((CharSequence) deepToString2, 1, deepToString2.length() - 1);
                    } else {
                        sb2.append(obj2);
                    }
                    kv9Var = (kv9) kv9Var.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public final String w() {
        String str;
        synchronized (((ArrayDeque) this.c)) {
            str = (String) ((ArrayDeque) this.c).peek();
        }
        return str;
    }

    public final void x(String str, String str2, String str3, String str4) {
        sl4 sl4Var = (sl4) this.c;
        if (str2 != null && str3 != null) {
            sl4Var.a();
            hm4 hm4Var = sl4Var.c;
            String str5 = hm4Var.h;
            sl4Var.a();
            String str6 = hm4Var.a;
            if (str5 != null) {
                URL url = new URL(j07.o(str, ":", str4, kwb.l("https://fcmregistrations.googleapis.com/v1/projects/", str5, "/registrations/", str3, "/topicSubscriptions/")));
                if (u()) {
                    StringBuilder l = kwb.l("Topic ", str4, " for: ", str, " with url: ");
                    l.append(url);
                    Log.d("FirebaseMessaging", l.toString());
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
                            if (u()) {
                                Log.d("FirebaseMessaging", k10.j("Topic ", str4, " for: ", str, " succeeded."));
                                return;
                            }
                            return;
                        } else if (responseCode != 404 && responseCode != 403) {
                            if (responseCode >= 500) {
                                hu3.d("INTERNAL_SERVER_ERROR");
                                return;
                            }
                            throw new IOException("Topic " + str4 + " failed with status: " + responseCode);
                        } else {
                            if (u()) {
                                Log.d("FirebaseMessaging", "Topic " + str4 + " failed: " + responseMessage);
                            }
                            hu3.d(bh4.q("Topic ", str4, " failed: ", responseMessage));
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
            hu3.d("Project ID or API Key is missing");
            return;
        }
        hu3.d("FIS auth token or FIS ID is empty");
    }

    public final void y() {
        ((TypedArray) this.c).recycle();
    }

    public final boolean z(Object obj) {
        boolean remove;
        synchronized (((ArrayDeque) this.c)) {
            remove = ((ArrayDeque) this.c).remove(obj);
            if (remove) {
                ((ScheduledThreadPoolExecutor) this.d).execute(new jea(this, (byte) 13));
            }
        }
        return remove;
    }

    public kv9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public kv9(pu puVar, gaf gafVar) {
        this.a = (byte) 20;
        this.c = gafVar;
        o5f.h(puVar);
        this.b = puVar;
    }

    public kv9(yh9 yh9Var) {
        this.a = (byte) 24;
        this.d = yh9Var;
        this.c = new AtomicLong((bf1.b.nextLong() & 65535) * 10000);
    }

    public kv9(String str, byte b) {
        this.a = b;
        switch (b) {
            case 26:
                kv9 kv9Var = new kv9((byte) 25, false);
                this.c = kv9Var;
                this.d = kv9Var;
                this.b = str;
                return;
            default:
                yxa yxaVar = new yxa((byte) 15, false);
                this.c = yxaVar;
                this.d = yxaVar;
                this.b = str;
                return;
        }
    }

    public kv9(jqc jqcVar, iqc iqcVar, m43 m43Var) {
        this.a = (byte) 15;
        jqcVar.getClass();
        iqcVar.getClass();
        m43Var.getClass();
        this.b = jqcVar;
        this.c = iqcVar;
        this.d = m43Var;
    }

    public kv9(String str, Boolean bool, ke1 ke1Var, String str2) {
        this.a = (byte) 8;
        this.b = str;
        this.c = str2;
        this.d = ke1Var;
    }

    public kv9(byte b, boolean z) {
        this.a = b;
    }

    public kv9(View view) {
        this.a = (byte) 13;
        this.d = view;
        smc smcVar = new smc(this, view);
        this.b = smcVar;
        view.addOnLayoutChangeListener(smcVar);
    }

    public kv9(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.a = (byte) 5;
        this.c = new ArrayDeque();
        this.b = sharedPreferences;
        this.d = scheduledThreadPoolExecutor;
    }

    public kv9(Context context, TypedArray typedArray) {
        this.a = (byte) 7;
        this.b = context;
        this.c = typedArray;
    }

    public kv9(Context context, LocationManager locationManager) {
        this.a = (byte) 11;
        this.d = new Object();
        this.b = context;
        this.c = locationManager;
    }

    public kv9(sl4 sl4Var, FirebaseMessaging firebaseMessaging, bm4 bm4Var) {
        this.a = (byte) 9;
        this.b = bm4Var;
        this.c = sl4Var;
        this.d = firebaseMessaging;
    }

    public kv9(eoc eocVar, rd1 rd1Var, egb egbVar) {
        this.a = (byte) 14;
        this.d = eocVar;
        this.b = rd1Var;
        this.c = egbVar;
    }

    public kv9(byte b) {
        this.a = b;
        switch (b) {
            case 28:
                this.b = new HashMap();
                this.c = new HashMap();
                this.d = new HashMap();
                return;
            default:
                this.b = new ArrayList();
                this.c = new ArrayList();
                return;
        }
    }

    public kv9(View view, prc prcVar) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        this.a = (byte) 16;
        id idVar = new id(this, (byte) 21);
        this.b = view;
        this.c = prcVar;
        view.addOnAttachStateChangeListener(idVar);
        if (!view.isAttachedToWindow() || (viewTreeObserver2 = (ViewTreeObserver) this.d) == (viewTreeObserver = view.getViewTreeObserver())) {
            return;
        }
        if (viewTreeObserver2 != null) {
            if (viewTreeObserver2.isAlive()) {
                ((ViewTreeObserver) this.d).removeOnPreDrawListener(prcVar);
            }
            this.d = null;
        }
        this.d = viewTreeObserver;
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnPreDrawListener(prcVar);
        }
    }

    public kv9(String str, String str2) {
        this.a = (byte) 17;
        this.b = str;
        this.c = str2;
        this.d = str2.isEmpty() ? str : bh4.y(str, "/", str2);
    }

    public kv9(Object[] objArr, Object[] objArr2) {
        this.a = (byte) 6;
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
        this.c = h(objArr, iArr);
        this.d = h(objArr2, iArr);
    }
}
