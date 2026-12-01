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
public class ds9 implements eu9, j19, i19, jcb, hjb, OnCompleteListener, ie9 {
    public static ds9 e;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public ds9(ArrayList arrayList) {
        this.a = (byte) 18;
        this.b = DesugarCollections.unmodifiableList(new ArrayList(arrayList));
        this.c = new long[arrayList.size() << 1];
        for (int i = 0; i < arrayList.size(); i++) {
            a5d a5dVar = (a5d) arrayList.get(i);
            int i2 = i << 1;
            long[] jArr = (long[]) this.c;
            jArr[i2] = a5dVar.b;
            jArr[i2 + 1] = a5dVar.c;
        }
        long[] jArr2 = (long[]) this.c;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.d = copyOf;
        Arrays.sort(copyOf);
    }

    public static ds9 b(View view) {
        return new ds9(view);
    }

    public static Object d(Task task) {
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

    public static Object[] g(Object[] objArr, int[] iArr) {
        int length = objArr.length;
        Class<?> componentType = objArr.getClass().getComponentType();
        lnb lnbVar = znb.U;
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

    public static ds9 i(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        ds9 ds9Var = new ds9(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) ds9Var.c)) {
            ((ArrayDeque) ds9Var.c).clear();
            String string = ((SharedPreferences) ds9Var.b).getString("topic_operation_queue", "");
            if (!TextUtils.isEmpty(string) && string.contains(",")) {
                String[] split = string.split(",", -1);
                if (split.length == 0) {
                    Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                }
                for (String str : split) {
                    if (!TextUtils.isEmpty(str)) {
                        ((ArrayDeque) ds9Var.c).add(str);
                    }
                }
                return ds9Var;
            }
            return ds9Var;
        }
    }

    public static boolean r() {
        if (!Log.isLoggable("FirebaseMessaging", 3)) {
            if (Build.VERSION.SDK_INT != 23 || !Log.isLoggable("FirebaseMessaging", 3)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static ds9 s(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new ds9(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public final void A(int i, String str, String str2) {
        ((HashMap) this.b).put(str, str2);
        ((HashMap) this.c).put(str2, str);
        ((HashMap) this.d).put(str, Integer.valueOf(i));
    }

    public final void B(Object obj, String str) {
        ds9 ds9Var = new ds9((byte) 25, false);
        ((ds9) this.d).d = ds9Var;
        this.d = ds9Var;
        ds9Var.c = obj;
        ds9Var.b = str;
    }

    @Override
    public final void a(ArrayList arrayList) {
        mkc mkcVar = (mkc) this.d;
        if (mkcVar.b == ((ocb) this.c)) {
            mkcVar.g = arrayList;
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z;
        hpd hpdVar = (hpd) this.b;
        String str = (String) this.c;
        h56 h56Var = (h56) this.d;
        prf prfVar = (prf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        if (hpdVar.G == 2) {
            z = true;
        } else {
            z = false;
        }
        t1f.j("Not connected to device", z);
        fhd fhdVar = (fhd) prfVar.k();
        Parcel R = fhdVar.R();
        R.writeString(str);
        pqd.c(R, h56Var);
        fhdVar.W(R, 13);
        synchronized (hpdVar.s) {
            if (hpdVar.p != null) {
                hpdVar.i(2477);
            }
            hpdVar.p = taskCompletionSource;
        }
    }

    @Override
    public final void c(long j, long j2, boolean z) {
        ((uc1) this.b).h(j, j2, z);
    }

    @Override
    public final void e() {
        mkc mkcVar = (mkc) this.d;
        if (mkcVar.b != ((ocb) this.c)) {
            return;
        }
        mkcVar.c();
        mkcVar.a.a();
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
    public final Object mo14get() {
        switch (this.a) {
            case 3:
                return new un3((Context) ((ot5) this.b).a, (tw9) ((j19) this.c).mo14get(), (va0) ((ncf) this.d).mo14get(), (byte) 13);
            case 4:
                return new rga((qy2) ((eo3) this.b).b, (rwb) ((i19) this.c).mo14get(), (u83) ((i19) this.d).mo14get());
            default:
                return new hac(new Object(), new ncf((byte) 28), (xd3) ((dn2) this.b).mo14get(), (la0) ((q2c) this.c).mo14get(), (oda) ((a4d) this.d).mo14get());
        }
    }

    @Override
    public final int h(long j) {
        long[] jArr = (long[]) this.d;
        int b = ghc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    public final ColorStateList j(int i) {
        int resourceId;
        ColorStateList e2;
        TypedArray typedArray = (TypedArray) this.c;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0 && (e2 = qr.e((Context) this.b, resourceId)) != null) {
            return e2;
        }
        return typedArray.getColorStateList(i);
    }

    public final Drawable k(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.c;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0) {
            return swd.a((Context) this.b, resourceId);
        }
        return typedArray.getDrawable(i);
    }

    public final Drawable l(int i) {
        int resourceId;
        Drawable f;
        if (((TypedArray) this.c).hasValue(i) && (resourceId = ((TypedArray) this.c).getResourceId(i, 0)) != 0) {
            ep a = ep.a();
            Context context = (Context) this.b;
            synchronized (a) {
                f = a.a.f(resourceId, context, true);
            }
            return f;
        }
        return null;
    }

    @Override
    public final void m(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bufferInfo.size);
        byteBuffer.position(bufferInfo.offset);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        allocateDirect.put(byteBuffer).flip();
        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
        bufferInfo2.set(0, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
        ((ArrayList) this.b).add(allocateDirect);
        ((ArrayList) this.c).add(bufferInfo2);
    }

    public final Typeface n(int i, int i2, hq hqVar) {
        hq hqVar2;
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
            ThreadLocal threadLocal = qi9.a;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence != null) {
                    String charSequence2 = charSequence.toString();
                    if (!charSequence2.startsWith("res/")) {
                        hqVar.e();
                        return null;
                    }
                    int i3 = typedValue.assetCookie;
                    pl6 pl6Var = scc.b;
                    Typeface typeface = (Typeface) pl6Var.a(scc.b(resources, resourceId, charSequence2, i3, i2));
                    if (typeface != null) {
                        new Handler(Looper.getMainLooper()).post(new c49(hqVar, typeface, (byte) 21));
                        return typeface;
                    }
                    try {
                        if (charSequence2.toLowerCase().endsWith(".xml")) {
                            aq4 a = tse.a(resources.getXml(resourceId), resources);
                            if (a == null) {
                                try {
                                    Log.e("ResourcesCompat", "Failed to find font-family tag");
                                    hqVar.e();
                                    return null;
                                } catch (IOException e2) {
                                    iOException = e2;
                                    hqVar2 = hqVar;
                                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                                    hqVar2.e();
                                    return null;
                                } catch (XmlPullParserException e3) {
                                    xmlPullParserException = e3;
                                    hqVar2 = hqVar;
                                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                                    hqVar2.e();
                                    return null;
                                }
                            }
                            try {
                                return scc.a(context, a, resources, resourceId, charSequence2, typedValue.assetCookie, i2, hqVar);
                            } catch (IOException e4) {
                                e = e4;
                                hqVar2 = hqVar;
                                iOException = e;
                                Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                                hqVar2.e();
                                return null;
                            } catch (XmlPullParserException e5) {
                                e = e5;
                                hqVar2 = hqVar;
                                xmlPullParserException = e;
                                Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                                hqVar2.e();
                                return null;
                            }
                        }
                        hqVar2 = hqVar;
                        try {
                            int i4 = typedValue.assetCookie;
                            Typeface d = scc.a.d(context, resources, resourceId, charSequence2, i2);
                            if (d != null) {
                                pl6Var.b(scc.b(resources, resourceId, charSequence2, i4, i2), d);
                                new Handler(Looper.getMainLooper()).post(new c49(hqVar2, d, (byte) 21));
                            } else {
                                hqVar2.e();
                            }
                            return d;
                        } catch (IOException e6) {
                            e = e6;
                            iOException = e;
                            Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                            hqVar2.e();
                            return null;
                        } catch (XmlPullParserException e7) {
                            e = e7;
                            xmlPullParserException = e;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                            hqVar2.e();
                            return null;
                        }
                    } catch (IOException e8) {
                        e = e8;
                        hqVar2 = hqVar;
                    } catch (XmlPullParserException e9) {
                        e = e9;
                        hqVar2 = hqVar;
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

    public final void o(o35 o35Var) {
        try {
            p6f p6fVar = (p6f) this.c;
            zed zedVar = new zed(o35Var);
            Parcel R = p6fVar.R();
            yqd.c(R, zedVar);
            p6fVar.V(R, 9);
        } catch (RemoteException e2) {
            p5d.k(e2);
        }
    }

    @Override
    public final void onComplete(Task task) {
        String str = (String) this.c;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.d;
        rqa rqaVar = ((ku9) this.b).a;
        synchronized (rqaVar) {
            rqaVar.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    public final nmc p(mj2 mj2Var, String str) {
        boolean isInstance;
        nmc j;
        qmc qmcVar = (qmc) this.c;
        rmc rmcVar = (rmc) this.b;
        rmcVar.getClass();
        LinkedHashMap linkedHashMap = rmcVar.a;
        nmc nmcVar = (nmc) linkedHashMap.get(str);
        Class cls = mj2Var.a;
        cls.getClass();
        Map map = mj2.b;
        map.getClass();
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            isInstance = rcc.b(num.intValue(), nmcVar);
        } else {
            if (cls.isPrimitive()) {
                cls = iwe.a(id9.a(cls));
            }
            isInstance = cls.isInstance(nmcVar);
        }
        if (isInstance) {
            if (qmcVar instanceof my9) {
                my9 my9Var = (my9) qmcVar;
                nmcVar.getClass();
                c66 c66Var = my9Var.d;
                if (c66Var != null) {
                    no noVar = my9Var.e;
                    noVar.getClass();
                    yxe.a(nmcVar, noVar, c66Var);
                }
            }
            nmcVar.getClass();
            return nmcVar;
        }
        zm7 zm7Var = new zm7((i33) this.d);
        ((LinkedHashMap) zm7Var.a).put(n9f.e, str);
        try {
            j = qmcVar.j(mj2Var, zm7Var);
        } catch (Error unused) {
            j = qmcVar.j(mj2Var, g33.b);
        }
        j.getClass();
        nmc nmcVar2 = (nmc) linkedHashMap.put(str, j);
        if (nmcVar2 != null) {
            nmcVar2.a();
        }
        return j;
    }

    @Override
    public final void q(MediaFormat mediaFormat) {
        this.d = mediaFormat;
    }

    public final String t() {
        String str;
        synchronized (((ArrayDeque) this.c)) {
            str = (String) ((ArrayDeque) this.c).peek();
        }
        return str;
    }

    public final String toString() {
        String str = "";
        switch (this.a) {
            case 23:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                thb thbVar = (thb) this.c;
                while (true) {
                    thbVar = (thb) thbVar.c;
                    if (thbVar != null) {
                        Object obj = thbVar.b;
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
                ds9 ds9Var = (ds9) ((ds9) this.c).d;
                while (ds9Var != null) {
                    Object obj2 = ds9Var.c;
                    sb2.append(str);
                    String str2 = (String) ds9Var.b;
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
                    ds9Var = (ds9) ds9Var.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    @Override
    public final long u(int i) {
        boolean z;
        long[] jArr = (long[]) this.d;
        boolean z2 = false;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        u1f.f(z);
        if (i < jArr.length) {
            z2 = true;
        }
        u1f.f(z2);
        return jArr[i];
    }

    public final void v(String str, String str2, String str3, String str4) {
        ik4 ik4Var = (ik4) this.c;
        if (str2 != null && str3 != null) {
            ik4Var.a();
            xk4 xk4Var = ik4Var.c;
            String str5 = xk4Var.h;
            ik4Var.a();
            String str6 = xk4Var.a;
            if (str5 != null) {
                URL url = new URL(rw6.p(str, ":", str4, ksb.m("https://fcmregistrations.googleapis.com/v1/projects/", str5, "/registrations/", str3, "/topicSubscriptions/")));
                if (r()) {
                    StringBuilder m = ksb.m("Topic ", str4, " for: ", str, " with url: ");
                    m.append(url);
                    Log.d("FirebaseMessaging", m.toString());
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
                            if (r()) {
                                Log.d("FirebaseMessaging", m00.j("Topic ", str4, " for: ", str, " succeeded."));
                                return;
                            }
                            return;
                        } else if (responseCode != 404 && responseCode != 403) {
                            if (responseCode >= 500) {
                                dt3.d("INTERNAL_SERVER_ERROR");
                                return;
                            }
                            throw new IOException("Topic " + str4 + " failed with status: " + responseCode);
                        } else {
                            if (r()) {
                                Log.d("FirebaseMessaging", "Topic " + str4 + " failed: " + responseMessage);
                            }
                            dt3.d(nf4.r("Topic ", str4, " failed: ", responseMessage));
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
            dt3.d("Project ID or API Key is missing");
            return;
        }
        dt3.d("FIS auth token or FIS ID is empty");
    }

    @Override
    public final List w(long j) {
        List list = (List) this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            long[] jArr = (long[]) this.c;
            int i2 = i << 1;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                a5d a5dVar = (a5d) list.get(i);
                s53 s53Var = a5dVar.a;
                if (s53Var.e == -3.4028235E38f) {
                    arrayList2.add(a5dVar);
                } else {
                    arrayList.add(s53Var);
                }
            }
        }
        Collections.sort(arrayList2, new bsa((byte) 17));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            s53 s53Var2 = ((a5d) arrayList2.get(i3)).a;
            arrayList.add(new s53(s53Var2.a, s53Var2.b, s53Var2.c, s53Var2.d, (-1) - i3, 1, s53Var2.g, s53Var2.h, s53Var2.i, s53Var2.n, s53Var2.o, s53Var2.j, s53Var2.k, s53Var2.l, s53Var2.m, s53Var2.p, s53Var2.q, s53Var2.r));
        }
        return arrayList;
    }

    public final void x() {
        ((TypedArray) this.c).recycle();
    }

    @Override
    public final int y() {
        return ((long[]) this.d).length;
    }

    public final boolean z(Object obj) {
        boolean remove;
        synchronized (((ArrayDeque) this.c)) {
            remove = ((ArrayDeque) this.c).remove(obj);
            if (remove) {
                ((ScheduledThreadPoolExecutor) this.d).execute(new lna(this, (byte) 3));
            }
        }
        return remove;
    }

    public ds9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public ds9(rt rtVar, p6f p6fVar) {
        this.a = (byte) 20;
        this.c = p6fVar;
        t1f.h(rtVar);
        this.b = rtVar;
    }

    public ds9(le9 le9Var) {
        this.a = (byte) 24;
        this.d = le9Var;
        this.c = new AtomicLong((ee1.b.nextLong() & 65535) * 10000);
    }

    public ds9(String str, byte b) {
        this.a = b;
        switch (b) {
            case 26:
                ds9 ds9Var = new ds9((byte) 25, false);
                this.c = ds9Var;
                this.d = ds9Var;
                this.b = str;
                return;
            default:
                thb thbVar = new thb((byte) 14, false);
                this.c = thbVar;
                this.d = thbVar;
                this.b = str;
                return;
        }
    }

    public ds9(rmc rmcVar, qmc qmcVar, i33 i33Var) {
        this.a = (byte) 15;
        rmcVar.getClass();
        qmcVar.getClass();
        i33Var.getClass();
        this.b = rmcVar;
        this.c = qmcVar;
        this.d = i33Var;
    }

    public ds9(String str, Boolean bool, nd1 nd1Var, String str2) {
        this.a = (byte) 8;
        this.b = str;
        this.c = str2;
        this.d = nd1Var;
    }

    public ds9(byte b, boolean z) {
        this.a = b;
    }

    public ds9(View view) {
        this.a = (byte) 13;
        this.d = view;
        cjc cjcVar = new cjc(this, view);
        this.b = cjcVar;
        view.addOnLayoutChangeListener(cjcVar);
    }

    public ds9(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.a = (byte) 5;
        this.c = new ArrayDeque();
        this.b = sharedPreferences;
        this.d = scheduledThreadPoolExecutor;
    }

    public ds9(Context context, TypedArray typedArray) {
        this.a = (byte) 7;
        this.b = context;
        this.c = typedArray;
    }

    public ds9(Context context, LocationManager locationManager) {
        this.a = (byte) 11;
        this.d = new Object();
        this.b = context;
        this.c = locationManager;
    }

    public ds9(ik4 ik4Var, FirebaseMessaging firebaseMessaging, rk4 rk4Var) {
        this.a = (byte) 9;
        this.b = rk4Var;
        this.c = ik4Var;
        this.d = firebaseMessaging;
    }

    public ds9(mkc mkcVar, uc1 uc1Var, ocb ocbVar) {
        this.a = (byte) 14;
        this.d = mkcVar;
        this.b = uc1Var;
        this.c = ocbVar;
    }

    public ds9(byte b) {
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

    public ds9(View view, xnc xncVar) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        this.a = (byte) 16;
        wc wcVar = new wc(this, (byte) 22);
        this.b = view;
        this.c = xncVar;
        view.addOnAttachStateChangeListener(wcVar);
        if (!view.isAttachedToWindow() || (viewTreeObserver2 = (ViewTreeObserver) this.d) == (viewTreeObserver = view.getViewTreeObserver())) {
            return;
        }
        if (viewTreeObserver2 != null) {
            if (viewTreeObserver2.isAlive()) {
                ((ViewTreeObserver) this.d).removeOnPreDrawListener(xncVar);
            }
            this.d = null;
        }
        this.d = viewTreeObserver;
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnPreDrawListener(xncVar);
        }
    }

    public ds9(String str, String str2) {
        this.a = (byte) 17;
        this.b = str;
        this.c = str2;
        this.d = str2.isEmpty() ? str : rw6.o(str, "/", str2);
    }

    public ds9(Object[] objArr, Object[] objArr2) {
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
        this.c = g(objArr, iArr);
        this.d = g(objArr2, iArr);
    }
}
