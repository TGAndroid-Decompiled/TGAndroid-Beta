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
public class en9 implements py9, c69, b69, shb, oob, OnCompleteListener, ui9 {
    public static en9 e;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public en9(ArrayList arrayList) {
        this.a = (byte) 20;
        this.b = DesugarCollections.unmodifiableList(new ArrayList(arrayList));
        this.c = new long[arrayList.size() << 1];
        for (int i = 0; i < arrayList.size(); i++) {
            sad sadVar = (sad) arrayList.get(i);
            int i2 = i << 1;
            long[] jArr = (long[]) this.c;
            jArr[i2] = sadVar.b;
            jArr[i2 + 1] = sadVar.c;
        }
        long[] jArr2 = (long[]) this.c;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.d = copyOf;
        Arrays.sort(copyOf);
    }

    public static en9 e(View view) {
        return new en9(view);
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
        usb usbVar = itb.U;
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

    public static en9 l(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        en9 en9Var = new en9(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) en9Var.c)) {
            ((ArrayDeque) en9Var.c).clear();
            String string = ((SharedPreferences) en9Var.b).getString("topic_operation_queue", "");
            if (!TextUtils.isEmpty(string) && string.contains(",")) {
                String[] split = string.split(",", -1);
                if (split.length == 0) {
                    Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                }
                for (String str : split) {
                    if (!TextUtils.isEmpty(str)) {
                        ((ArrayDeque) en9Var.c).add(str);
                    }
                }
                return en9Var;
            }
            return en9Var;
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

    public static en9 v(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new en9(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public final boolean A(Object obj) {
        boolean remove;
        synchronized (((ArrayDeque) this.c)) {
            remove = ((ArrayDeque) this.c).remove(obj);
            if (remove) {
                ((ScheduledThreadPoolExecutor) this.d).execute(new bfa(this, (byte) 15));
            }
        }
        return remove;
    }

    public final void B(Object obj, String str) {
        en9 en9Var = new en9((byte) 27);
        ((en9) this.d).d = en9Var;
        this.d = en9Var;
        en9Var.c = obj;
        en9Var.b = str;
    }

    @Override
    public final void a(ArrayList arrayList) {
        zpc zpcVar = (zpc) this.d;
        if (zpcVar.b == ((xhb) this.c)) {
            zpcVar.g = arrayList;
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z;
        wud wudVar = (wud) this.c;
        String str = (String) this.b;
        x86 x86Var = (x86) this.d;
        fxf fxfVar = (fxf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        if (wudVar.G == 2) {
            z = true;
        } else {
            z = false;
        }
        n7f.j("Not connected to device", z);
        umd umdVar = (umd) fxfVar.k();
        Parcel R = umdVar.R();
        R.writeString(str);
        ewd.c(R, x86Var);
        umdVar.W(R, 13);
        synchronized (wudVar.s) {
            if (wudVar.p != null) {
                wudVar.i(2477);
            }
            wudVar.p = taskCompletionSource;
        }
    }

    @Override
    public final int b(long j) {
        long[] jArr = (long[]) this.d;
        int b = smc.b(jArr, j, false);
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
        o7f.f(z);
        if (i < jArr.length) {
            z2 = true;
        }
        o7f.f(z2);
        return jArr[i];
    }

    @Override
    public final void f() {
        zpc zpcVar = (zpc) this.d;
        if (zpcVar.b != ((xhb) this.c)) {
            return;
        }
        zpcVar.d();
        zpcVar.a.a();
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
                sad sadVar = (sad) list.get(i);
                h73 h73Var = sadVar.a;
                if (h73Var.e == -3.4028235E38f) {
                    arrayList2.add(sadVar);
                } else {
                    arrayList.add(h73Var);
                }
            }
        }
        Collections.sort(arrayList2, new qna((byte) 20));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            h73 h73Var2 = ((sad) arrayList2.get(i3)).a;
            arrayList.add(new h73(h73Var2.a, h73Var2.b, h73Var2.c, h73Var2.d, (-1) - i3, 1, h73Var2.g, h73Var2.h, h73Var2.i, h73Var2.n, h73Var2.o, h73Var2.j, h73Var2.k, h73Var2.l, h73Var2.m, h73Var2.p, h73Var2.q, h73Var2.r));
        }
        return arrayList;
    }

    @Override
    public final Object mo22get() {
        switch (this.a) {
            case 5:
                return new lp3((Context) ((pd3) this.b).b, (d1a) ((c69) this.c).mo22get(), (ub0) ((cif) this.d).mo22get(), (byte) 13);
            case 6:
                return new gla((d03) ((ax5) this.b).a, (d2c) ((b69) this.c).mo22get(), (ja3) ((b69) this.d).mo22get());
            default:
                return new tfc(new Object(), new cif((byte) 28), (nf3) ((mo2) this.b).mo22get(), (kb0) ((b8c) this.c).mo22get(), (s9d) ((cia) this.d).mo22get());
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
            return i2e.a((Context) this.b, resourceId);
        }
        return typedArray.getDrawable(i);
    }

    @Override
    public final void onComplete(Task task) {
        String str = (String) this.b;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.d;
        ova ovaVar = ((vy9) this.c).a;
        synchronized (ovaVar) {
            ovaVar.remove(str);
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
            ThreadLocal threadLocal = vm9.a;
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
                    gp6 gp6Var = aic.b;
                    Typeface typeface = (Typeface) gp6Var.a(aic.b(resources, resourceId, charSequence2, i3, i2));
                    if (typeface != null) {
                        new Handler(Looper.getMainLooper()).post(new gk9(irVar, typeface, (byte) 11));
                        return typeface;
                    }
                    try {
                        if (charSequence2.toLowerCase().endsWith(".xml")) {
                            zr4 a = jye.a(resources.getXml(resourceId), resources);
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
                                return aic.a(context, a, resources, resourceId, charSequence2, typedValue.assetCookie, i2, irVar);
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
                            Typeface d = aic.a.d(context, resources, resourceId, charSequence2, i2);
                            if (d != null) {
                                gp6Var.b(aic.b(resources, resourceId, charSequence2, i4, i2), d);
                                new Handler(Looper.getMainLooper()).post(new gk9(irVar2, d, (byte) 11));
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

    public final void s(x65 x65Var) {
        try {
            ecf ecfVar = (ecf) this.c;
            okd okdVar = new okd(x65Var);
            Parcel R = ecfVar.R();
            nwd.c(R, okdVar);
            ecfVar.V(R, 9);
        } catch (RemoteException e2) {
            bbd.g(e2);
        }
    }

    public final asc t(uk2 uk2Var, String str) {
        boolean isInstance;
        asc f;
        dsc dscVar = (dsc) this.c;
        esc escVar = (esc) this.b;
        escVar.getClass();
        LinkedHashMap linkedHashMap = escVar.a;
        asc ascVar = (asc) linkedHashMap.get(str);
        Class cls = uk2Var.a;
        cls.getClass();
        Map map = uk2.b;
        map.getClass();
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            isInstance = zhc.b(num.intValue(), ascVar);
        } else {
            if (cls.isPrimitive()) {
                cls = d2f.a(uh9.a(cls));
            }
            isInstance = cls.isInstance(ascVar);
        }
        if (isInstance) {
            if (dscVar instanceof w2a) {
                w2a w2aVar = (w2a) dscVar;
                ascVar.getClass();
                s96 s96Var = w2aVar.d;
                if (s96Var != null) {
                    op opVar = w2aVar.e;
                    opVar.getClass();
                    r3f.a(ascVar, opVar, s96Var);
                }
            }
            ascVar.getClass();
            return ascVar;
        }
        dq7 dq7Var = new dq7((x43) this.d);
        ((LinkedHashMap) dq7Var.a).put(cff.e, str);
        try {
            f = dscVar.f(uk2Var, dq7Var);
        } catch (Error unused) {
            f = dscVar.f(uk2Var, v43.b);
        }
        f.getClass();
        asc ascVar2 = (asc) linkedHashMap.put(str, f);
        if (ascVar2 != null) {
            ascVar2.a();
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
                hza hzaVar = (hza) this.c;
                while (true) {
                    hzaVar = (hza) hzaVar.c;
                    if (hzaVar != null) {
                        Object obj = hzaVar.b;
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
                en9 en9Var = (en9) ((en9) this.c).d;
                while (en9Var != null) {
                    Object obj2 = en9Var.c;
                    sb2.append(str);
                    String str2 = (String) en9Var.b;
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
                    en9Var = (en9) en9Var.d;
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
                URL url = new URL(g37.o(str, ":", str4, n4c.l("https://fcmregistrations.googleapis.com/v1/projects/", str5, "/registrations/", str3, "/topicSubscriptions/")));
                if (u()) {
                    StringBuilder l = n4c.l("Topic ", str4, " for: ", str, " with url: ");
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

    public final void y(hn9 hn9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(hn9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) hn9Var, (hn9) serializable);
    }

    public final void z() {
        ((TypedArray) this.c).recycle();
    }

    public en9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public en9(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public en9(Object obj, String str, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = str;
        this.d = obj2;
    }

    public en9(xi9 xi9Var) {
        this.a = (byte) 26;
        this.d = xi9Var;
        this.c = new AtomicLong((ef1.b.nextLong() & 65535) * 10000);
    }

    public en9(p7a p7aVar, ecf ecfVar) {
        this.a = (byte) 22;
        this.c = ecfVar;
        n7f.h(p7aVar);
        this.b = p7aVar;
    }

    public en9(String str, byte b) {
        this.a = b;
        switch (b) {
            case 28:
                en9 en9Var = new en9((byte) 27);
                this.c = en9Var;
                this.d = en9Var;
                this.b = str;
                return;
            default:
                hza hzaVar = new hza((byte) 15, false);
                this.c = hzaVar;
                this.d = hzaVar;
                this.b = str;
                return;
        }
    }

    public en9(esc escVar, dsc dscVar, x43 x43Var) {
        this.a = (byte) 17;
        escVar.getClass();
        dscVar.getClass();
        x43Var.getClass();
        this.b = escVar;
        this.c = dscVar;
        this.d = x43Var;
    }

    public en9(String str, Boolean bool, ne1 ne1Var, String str2) {
        this.a = (byte) 10;
        this.b = str;
        this.c = str2;
        this.d = ne1Var;
    }

    public en9(byte b) {
        this.a = b;
    }

    public en9(View view) {
        this.a = (byte) 15;
        this.d = view;
        ooc oocVar = new ooc(this, view);
        this.b = oocVar;
        view.addOnLayoutChangeListener(oocVar);
    }

    public en9(String str, in9[] in9VarArr) {
        this.a = (byte) 0;
        System.currentTimeMillis();
        this.b = str;
        this.c = in9VarArr;
        this.d = null;
    }

    public en9(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.a = (byte) 7;
        this.c = new ArrayDeque();
        this.b = sharedPreferences;
        this.d = scheduledThreadPoolExecutor;
    }

    public en9(Context context, TypedArray typedArray) {
        this.a = (byte) 9;
        this.b = context;
        this.c = typedArray;
    }

    public en9(Context context, LocationManager locationManager) {
        this.a = (byte) 13;
        this.d = new Object();
        this.b = context;
        this.c = locationManager;
    }

    public en9(jm4 jm4Var, FirebaseMessaging firebaseMessaging, sm4 sm4Var) {
        this.a = (byte) 11;
        this.b = sm4Var;
        this.c = jm4Var;
        this.d = firebaseMessaging;
    }

    public en9() {
        this.a = (byte) 4;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public en9(View view, ktc ktcVar) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        this.a = (byte) 18;
        id idVar = new id(this, (byte) 21);
        this.b = view;
        this.c = ktcVar;
        view.addOnAttachStateChangeListener(idVar);
        if (!view.isAttachedToWindow() || (viewTreeObserver2 = (ViewTreeObserver) this.d) == (viewTreeObserver = view.getViewTreeObserver())) {
            return;
        }
        if (viewTreeObserver2 != null) {
            if (viewTreeObserver2.isAlive()) {
                ((ViewTreeObserver) this.d).removeOnPreDrawListener(ktcVar);
            }
            this.d = null;
        }
        this.d = viewTreeObserver;
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnPreDrawListener(ktcVar);
        }
    }

    public en9(String str, String str2) {
        this.a = (byte) 19;
        this.b = str;
        this.c = str2;
        this.d = str2.isEmpty() ? str : jo4.x(str, "/", str2);
    }

    public en9(Object[] objArr, Object[] objArr2) {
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
