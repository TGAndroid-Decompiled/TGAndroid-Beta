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
import java.util.concurrent.atomic.AtomicLong;
import org.xmlpull.v1.XmlPullParserException;
public class cn9 implements ny9, a69, z59, qhb, mob, OnCompleteListener, si9 {
    public static cn9 e;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public cn9(ArrayList arrayList) {
        this.a = (byte) 20;
        this.b = DesugarCollections.unmodifiableList(new ArrayList(arrayList));
        this.c = new long[arrayList.size() << 1];
        for (int i = 0; i < arrayList.size(); i++) {
            qad qadVar = (qad) arrayList.get(i);
            int i2 = i << 1;
            long[] jArr = (long[]) this.c;
            jArr[i2] = qadVar.b;
            jArr[i2 + 1] = qadVar.c;
        }
        long[] jArr2 = (long[]) this.c;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.d = copyOf;
        Arrays.sort(copyOf);
    }

    public static cn9 e(View view) {
        return new cn9(view);
    }

    public static Object i(Task task) {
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

    public static Object[] k(Object[] objArr, int[] iArr) {
        int length = objArr.length;
        Class<?> componentType = objArr.getClass().getComponentType();
        rsb rsbVar = ftb.U;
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

    public static cn9 l(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        cn9 cn9Var = new cn9(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) cn9Var.c)) {
            ((ArrayDeque) cn9Var.c).clear();
            String string = ((SharedPreferences) cn9Var.b).getString("topic_operation_queue", "");
            if (!TextUtils.isEmpty(string) && string.contains(",")) {
                String[] split = string.split(",", -1);
                if (split.length == 0) {
                    Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                }
                for (String str : split) {
                    if (!TextUtils.isEmpty(str)) {
                        ((ArrayDeque) cn9Var.c).add(str);
                    }
                }
                return cn9Var;
            }
            return cn9Var;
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

    public static cn9 v(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new cn9(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public final boolean A(Object obj) {
        boolean remove;
        synchronized (((ArrayDeque) this.c)) {
            remove = ((ArrayDeque) this.c).remove(obj);
            if (remove) {
                ((ScheduledThreadPoolExecutor) this.d).execute(new afa(this, (byte) 14));
            }
        }
        return remove;
    }

    public final void B(Object obj, String str) {
        cn9 cn9Var = new cn9((byte) 27);
        ((cn9) this.d).d = cn9Var;
        this.d = cn9Var;
        cn9Var.c = obj;
        cn9Var.b = str;
    }

    @Override
    public final void a(ArrayList arrayList) {
        xpc xpcVar = (xpc) this.d;
        if (xpcVar.b == ((vhb) this.c)) {
            xpcVar.g = arrayList;
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z;
        uud uudVar = (uud) this.c;
        String str = (String) this.b;
        v86 v86Var = (v86) this.d;
        dxf dxfVar = (dxf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        if (uudVar.G == 2) {
            z = true;
        } else {
            z = false;
        }
        l7f.j("Not connected to device", z);
        smd smdVar = (smd) dxfVar.k();
        Parcel R = smdVar.R();
        R.writeString(str);
        cwd.c(R, v86Var);
        smdVar.W(R, 13);
        synchronized (uudVar.s) {
            if (uudVar.p != null) {
                uudVar.i(2477);
            }
            uudVar.p = taskCompletionSource;
        }
    }

    @Override
    public final int b(long j) {
        long[] jArr = (long[]) this.d;
        int b = pmc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override
    public final void c(long j, long j2, boolean z) {
        ((ud1) this.b).i(j, j2, z);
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
        m7f.f(z);
        if (i < jArr.length) {
            z2 = true;
        }
        m7f.f(z2);
        return jArr[i];
    }

    @Override
    public final void f() {
        xpc xpcVar = (xpc) this.d;
        if (xpcVar.b != ((vhb) this.c)) {
            return;
        }
        xpcVar.d();
        xpcVar.a.a();
    }

    @Override
    public final List g(long j) {
        List list = (List) this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            long[] jArr = (long[]) this.c;
            int i2 = i << 1;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                qad qadVar = (qad) list.get(i);
                h73 h73Var = qadVar.a;
                if (h73Var.e == -3.4028235E38f) {
                    arrayList2.add(qadVar);
                } else {
                    arrayList.add(h73Var);
                }
            }
        }
        Collections.sort(arrayList2, new ona((byte) 20));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            h73 h73Var2 = ((qad) arrayList2.get(i3)).a;
            arrayList.add(new h73(h73Var2.a, h73Var2.b, h73Var2.c, h73Var2.d, (-1) - i3, 1, h73Var2.g, h73Var2.h, h73Var2.i, h73Var2.n, h73Var2.o, h73Var2.j, h73Var2.k, h73Var2.l, h73Var2.m, h73Var2.p, h73Var2.q, h73Var2.r));
        }
        return arrayList;
    }

    @Override
    public final Object mo22get() {
        switch (this.a) {
            case 5:
                return new lp3((Context) ((pd3) this.b).b, (b1a) ((a69) this.c).mo22get(), (ub0) ((aif) this.d).mo22get(), (byte) 13);
            case 6:
                return new ela((d03) ((yw5) this.b).a, (b2c) ((z59) this.c).mo22get(), (ja3) ((z59) this.d).mo22get());
            default:
                return new rfc(new Object(), new aif((byte) 28), (nf3) ((mo2) this.b).mo22get(), (kb0) ((z7c) this.c).mo22get(), (q9d) ((aia) this.d).mo22get());
        }
    }

    @Override
    public final int h() {
        return ((long[]) this.d).length;
    }

    public final String j(int i, long j, long j2, String str) {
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

    public final ColorStateList m(int i) {
        int resourceId;
        ColorStateList e2;
        TypedArray typedArray = (TypedArray) this.c;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0 && (e2 = td.e((Context) this.b, resourceId)) != null) {
            return e2;
        }
        return typedArray.getColorStateList(i);
    }

    @Override
    public final void n(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bufferInfo.size);
        byteBuffer.position(bufferInfo.offset);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        allocateDirect.put(byteBuffer).flip();
        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
        bufferInfo2.set(0, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
        ((ArrayList) this.b).add(allocateDirect);
        ((ArrayList) this.c).add(bufferInfo2);
    }

    public final Drawable o(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.c;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0) {
            return g2e.a((Context) this.b, resourceId);
        }
        return typedArray.getDrawable(i);
    }

    @Override
    public final void onComplete(Task task) {
        String str = (String) this.b;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.d;
        mva mvaVar = ((ty9) this.c).a;
        synchronized (mvaVar) {
            mvaVar.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    public final Drawable p(int i) {
        int resourceId;
        Drawable f;
        if (((TypedArray) this.c).hasValue(i) && (resourceId = ((TypedArray) this.c).getResourceId(i, 0)) != 0) {
            fq a = fq.a();
            Context context = (Context) this.b;
            synchronized (a) {
                f = a.a.f(resourceId, context, true);
            }
            return f;
        }
        return null;
    }

    @Override
    public final void q(MediaFormat mediaFormat) {
        this.d = mediaFormat;
    }

    public final Typeface r(int i, int i2, ir irVar) {
        ir irVar2;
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
            ThreadLocal threadLocal = tm9.a;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence != null) {
                    String charSequence2 = charSequence.toString();
                    if (!charSequence2.startsWith("res/")) {
                        irVar.e();
                        return null;
                    }
                    int i3 = typedValue.assetCookie;
                    ep6 ep6Var = yhc.b;
                    Typeface typeface = (Typeface) ep6Var.a(yhc.b(resources, resourceId, charSequence2, i3, i2));
                    if (typeface != null) {
                        new Handler(Looper.getMainLooper()).post(new ek9(irVar, typeface, (byte) 11));
                        return typeface;
                    }
                    try {
                        if (charSequence2.toLowerCase().endsWith(".xml")) {
                            zr4 a = hye.a(resources.getXml(resourceId), resources);
                            if (a == null) {
                                try {
                                    Log.e("ResourcesCompat", "Failed to find font-family tag");
                                    irVar.e();
                                    return null;
                                } catch (IOException e2) {
                                    iOException = e2;
                                    irVar2 = irVar;
                                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                                    irVar2.e();
                                    return null;
                                } catch (XmlPullParserException e3) {
                                    xmlPullParserException = e3;
                                    irVar2 = irVar;
                                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                                    irVar2.e();
                                    return null;
                                }
                            }
                            try {
                                return yhc.a(context, a, resources, resourceId, charSequence2, typedValue.assetCookie, i2, irVar);
                            } catch (IOException e4) {
                                e = e4;
                                irVar2 = irVar;
                                iOException = e;
                                Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                                irVar2.e();
                                return null;
                            } catch (XmlPullParserException e5) {
                                e = e5;
                                irVar2 = irVar;
                                xmlPullParserException = e;
                                Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                                irVar2.e();
                                return null;
                            }
                        }
                        irVar2 = irVar;
                        try {
                            int i4 = typedValue.assetCookie;
                            Typeface d = yhc.a.d(context, resources, resourceId, charSequence2, i2);
                            if (d != null) {
                                ep6Var.b(yhc.b(resources, resourceId, charSequence2, i4, i2), d);
                                new Handler(Looper.getMainLooper()).post(new ek9(irVar2, d, (byte) 11));
                            } else {
                                irVar2.e();
                            }
                            return d;
                        } catch (IOException e6) {
                            e = e6;
                            iOException = e;
                            Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                            irVar2.e();
                            return null;
                        } catch (XmlPullParserException e7) {
                            e = e7;
                            xmlPullParserException = e;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                            irVar2.e();
                            return null;
                        }
                    } catch (IOException e8) {
                        e = e8;
                        irVar2 = irVar;
                    } catch (XmlPullParserException e9) {
                        e = e9;
                        irVar2 = irVar;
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

    public final void s(v65 v65Var) {
        try {
            ccf ccfVar = (ccf) this.c;
            mkd mkdVar = new mkd(v65Var);
            Parcel R = ccfVar.R();
            lwd.c(R, mkdVar);
            ccfVar.V(R, 9);
        } catch (RemoteException e2) {
            zad.g(e2);
        }
    }

    public final yrc t(uk2 uk2Var, String str) {
        boolean isInstance;
        yrc f;
        bsc bscVar = (bsc) this.c;
        csc cscVar = (csc) this.b;
        cscVar.getClass();
        LinkedHashMap linkedHashMap = cscVar.a;
        yrc yrcVar = (yrc) linkedHashMap.get(str);
        Class cls = uk2Var.a;
        cls.getClass();
        Map map = uk2.b;
        map.getClass();
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            isInstance = xhc.b(num.intValue(), yrcVar);
        } else {
            if (cls.isPrimitive()) {
                cls = b2f.a(sh9.a(cls));
            }
            isInstance = cls.isInstance(yrcVar);
        }
        if (isInstance) {
            if (bscVar instanceof u2a) {
                u2a u2aVar = (u2a) bscVar;
                yrcVar.getClass();
                q96 q96Var = u2aVar.d;
                if (q96Var != null) {
                    op opVar = u2aVar.e;
                    opVar.getClass();
                    p3f.a(yrcVar, opVar, q96Var);
                }
            }
            yrcVar.getClass();
            return yrcVar;
        }
        bq7 bq7Var = new bq7((x43) this.d);
        ((LinkedHashMap) bq7Var.a).put(aff.e, str);
        try {
            f = bscVar.f(uk2Var, bq7Var);
        } catch (Error unused) {
            f = bscVar.f(uk2Var, v43.b);
        }
        f.getClass();
        yrc yrcVar2 = (yrc) linkedHashMap.put(str, f);
        if (yrcVar2 != null) {
            yrcVar2.a();
        }
        return f;
    }

    public final String toString() {
        String str = "";
        switch (this.a) {
            case 0:
                return (String) this.b;
            case 25:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                fza fzaVar = (fza) this.c;
                while (true) {
                    fzaVar = (fza) fzaVar.c;
                    if (fzaVar != null) {
                        Object obj = fzaVar.b;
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
            case 28:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                cn9 cn9Var = (cn9) ((cn9) this.c).d;
                while (cn9Var != null) {
                    Object obj2 = cn9Var.c;
                    sb2.append(str);
                    String str2 = (String) cn9Var.b;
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
                    cn9Var = (cn9) cn9Var.d;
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
        jm4 jm4Var = (jm4) this.c;
        if (str2 != null && str3 != null) {
            jm4Var.a();
            ym4 ym4Var = jm4Var.c;
            String str5 = ym4Var.h;
            jm4Var.a();
            String str6 = ym4Var.a;
            if (str5 != null) {
                URL url = new URL(e37.o(str, ":", str4, l4c.l("https://fcmregistrations.googleapis.com/v1/projects/", str5, "/registrations/", str3, "/topicSubscriptions/")));
                if (u()) {
                    StringBuilder l = l4c.l("Topic ", str4, " for: ", str, " with url: ");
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
                                Log.d("FirebaseMessaging", o40.k("Topic ", str4, " for: ", str, " succeeded."));
                                return;
                            }
                            return;
                        } else if (responseCode != 404 && responseCode != 403) {
                            if (responseCode >= 500) {
                                wu3.d("INTERNAL_SERVER_ERROR");
                                return;
                            }
                            throw new IOException("Topic " + str4 + " failed with status: " + responseCode);
                        } else {
                            if (u()) {
                                Log.d("FirebaseMessaging", "Topic " + str4 + " failed: " + responseMessage);
                            }
                            wu3.d(jo4.q("Topic ", str4, " failed: ", responseMessage));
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
            wu3.d("Project ID or API Key is missing");
            return;
        }
        wu3.d("FIS auth token or FIS ID is empty");
    }

    public final void y(fn9 fn9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(fn9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) fn9Var, (fn9) serializable);
    }

    public final void z() {
        ((TypedArray) this.c).recycle();
    }

    public cn9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public cn9(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public cn9(Object obj, String str, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = str;
        this.d = obj2;
    }

    public cn9(vi9 vi9Var) {
        this.a = (byte) 26;
        this.d = vi9Var;
        this.c = new AtomicLong((ef1.b.nextLong() & 65535) * 10000);
    }

    public cn9(n7a n7aVar, ccf ccfVar) {
        this.a = (byte) 22;
        this.c = ccfVar;
        l7f.h(n7aVar);
        this.b = n7aVar;
    }

    public cn9(String str, byte b) {
        this.a = b;
        switch (b) {
            case 28:
                cn9 cn9Var = new cn9((byte) 27);
                this.c = cn9Var;
                this.d = cn9Var;
                this.b = str;
                return;
            default:
                fza fzaVar = new fza((byte) 15, false);
                this.c = fzaVar;
                this.d = fzaVar;
                this.b = str;
                return;
        }
    }

    public cn9(csc cscVar, bsc bscVar, x43 x43Var) {
        this.a = (byte) 17;
        cscVar.getClass();
        bscVar.getClass();
        x43Var.getClass();
        this.b = cscVar;
        this.c = bscVar;
        this.d = x43Var;
    }

    public cn9(String str, Boolean bool, ne1 ne1Var, String str2) {
        this.a = (byte) 10;
        this.b = str;
        this.c = str2;
        this.d = ne1Var;
    }

    public cn9(byte b) {
        this.a = b;
    }

    public cn9(View view) {
        this.a = (byte) 15;
        this.d = view;
        loc locVar = new loc(this, view);
        this.b = locVar;
        view.addOnLayoutChangeListener(locVar);
    }

    public cn9(String str, gn9[] gn9VarArr) {
        this.a = (byte) 0;
        System.currentTimeMillis();
        this.b = str;
        this.c = gn9VarArr;
        this.d = null;
    }

    public cn9(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.a = (byte) 7;
        this.c = new ArrayDeque();
        this.b = sharedPreferences;
        this.d = scheduledThreadPoolExecutor;
    }

    public cn9(Context context, TypedArray typedArray) {
        this.a = (byte) 9;
        this.b = context;
        this.c = typedArray;
    }

    public cn9(Context context, LocationManager locationManager) {
        this.a = (byte) 13;
        this.d = new Object();
        this.b = context;
        this.c = locationManager;
    }

    public cn9(jm4 jm4Var, FirebaseMessaging firebaseMessaging, sm4 sm4Var) {
        this.a = (byte) 11;
        this.b = sm4Var;
        this.c = jm4Var;
        this.d = firebaseMessaging;
    }

    public cn9() {
        this.a = (byte) 4;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public cn9(View view, itc itcVar) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        this.a = (byte) 18;
        id idVar = new id(this, (byte) 21);
        this.b = view;
        this.c = itcVar;
        view.addOnAttachStateChangeListener(idVar);
        if (!view.isAttachedToWindow() || (viewTreeObserver2 = (ViewTreeObserver) this.d) == (viewTreeObserver = view.getViewTreeObserver())) {
            return;
        }
        if (viewTreeObserver2 != null) {
            if (viewTreeObserver2.isAlive()) {
                ((ViewTreeObserver) this.d).removeOnPreDrawListener(itcVar);
            }
            this.d = null;
        }
        this.d = viewTreeObserver;
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnPreDrawListener(itcVar);
        }
    }

    public cn9(String str, String str2) {
        this.a = (byte) 19;
        this.b = str;
        this.c = str2;
        this.d = str2.isEmpty() ? str : jo4.x(str, "/", str2);
    }

    public cn9(Object[] objArr, Object[] objArr2) {
        this.a = (byte) 8;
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
        this.c = k(objArr, iArr);
        this.d = k(objArr2, iArr);
    }
}
