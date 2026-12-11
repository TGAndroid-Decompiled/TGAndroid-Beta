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
public class op9 implements dx9, u49, t49, ufb, rmb, OnCompleteListener, mh9 {
    public static op9 e;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public op9(ArrayList arrayList) {
        this.a = (byte) 19;
        this.b = DesugarCollections.unmodifiableList(new ArrayList(arrayList));
        this.c = new long[arrayList.size() << 1];
        for (int i = 0; i < arrayList.size(); i++) {
            k8d k8dVar = (k8d) arrayList.get(i);
            int i2 = i << 1;
            long[] jArr = (long[]) this.c;
            jArr[i2] = k8dVar.b;
            jArr[i2 + 1] = k8dVar.c;
        }
        long[] jArr2 = (long[]) this.c;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.d = copyOf;
        Arrays.sort(copyOf);
    }

    public static op9 d(View view) {
        return new op9(view);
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
        vqb vqbVar = jrb.U;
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

    public static op9 j(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        op9 op9Var = new op9(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) op9Var.c)) {
            ((ArrayDeque) op9Var.c).clear();
            String string = ((SharedPreferences) op9Var.b).getString("topic_operation_queue", "");
            if (!TextUtils.isEmpty(string) && string.contains(",")) {
                String[] split = string.split(",", -1);
                if (split.length == 0) {
                    Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                }
                for (String str : split) {
                    if (!TextUtils.isEmpty(str)) {
                        ((ArrayDeque) op9Var.c).add(str);
                    }
                }
                return op9Var;
            }
            return op9Var;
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

    public static op9 v(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new op9(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public final void A(int i, String str, String str2) {
        ((HashMap) this.b).put(str, str2);
        ((HashMap) this.c).put(str2, str);
        ((HashMap) this.d).put(str, Integer.valueOf(i));
    }

    public final void B(Object obj, String str) {
        op9 op9Var = new op9((byte) 26, false);
        ((op9) this.d).d = op9Var;
        this.d = op9Var;
        op9Var.c = obj;
        op9Var.b = str;
    }

    @Override
    public final void a(ArrayList arrayList) {
        unc uncVar = (unc) this.d;
        if (uncVar.b == ((zfb) this.c)) {
            uncVar.g = arrayList;
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z;
        rsd rsdVar = (rsd) this.b;
        String str = (String) this.c;
        w76 w76Var = (w76) this.d;
        zuf zufVar = (zuf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        if (rsdVar.G == 2) {
            z = true;
        } else {
            z = false;
        }
        f5f.j("Not connected to device", z);
        nkd nkdVar = (nkd) zufVar.k();
        Parcel R = nkdVar.R();
        R.writeString(str);
        ztd.c(R, w76Var);
        nkdVar.W(R, 13);
        synchronized (rsdVar.s) {
            if (rsdVar.p != null) {
                rsdVar.i(2477);
            }
            rsdVar.p = taskCompletionSource;
        }
    }

    @Override
    public final void b(long j, long j2, boolean z) {
        ((rd1) this.b).h(j, j2, z);
    }

    @Override
    public final void c() {
        unc uncVar = (unc) this.d;
        if (uncVar.b != ((zfb) this.c)) {
            return;
        }
        uncVar.c();
        uncVar.a.a();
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
        int b = nkc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override
    public final Object mo8get() {
        switch (this.a) {
            case 4:
                return new wo3((Context) ((w64) this.b).b, (rz9) ((u49) this.c).mo8get(), (tb0) ((wff) this.d).mo8get(), (byte) 13);
            case 5:
                return new qja((qz2) ((u9) this.b).a, (b0c) ((t49) this.c).mo8get(), (v93) ((t49) this.d).mo8get());
            default:
                return new pdc(new Object(), new wff((byte) 28), (ze3) ((ao2) this.b).mo8get(), (jb0) ((x5c) this.c).mo8get(), (k7d) ((mga) this.d).mo8get());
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
        g5f.f(z);
        if (i < jArr.length) {
            z2 = true;
        }
        g5f.f(z2);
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
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0 && (e2 = sd.e((Context) this.b, resourceId)) != null) {
            return e2;
        }
        return typedArray.getColorStateList(i);
    }

    public final Drawable m(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.c;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0) {
            return b0e.a((Context) this.b, resourceId);
        }
        return typedArray.getDrawable(i);
    }

    @Override
    public final List n(long j) {
        List list = (List) this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            long[] jArr = (long[]) this.c;
            int i2 = i << 1;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                k8d k8dVar = (k8d) list.get(i);
                t63 t63Var = k8dVar.a;
                if (t63Var.e == -3.4028235E38f) {
                    arrayList2.add(k8dVar);
                } else {
                    arrayList.add(t63Var);
                }
            }
        }
        Collections.sort(arrayList2, new ama((byte) 20));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            t63 t63Var2 = ((k8d) arrayList2.get(i3)).a;
            arrayList.add(new t63(t63Var2.a, t63Var2.b, t63Var2.c, t63Var2.d, (-1) - i3, 1, t63Var2.g, t63Var2.h, t63Var2.i, t63Var2.n, t63Var2.o, t63Var2.j, t63Var2.k, t63Var2.l, t63Var2.m, t63Var2.p, t63Var2.q, t63Var2.r));
        }
        return arrayList;
    }

    public final Drawable o(int i) {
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
    public final void onComplete(Task task) {
        String str = (String) this.c;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.d;
        aua auaVar = ((jx9) this.b).a;
        synchronized (auaVar) {
            auaVar.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    public final Typeface p(int i, int i2, hr hrVar) {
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
            ThreadLocal threadLocal = ml9.a;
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
                    fo6 fo6Var = wfc.b;
                    Typeface typeface = (Typeface) fo6Var.a(wfc.b(resources, resourceId, charSequence2, i3, i2));
                    if (typeface != null) {
                        new Handler(Looper.getMainLooper()).post(new yi9(hrVar, typeface, (byte) 10));
                        return typeface;
                    }
                    try {
                        if (charSequence2.toLowerCase().endsWith(".xml")) {
                            jr4 a = bwe.a(resources.getXml(resourceId), resources);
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
                                return wfc.a(context, a, resources, resourceId, charSequence2, typedValue.assetCookie, i2, hrVar);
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
                            Typeface d = wfc.a.d(context, resources, resourceId, charSequence2, i2);
                            if (d != null) {
                                fo6Var.b(wfc.b(resources, resourceId, charSequence2, i4, i2), d);
                                new Handler(Looper.getMainLooper()).post(new yi9(hrVar2, d, (byte) 10));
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

    public final void q(c65 c65Var) {
        try {
            x9f x9fVar = (x9f) this.c;
            hid hidVar = new hid(c65Var);
            Parcel R = x9fVar.R();
            iud.c(R, hidVar);
            x9fVar.V(R, 9);
        } catch (RemoteException e2) {
            t8d.j(e2);
        }
    }

    public final vpc r(ik2 ik2Var, String str) {
        boolean isInstance;
        vpc i;
        ypc ypcVar = (ypc) this.c;
        zpc zpcVar = (zpc) this.b;
        zpcVar.getClass();
        LinkedHashMap linkedHashMap = zpcVar.a;
        vpc vpcVar = (vpc) linkedHashMap.get(str);
        Class cls = ik2Var.a;
        cls.getClass();
        Map map = ik2.b;
        map.getClass();
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            isInstance = vfc.b(num.intValue(), vpcVar);
        } else {
            if (cls.isPrimitive()) {
                cls = tze.a(mg9.a(cls));
            }
            isInstance = cls.isInstance(vpcVar);
        }
        if (isInstance) {
            if (ypcVar instanceof k1a) {
                k1a k1aVar = (k1a) ypcVar;
                vpcVar.getClass();
                r86 r86Var = k1aVar.d;
                if (r86Var != null) {
                    np npVar = k1aVar.e;
                    npVar.getClass();
                    g1f.a(vpcVar, npVar, r86Var);
                }
            }
            vpcVar.getClass();
            return vpcVar;
        }
        bp7 bp7Var = new bp7((k43) this.d);
        ((LinkedHashMap) bp7Var.a).put(wcf.e, str);
        try {
            i = ypcVar.i(ik2Var, bp7Var);
        } catch (Error unused) {
            i = ypcVar.i(ik2Var, i43.b);
        }
        i.getClass();
        vpc vpcVar2 = (vpc) linkedHashMap.put(str, i);
        if (vpcVar2 != null) {
            vpcVar2.a();
        }
        return i;
    }

    @Override
    public final int s() {
        return ((long[]) this.d).length;
    }

    @Override
    public final void t(MediaFormat mediaFormat) {
        this.d = mediaFormat;
    }

    public final String toString() {
        String str = "";
        switch (this.a) {
            case 24:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                sxa sxaVar = (sxa) this.c;
                while (true) {
                    sxaVar = (sxa) sxaVar.c;
                    if (sxaVar != null) {
                        Object obj = sxaVar.b;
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
            case 27:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                op9 op9Var = (op9) ((op9) this.c).d;
                while (op9Var != null) {
                    Object obj2 = op9Var.c;
                    sb2.append(str);
                    String str2 = (String) op9Var.b;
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
                    op9Var = (op9) op9Var.d;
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
                URL url = new URL(xz6.o(str, ":", str4, gwb.l("https://fcmregistrations.googleapis.com/v1/projects/", str5, "/registrations/", str3, "/topicSubscriptions/")));
                if (u()) {
                    StringBuilder l = gwb.l("Topic ", str4, " for: ", str, " with url: ");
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
                                Log.d("FirebaseMessaging", j10.j("Topic ", str4, " for: ", str, " succeeded."));
                                return;
                            }
                            return;
                        } else if (responseCode != 404 && responseCode != 403) {
                            if (responseCode >= 500) {
                                fu3.d("INTERNAL_SERVER_ERROR");
                                return;
                            }
                            throw new IOException("Topic " + str4 + " failed with status: " + responseCode);
                        } else {
                            if (u()) {
                                Log.d("FirebaseMessaging", "Topic " + str4 + " failed: " + responseMessage);
                            }
                            fu3.d(ah4.q("Topic ", str4, " failed: ", responseMessage));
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
            fu3.d("Project ID or API Key is missing");
            return;
        }
        fu3.d("FIS auth token or FIS ID is empty");
    }

    public final void y() {
        ((TypedArray) this.c).recycle();
    }

    public final boolean z(Object obj) {
        boolean remove;
        synchronized (((ArrayDeque) this.c)) {
            remove = ((ArrayDeque) this.c).remove(obj);
            if (remove) {
                ((ScheduledThreadPoolExecutor) this.d).execute(new jia(this, (byte) 11));
            }
        }
        return remove;
    }

    public op9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public op9(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public op9(ph9 ph9Var) {
        this.a = (byte) 25;
        this.d = ph9Var;
        this.c = new AtomicLong((af1.b.nextLong() & 65535) * 10000);
    }

    public op9(f6a f6aVar, x9f x9fVar) {
        this.a = (byte) 21;
        this.c = x9fVar;
        f5f.h(f6aVar);
        this.b = f6aVar;
    }

    public op9(String str, byte b) {
        this.a = b;
        switch (b) {
            case 27:
                op9 op9Var = new op9((byte) 26, false);
                this.c = op9Var;
                this.d = op9Var;
                this.b = str;
                return;
            default:
                sxa sxaVar = new sxa((byte) 15, false);
                this.c = sxaVar;
                this.d = sxaVar;
                this.b = str;
                return;
        }
    }

    public op9(zpc zpcVar, ypc ypcVar, k43 k43Var) {
        this.a = (byte) 16;
        zpcVar.getClass();
        ypcVar.getClass();
        k43Var.getClass();
        this.b = zpcVar;
        this.c = ypcVar;
        this.d = k43Var;
    }

    public op9(String str, Boolean bool, je1 je1Var, String str2) {
        this.a = (byte) 9;
        this.b = str;
        this.c = str2;
        this.d = je1Var;
    }

    public op9(byte b, boolean z) {
        this.a = b;
    }

    public op9(View view) {
        this.a = (byte) 14;
        this.d = view;
        jmc jmcVar = new jmc(this, view);
        this.b = jmcVar;
        view.addOnLayoutChangeListener(jmcVar);
    }

    public op9(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.a = (byte) 6;
        this.c = new ArrayDeque();
        this.b = sharedPreferences;
        this.d = scheduledThreadPoolExecutor;
    }

    public op9(Context context, TypedArray typedArray) {
        this.a = (byte) 8;
        this.b = context;
        this.c = typedArray;
    }

    public op9(Context context, LocationManager locationManager) {
        this.a = (byte) 12;
        this.d = new Object();
        this.b = context;
        this.c = locationManager;
    }

    public op9(sl4 sl4Var, FirebaseMessaging firebaseMessaging, bm4 bm4Var) {
        this.a = (byte) 10;
        this.b = bm4Var;
        this.c = sl4Var;
        this.d = firebaseMessaging;
    }

    public op9(byte b) {
        this.a = b;
        switch (b) {
            case 29:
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

    public op9(View view, frc frcVar) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        this.a = (byte) 17;
        hd hdVar = new hd(this, (byte) 21);
        this.b = view;
        this.c = frcVar;
        view.addOnAttachStateChangeListener(hdVar);
        if (!view.isAttachedToWindow() || (viewTreeObserver2 = (ViewTreeObserver) this.d) == (viewTreeObserver = view.getViewTreeObserver())) {
            return;
        }
        if (viewTreeObserver2 != null) {
            if (viewTreeObserver2.isAlive()) {
                ((ViewTreeObserver) this.d).removeOnPreDrawListener(frcVar);
            }
            this.d = null;
        }
        this.d = viewTreeObserver;
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnPreDrawListener(frcVar);
        }
    }

    public op9(String str, String str2) {
        this.a = (byte) 18;
        this.b = str;
        this.c = str2;
        this.d = str2.isEmpty() ? str : ah4.y(str, "/", str2);
    }

    public op9(Object[] objArr, Object[] objArr2) {
        this.a = (byte) 7;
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
