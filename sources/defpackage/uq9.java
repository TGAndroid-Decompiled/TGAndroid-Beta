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
public class uq9 implements yr9, az8, zy8, bab, ygb, OnCompleteListener, ac9 {
    public static uq9 e;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public uq9(ArrayList arrayList) {
        this.a = (byte) 17;
        this.b = DesugarCollections.unmodifiableList(new ArrayList(arrayList));
        this.c = new long[arrayList.size() << 1];
        for (int i = 0; i < arrayList.size(); i++) {
            j2d j2dVar = (j2d) arrayList.get(i);
            int i2 = i << 1;
            long[] jArr = (long[]) this.c;
            jArr[i2] = j2dVar.b;
            jArr[i2 + 1] = j2dVar.c;
        }
        long[] jArr2 = (long[]) this.c;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.d = copyOf;
        Arrays.sort(copyOf);
    }

    public static uq9 c(View view) {
        return new uq9(view);
    }

    public static Object f(Task task) {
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
        alb albVar = olb.U;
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

    public static uq9 j(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        uq9 uq9Var = new uq9(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) uq9Var.c)) {
            ((ArrayDeque) uq9Var.c).clear();
            String string = ((SharedPreferences) uq9Var.b).getString("topic_operation_queue", "");
            if (!TextUtils.isEmpty(string) && string.contains(",")) {
                String[] split = string.split(",", -1);
                if (split.length == 0) {
                    Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                }
                for (String str : split) {
                    if (!TextUtils.isEmpty(str)) {
                        ((ArrayDeque) uq9Var.c).add(str);
                    }
                }
                return uq9Var;
            }
            return uq9Var;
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

    public static uq9 v(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new uq9(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public final void A(int i, String str, String str2) {
        ((HashMap) this.b).put(str, str2);
        ((HashMap) this.c).put(str2, str);
        ((HashMap) this.d).put(str, Integer.valueOf(i));
    }

    public final void B(Object obj, String str) {
        uq9 uq9Var = new uq9((byte) 24, false);
        ((uq9) this.d).d = uq9Var;
        this.d = uq9Var;
        uq9Var.c = obj;
        uq9Var.b = str;
    }

    @Override
    public final void a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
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
    public final void accept(Object obj, Object obj2) {
        boolean z;
        omd omdVar = (omd) this.b;
        String str = (String) this.c;
        h36 h36Var = (h36) this.d;
        yof yofVar = (yof) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        if (omdVar.G == 2) {
            z = true;
        } else {
            z = false;
        }
        vye.j("Not connected to device", z);
        ned nedVar = (ned) yofVar.k();
        Parcel R = nedVar.R();
        R.writeString(str);
        xnd.c(R, h36Var);
        nedVar.W(R, 13);
        synchronized (omdVar.s) {
            if (omdVar.p != null) {
                omdVar.i(2477);
            }
            omdVar.p = taskCompletionSource;
        }
    }

    @Override
    public final int b(long j) {
        long[] jArr = (long[]) this.d;
        int b = xec.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override
    public final void d(ArrayList arrayList) {
        cic cicVar = (cic) this.d;
        if (cicVar.b == ((gab) this.c)) {
            cicVar.g = arrayList;
        }
    }

    @Override
    public final void e(long j, long j2, boolean z) {
        ((ce4) this.b).f(j, j2, z);
    }

    public final String g(int i, long j, long j2, String str) {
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
    public final Object mo24get() {
        switch (this.a) {
            case 2:
                return new zm3((Context) ((or5) this.b).a, (mu9) ((az8) this.c).mo24get(), (la0) ((w9f) this.d).mo24get(), (byte) 12);
            case 3:
                return new kea((vx2) ((jj3) this.b).b, (iub) ((zy8) this.c).mo24get(), (x73) ((zy8) this.d).mo24get());
            default:
                return new y7c(new Object(), new w9f((byte) 28), (ad3) ((jm2) this.b).mo24get(), (ba0) ((gr2) this.c).mo24get(), (hba) ((i1d) this.d).mo24get());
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
        yye.f(z);
        if (i < jArr.length) {
            z2 = true;
        }
        yye.f(z2);
        return jArr[i];
    }

    public final ColorStateList k(int i) {
        int resourceId;
        ColorStateList e2;
        TypedArray typedArray = (TypedArray) this.c;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0 && (e2 = rr.e((Context) this.b, resourceId)) != null) {
            return e2;
        }
        return typedArray.getColorStateList(i);
    }

    @Override
    public final List l(long j) {
        List list = (List) this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            long[] jArr = (long[]) this.c;
            int i2 = i << 1;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                j2d j2dVar = (j2d) list.get(i);
                v43 v43Var = j2dVar.a;
                if (v43Var.e == -3.4028235E38f) {
                    arrayList2.add(j2dVar);
                } else {
                    arrayList.add(v43Var);
                }
            }
        }
        Collections.sort(arrayList2, new spa((byte) 17));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            v43 v43Var2 = ((j2d) arrayList2.get(i3)).a;
            arrayList.add(new v43(v43Var2.a, v43Var2.b, v43Var2.c, v43Var2.d, (-1) - i3, 1, v43Var2.g, v43Var2.h, v43Var2.i, v43Var2.n, v43Var2.o, v43Var2.j, v43Var2.k, v43Var2.l, v43Var2.m, v43Var2.p, v43Var2.q, v43Var2.r));
        }
        return arrayList;
    }

    @Override
    public final void m() {
        cic cicVar = (cic) this.d;
        if (cicVar.b != ((gab) this.c)) {
            return;
        }
        cicVar.c();
        cicVar.a.a();
    }

    public final Drawable n(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.c;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0) {
            return vtd.a((Context) this.b, resourceId);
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
        goa goaVar = ((es9) this.b).a;
        synchronized (goaVar) {
            goaVar.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    public final Drawable p(int i) {
        int resourceId;
        Drawable f;
        if (((TypedArray) this.c).hasValue(i) && (resourceId = ((TypedArray) this.c).getResourceId(i, 0)) != 0) {
            fp a = fp.a();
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

    public final Typeface r(int i, int i2, iq iqVar) {
        iq iqVar2;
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
            ThreadLocal threadLocal = ig9.a;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence != null) {
                    String charSequence2 = charSequence.toString();
                    if (!charSequence2.startsWith("res/")) {
                        iqVar.b();
                        return null;
                    }
                    int i3 = typedValue.assetCookie;
                    oj6 oj6Var = jac.b;
                    Typeface typeface = (Typeface) oj6Var.a(jac.b(resources, resourceId, charSequence2, i3, i2));
                    if (typeface != null) {
                        new Handler(Looper.getMainLooper()).post(new v19(iqVar, typeface, (byte) 20));
                        return typeface;
                    }
                    try {
                        if (charSequence2.toLowerCase().endsWith(".xml")) {
                            zo4 a = qpe.a(resources.getXml(resourceId), resources);
                            if (a == null) {
                                try {
                                    Log.e("ResourcesCompat", "Failed to find font-family tag");
                                    iqVar.b();
                                    return null;
                                } catch (IOException e2) {
                                    iOException = e2;
                                    iqVar2 = iqVar;
                                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                                    iqVar2.b();
                                    return null;
                                } catch (XmlPullParserException e3) {
                                    xmlPullParserException = e3;
                                    iqVar2 = iqVar;
                                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                                    iqVar2.b();
                                    return null;
                                }
                            }
                            try {
                                return jac.a(context, a, resources, resourceId, charSequence2, typedValue.assetCookie, i2, iqVar);
                            } catch (IOException e4) {
                                e = e4;
                                iqVar2 = iqVar;
                                iOException = e;
                                Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                                iqVar2.b();
                                return null;
                            } catch (XmlPullParserException e5) {
                                e = e5;
                                iqVar2 = iqVar;
                                xmlPullParserException = e;
                                Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                                iqVar2.b();
                                return null;
                            }
                        }
                        iqVar2 = iqVar;
                        try {
                            int i4 = typedValue.assetCookie;
                            Typeface d = jac.a.d(context, resources, resourceId, charSequence2, i2);
                            if (d != null) {
                                oj6Var.b(jac.b(resources, resourceId, charSequence2, i4, i2), d);
                                new Handler(Looper.getMainLooper()).post(new v19(iqVar2, d, (byte) 20));
                            } else {
                                iqVar2.b();
                            }
                            return d;
                        } catch (IOException e6) {
                            e = e6;
                            iOException = e;
                            Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                            iqVar2.b();
                            return null;
                        } catch (XmlPullParserException e7) {
                            e = e7;
                            xmlPullParserException = e;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                            iqVar2.b();
                            return null;
                        }
                    } catch (IOException e8) {
                        e = e8;
                        iqVar2 = iqVar;
                    } catch (XmlPullParserException e9) {
                        e = e9;
                        iqVar2 = iqVar;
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

    public final void s(w15 w15Var) {
        try {
            y3f y3fVar = (y3f) this.c;
            hcd hcdVar = new hcd(w15Var);
            Parcel R = y3fVar.R();
            god.c(R, hcdVar);
            y3fVar.V(R, 9);
        } catch (RemoteException e2) {
            m6d.i(e2);
        }
    }

    public final ekc t(si2 si2Var, String str) {
        boolean isInstance;
        ekc j;
        hkc hkcVar = (hkc) this.c;
        ikc ikcVar = (ikc) this.b;
        ikcVar.getClass();
        LinkedHashMap linkedHashMap = ikcVar.a;
        ekc ekcVar = (ekc) linkedHashMap.get(str);
        Class cls = si2Var.a;
        cls.getClass();
        Map map = si2.b;
        map.getClass();
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            isInstance = iac.b(num.intValue(), ekcVar);
        } else {
            if (cls.isPrimitive()) {
                cls = fte.a(ab9.a(cls));
            }
            isInstance = cls.isInstance(ekcVar);
        }
        if (isInstance) {
            if (hkcVar instanceof fw9) {
                fw9 fw9Var = (fw9) hkcVar;
                ekcVar.getClass();
                c46 c46Var = fw9Var.d;
                if (c46Var != null) {
                    oo ooVar = fw9Var.e;
                    ooVar.getClass();
                    zue.a(ekcVar, ooVar, c46Var);
                }
            }
            ekcVar.getClass();
            return ekcVar;
        }
        yk7 yk7Var = new yk7((n23) this.d);
        ((LinkedHashMap) yk7Var.a).put(w6f.e, str);
        try {
            j = hkcVar.j(si2Var, yk7Var);
        } catch (Error unused) {
            j = hkcVar.j(si2Var, l23.b);
        }
        j.getClass();
        ekc ekcVar2 = (ekc) linkedHashMap.put(str, j);
        if (ekcVar2 != null) {
            ekcVar2.a();
        }
        return j;
    }

    public final String toString() {
        String str = "";
        switch (this.a) {
            case 22:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                z9b z9bVar = (z9b) this.c;
                while (true) {
                    z9bVar = (z9b) z9bVar.c;
                    if (z9bVar != null) {
                        Object obj = z9bVar.b;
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
            case 25:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                uq9 uq9Var = (uq9) ((uq9) this.c).d;
                while (uq9Var != null) {
                    Object obj2 = uq9Var.c;
                    sb2.append(str);
                    String str2 = (String) uq9Var.b;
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
                    uq9Var = (uq9) uq9Var.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            case 29:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.b);
                sb3.append('{');
                uq9 uq9Var2 = (uq9) ((uq9) this.c).d;
                while (uq9Var2 != null) {
                    Object obj3 = uq9Var2.c;
                    sb3.append(str);
                    String str3 = (String) uq9Var2.b;
                    if (str3 != null) {
                        sb3.append(str3);
                        sb3.append('=');
                    }
                    if (obj3 != null && obj3.getClass().isArray()) {
                        String deepToString3 = Arrays.deepToString(new Object[]{obj3});
                        sb3.append((CharSequence) deepToString3, 1, deepToString3.length() - 1);
                    } else {
                        sb3.append(obj3);
                    }
                    uq9Var2 = (uq9) uq9Var2.d;
                    str = ", ";
                }
                sb3.append('}');
                return sb3.toString();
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
        gj4 gj4Var = (gj4) this.c;
        if (str2 != null && str3 != null) {
            gj4Var.a();
            vj4 vj4Var = gj4Var.c;
            String str5 = vj4Var.h;
            gj4Var.a();
            String str6 = vj4Var.a;
            if (str5 != null) {
                URL url = new URL(uv6.o(str, ":", str4, mqb.l("https://fcmregistrations.googleapis.com/v1/projects/", str5, "/registrations/", str3, "/topicSubscriptions/")));
                if (u()) {
                    StringBuilder l = mqb.l("Topic ", str4, " for: ", str, " with url: ");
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
                                Log.d("FirebaseMessaging", b00.j("Topic ", str4, " for: ", str, " succeeded."));
                                return;
                            }
                            return;
                        } else if (responseCode != 404 && responseCode != 403) {
                            if (responseCode >= 500) {
                                bv3.e("INTERNAL_SERVER_ERROR");
                                return;
                            }
                            throw new IOException("Topic " + str4 + " failed with status: " + responseCode);
                        } else {
                            if (u()) {
                                Log.d("FirebaseMessaging", "Topic " + str4 + " failed: " + responseMessage);
                            }
                            bv3.e(me4.q("Topic ", str4, " failed: ", responseMessage));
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
            bv3.e("Project ID or API Key is missing");
            return;
        }
        bv3.e("FIS auth token or FIS ID is empty");
    }

    public final void y() {
        ((TypedArray) this.c).recycle();
    }

    public final boolean z(Object obj) {
        boolean remove;
        synchronized (((ArrayDeque) this.c)) {
            remove = ((ArrayDeque) this.c).remove(obj);
            if (remove) {
                ((ScheduledThreadPoolExecutor) this.d).execute(new jz9(this, (byte) 29));
            }
        }
        return remove;
    }

    public uq9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public uq9(st stVar, y3f y3fVar) {
        this.a = (byte) 19;
        this.c = y3fVar;
        vye.h(stVar);
        this.b = stVar;
    }

    public uq9(dc9 dc9Var) {
        this.a = (byte) 23;
        this.d = dc9Var;
        this.c = new AtomicLong((sd1.b.nextLong() & 65535) * 10000);
    }

    public uq9(String str, byte b) {
        this.a = b;
        switch (b) {
            case 25:
                uq9 uq9Var = new uq9((byte) 24, false);
                this.c = uq9Var;
                this.d = uq9Var;
                this.b = str;
                return;
            case 29:
                uq9 uq9Var2 = new uq9((byte) 26, false);
                this.c = uq9Var2;
                this.d = uq9Var2;
                this.b = str;
                return;
            default:
                z9b z9bVar = new z9b((byte) 15, false);
                this.c = z9bVar;
                this.d = z9bVar;
                this.b = str;
                return;
        }
    }

    public uq9(ikc ikcVar, hkc hkcVar, n23 n23Var) {
        this.a = (byte) 14;
        ikcVar.getClass();
        hkcVar.getClass();
        n23Var.getClass();
        this.b = ikcVar;
        this.c = hkcVar;
        this.d = n23Var;
    }

    public uq9(String str, Boolean bool, bd1 bd1Var, String str2) {
        this.a = (byte) 7;
        this.b = str;
        this.c = str2;
        this.d = bd1Var;
    }

    public uq9(byte b, boolean z) {
        this.a = b;
    }

    public uq9(View view) {
        this.a = (byte) 12;
        this.d = view;
        sgc sgcVar = new sgc(this, view);
        this.b = sgcVar;
        view.addOnLayoutChangeListener(sgcVar);
    }

    public uq9(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.a = (byte) 4;
        this.c = new ArrayDeque();
        this.b = sharedPreferences;
        this.d = scheduledThreadPoolExecutor;
    }

    public uq9(Context context, TypedArray typedArray) {
        this.a = (byte) 6;
        this.b = context;
        this.c = typedArray;
    }

    public uq9(Context context, LocationManager locationManager) {
        this.a = (byte) 10;
        this.d = new Object();
        this.b = context;
        this.c = locationManager;
    }

    public uq9(gj4 gj4Var, FirebaseMessaging firebaseMessaging, oj4 oj4Var) {
        this.a = (byte) 8;
        this.b = oj4Var;
        this.c = gj4Var;
        this.d = firebaseMessaging;
    }

    public uq9(cic cicVar, ce4 ce4Var, gab gabVar) {
        this.a = (byte) 13;
        this.d = cicVar;
        this.b = ce4Var;
        this.c = gabVar;
    }

    public uq9(byte b) {
        this.a = b;
        switch (b) {
            case 27:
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

    public uq9(View view, plc plcVar) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        this.a = (byte) 15;
        wc wcVar = new wc(this, (byte) 21);
        this.b = view;
        this.c = plcVar;
        view.addOnAttachStateChangeListener(wcVar);
        if (!view.isAttachedToWindow() || (viewTreeObserver2 = (ViewTreeObserver) this.d) == (viewTreeObserver = view.getViewTreeObserver())) {
            return;
        }
        if (viewTreeObserver2 != null) {
            if (viewTreeObserver2.isAlive()) {
                ((ViewTreeObserver) this.d).removeOnPreDrawListener(plcVar);
            }
            this.d = null;
        }
        this.d = viewTreeObserver;
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnPreDrawListener(plcVar);
        }
    }

    public uq9(String str, String str2) {
        this.a = (byte) 16;
        this.b = str;
        this.c = str2;
        this.d = str2.isEmpty() ? str : me4.y(str, "/", str2);
    }

    public uq9(Object[] objArr, Object[] objArr2) {
        this.a = (byte) 5;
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
