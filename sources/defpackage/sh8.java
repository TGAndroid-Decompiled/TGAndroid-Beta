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
public final class sh8 implements jga, ple, mo8, ws9, i7a, je9, ie9, wh5, ai5, erb, jyb, OnCompleteListener, cr9 {
    public static sh8 e;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public sh8(ArrayList arrayList) {
        this.a = (byte) 24;
        this.b = DesugarCollections.unmodifiableList(new ArrayList(arrayList));
        this.c = new long[arrayList.size() << 1];
        for (int i = 0; i < arrayList.size(); i++) {
            u6f u6fVar = (u6f) arrayList.get(i);
            int i2 = i << 1;
            long[] jArr = (long[]) this.c;
            jArr[i2] = u6fVar.b;
            jArr[i2 + 1] = u6fVar.c;
        }
        long[] jArr2 = (long[]) this.c;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.d = copyOf;
        Arrays.sort(copyOf);
    }

    public static sh8 F(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        sh8 sh8Var = new sh8(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) sh8Var.c)) {
            ((ArrayDeque) sh8Var.c).clear();
            String string = ((SharedPreferences) sh8Var.b).getString("topic_operation_queue", "");
            if (!TextUtils.isEmpty(string) && string.contains(",")) {
                String[] split = string.split(",", -1);
                if (split.length == 0) {
                    Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                }
                for (String str : split) {
                    if (!TextUtils.isEmpty(str)) {
                        ((ArrayDeque) sh8Var.c).add(str);
                    }
                }
                return sh8Var;
            }
            return sh8Var;
        }
    }

    public static int R(vh7 vh7Var, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            vh7 vh7Var2 = (vh7) arrayList.get(i);
            if (vh7Var2 == vh7Var || (vh7Var2.i1() == vh7Var.i1() && vh7.E0(vh7Var2.k) == vh7.E0(vh7Var.k))) {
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

    public static sh8 T(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new sh8(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public static sh8 o(View view) {
        return new sh8(view);
    }

    public static Object r(Task task) {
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

    public static Object[] y(Object[] objArr, int[] iArr) {
        int length = objArr.length;
        Class<?> componentType = objArr.getClass().getComponentType();
        bmd bmdVar = pmd.a0;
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

    @Override
    public final void A() {
        ((yya) this.b).h.P0(true);
    }

    @Override
    public final void B(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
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
    public final List C(long j) {
        List list = (List) this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            long[] jArr = (long[]) this.c;
            int i2 = i << 1;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                u6f u6fVar = (u6f) list.get(i);
                f93 f93Var = u6fVar.a;
                if (f93Var.e == -3.4028235E38f) {
                    arrayList2.add(u6fVar);
                } else {
                    arrayList.add(f93Var);
                }
            }
        }
        Collections.sort(arrayList2, new rfa((byte) 28));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            f93 f93Var2 = ((u6f) arrayList2.get(i3)).a;
            arrayList.add(new f93(f93Var2.a, f93Var2.b, f93Var2.c, f93Var2.d, (-1) - i3, 1, f93Var2.g, f93Var2.h, f93Var2.i, f93Var2.n, f93Var2.o, f93Var2.j, f93Var2.k, f93Var2.l, f93Var2.m, f93Var2.p, f93Var2.q, f93Var2.r));
        }
        return arrayList;
    }

    @Override
    public final void D(MediaFormat mediaFormat) {
        this.d = mediaFormat;
    }

    @Override
    public final int E(Object obj) {
        fpb fpbVar;
        h1b[] h1bVarArr = ((s1b) this.d).i1;
        to9 adapter = ((yya) this.b).h.getAdapter();
        if (adapter instanceof p1b) {
            p1b p1bVar = (p1b) adapter;
            ArrayList arrayList = p1bVar.r;
            int indexOf = arrayList.indexOf(obj);
            if (indexOf >= 0) {
                return indexOf;
            }
            if ((obj instanceof vh7) && (fpbVar = p1bVar.s) != null) {
                int R = R((vh7) obj, fpbVar.i);
                if (R >= 0) {
                    return arrayList.size() + R;
                }
                return Integer.MIN_VALUE;
            }
            return Integer.MIN_VALUE;
        } else if (obj instanceof vh7) {
            int R2 = R((vh7) obj, h1bVarArr[0].a);
            if (R2 >= 0) {
                return h1bVarArr[0].m + R2;
            }
            return Integer.MIN_VALUE;
        } else {
            return Integer.MIN_VALUE;
        }
    }

    @Override
    public final void G(zh5 zh5Var) {
        int i;
        int[] iArr;
        int i2;
        p42 p42Var = (p42) this.c;
        yya yyaVar = (yya) this.b;
        to9 adapter = yyaVar.h.getAdapter();
        if (adapter == null || ((i = adapter.b()) == 1 && adapter.d(0) == 2)) {
            i = 0;
        }
        int paddingBottom = yyaVar.h.getPaddingBottom();
        zh5Var.j = false;
        zh5Var.k = false;
        zh5Var.l = i;
        zh5Var.m = 0;
        zh5Var.n = paddingBottom;
        int width = yyaVar.h.getWidth();
        for (int i3 : (int[]) zh5Var.c.clone()) {
            int e0 = s1b.e0(i3);
            p42Var.b(width, e0, i3, e0);
            int i4 = p42Var.c;
            if (yyaVar.h.getAdapter() instanceof p1b) {
                i2 = (int) (i4 * 1.25f);
            } else {
                i2 = i4;
            }
            int i5 = p42Var.b;
            int i6 = p42Var.d;
            int i7 = p42Var.c;
            int i8 = p42Var.a;
            zh5Var.p(i3, i4, i2, i5, i6, xr1.i(i8, 1, i5, i7 * i8), 0);
        }
    }

    public final ColorStateList H(int i) {
        int resourceId;
        ColorStateList g;
        TypedArray typedArray = (TypedArray) this.c;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0 && (g = te.g((Context) this.b, resourceId)) != null) {
            return g;
        }
        return typedArray.getColorStateList(i);
    }

    @Override
    public final float I() {
        return ((yya) this.b).h.getPaddingTop();
    }

    public final Drawable J(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.c;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0) {
            return uyf.a((Context) this.b, resourceId);
        }
        return typedArray.getDrawable(i);
    }

    @Override
    public final int K() {
        return ((yya) this.b).s.J;
    }

    public final Drawable L(int i) {
        int resourceId;
        Drawable f;
        if (((TypedArray) this.c).hasValue(i) && (resourceId = ((TypedArray) this.c).getResourceId(i, 0)) != 0) {
            er a = er.a();
            Context context = (Context) this.b;
            synchronized (a) {
                f = a.a.f(resourceId, context, true);
            }
            return f;
        }
        return null;
    }

    public final Typeface M(int i, int i2, hs hsVar) {
        hs hsVar2;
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
            ThreadLocal threadLocal = fv9.a;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence != null) {
                    String charSequence2 = charSequence.toString();
                    if (!charSequence2.startsWith("res/")) {
                        hsVar.f();
                        return null;
                    }
                    int i3 = typedValue.assetCookie;
                    pv6 pv6Var = bce.b;
                    Typeface typeface = (Typeface) pv6Var.a(bce.b(resources, resourceId, charSequence2, i3, i2));
                    if (typeface != null) {
                        new Handler(Looper.getMainLooper()).post(new wg9(hsVar, typeface, (byte) 26));
                        return typeface;
                    }
                    try {
                        if (charSequence2.toLowerCase().endsWith(".xml")) {
                            tw4 a = wug.a(resources.getXml(resourceId), resources);
                            if (a == null) {
                                try {
                                    Log.e("ResourcesCompat", "Failed to find font-family tag");
                                    hsVar.f();
                                    return null;
                                } catch (IOException e2) {
                                    iOException = e2;
                                    hsVar2 = hsVar;
                                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                                    hsVar2.f();
                                    return null;
                                } catch (XmlPullParserException e3) {
                                    xmlPullParserException = e3;
                                    hsVar2 = hsVar;
                                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                                    hsVar2.f();
                                    return null;
                                }
                            }
                            try {
                                return bce.a(context, a, resources, resourceId, charSequence2, typedValue.assetCookie, i2, hsVar);
                            } catch (IOException e4) {
                                e = e4;
                                hsVar2 = hsVar;
                                iOException = e;
                                Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                                hsVar2.f();
                                return null;
                            } catch (XmlPullParserException e5) {
                                e = e5;
                                hsVar2 = hsVar;
                                xmlPullParserException = e;
                                Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                                hsVar2.f();
                                return null;
                            }
                        }
                        hsVar2 = hsVar;
                        try {
                            int i4 = typedValue.assetCookie;
                            Typeface d = bce.a.d(context, resources, resourceId, charSequence2, i2);
                            if (d != null) {
                                pv6Var.b(bce.b(resources, resourceId, charSequence2, i4, i2), d);
                                new Handler(Looper.getMainLooper()).post(new wg9(hsVar2, d, (byte) 26));
                            } else {
                                hsVar2.f();
                            }
                            return d;
                        } catch (IOException e6) {
                            e = e6;
                            iOException = e;
                            Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                            hsVar2.f();
                            return null;
                        } catch (XmlPullParserException e7) {
                            e = e7;
                            xmlPullParserException = e;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                            hsVar2.f();
                            return null;
                        }
                    } catch (IOException e8) {
                        e = e8;
                        hsVar2 = hsVar;
                    } catch (XmlPullParserException e9) {
                        e = e9;
                        hsVar2 = hsVar;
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

    @Override
    public final void N(int i, boolean z) {
        s1b s1bVar = (s1b) this.d;
        yya yyaVar = (yya) this.b;
        if (z) {
            boolean m0 = s1b.m0(yyaVar.y);
            s1bVar.f1[m0 ? 1 : 0] = i;
            if (!m0) {
                pxa.C(i);
            } else if (s1bVar.X(yyaVar.y) >= 5 || s1b.z0(yyaVar.y)) {
                pxa.G(i);
            }
        }
        yyaVar.h.K1();
        an.a4(yyaVar.h);
        yyaVar.g();
        s1bVar.H1(yyaVar, true);
        yyaVar.h.invalidate();
        ea5 ea5Var = s1bVar.W1;
        if (ea5Var != null) {
            ea5Var.g();
        }
    }

    public final void O(oc5 oc5Var) {
        try {
            e8h e8hVar = (e8h) this.c;
            xgf xgfVar = new xgf(oc5Var);
            Parcel R = e8hVar.R();
            qsf.c(R, xgfVar);
            e8hVar.V(R, 9);
        } catch (RemoteException e2) {
            yaf.j(e2);
        }
    }

    public final xne P(sm2 sm2Var, String str) {
        boolean isInstance;
        xne s;
        aoe aoeVar = (aoe) this.c;
        coe coeVar = (coe) this.b;
        coeVar.getClass();
        LinkedHashMap linkedHashMap = coeVar.a;
        xne xneVar = (xne) linkedHashMap.get(str);
        Class cls = sm2Var.a;
        cls.getClass();
        Map map = sm2.b;
        map.getClass();
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            isInstance = ace.b(num.intValue(), xneVar);
        } else {
            if (cls.isPrimitive()) {
                cls = fzg.a(cq9.a(cls));
            }
            isInstance = cls.isInstance(xneVar);
        }
        if (isInstance) {
            if (aoeVar instanceof rba) {
                rba rbaVar = (rba) aoeVar;
                xneVar.getClass();
                xf6 xf6Var = rbaVar.d;
                if (xf6Var != null) {
                    nq nqVar = rbaVar.e;
                    nqVar.getClass();
                    c0h.a(xneVar, nqVar, xf6Var);
                }
            }
            xneVar.getClass();
            return xneVar;
        }
        jx7 jx7Var = new jx7((x63) this.d);
        ((LinkedHashMap) jx7Var.a).put(ihh.e, str);
        try {
            s = aoeVar.s(sm2Var, jx7Var);
        } catch (Error unused) {
            s = aoeVar.s(sm2Var, v63.b);
        }
        s.getClass();
        xne xneVar2 = (xne) linkedHashMap.put(str, s);
        if (xneVar2 != null) {
            xneVar2.a();
        }
        return s;
    }

    @Override
    public final int Q() {
        return ((long[]) this.d).length;
    }

    public final String U() {
        String str;
        synchronized (((ArrayDeque) this.c)) {
            str = (String) ((ArrayDeque) this.c).peek();
        }
        return str;
    }

    public final void V(String str, String str2, String str3, String str4) {
        yq4 yq4Var = (yq4) this.c;
        if (str2 != null && str3 != null) {
            yq4Var.a();
            nr4 nr4Var = yq4Var.c;
            String str5 = nr4Var.h;
            yq4Var.a();
            String str6 = nr4Var.a;
            if (str5 != null) {
                URL url = new URL(qz6.p(str, ":", str4, ayb.m("https://fcmregistrations.googleapis.com/v1/projects/", str5, "/registrations/", str3, "/topicSubscriptions/")));
                if (S()) {
                    StringBuilder m = ayb.m("Topic ", str4, " for: ", str, " with url: ");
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
                            if (S()) {
                                Log.d("FirebaseMessaging", w50.j("Topic ", str4, " for: ", str, " succeeded."));
                                return;
                            }
                            return;
                        } else if (responseCode != 404 && responseCode != 403) {
                            if (responseCode >= 500) {
                                po6.o("INTERNAL_SERVER_ERROR");
                                return;
                            }
                            throw new IOException("Topic " + str4 + " failed with status: " + responseCode);
                        } else {
                            if (S()) {
                                Log.d("FirebaseMessaging", "Topic " + str4 + " failed: " + responseMessage);
                            }
                            po6.o(qz6.o("Topic ", str4, " failed: ", responseMessage));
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
            po6.o("Project ID or API Key is missing");
            return;
        }
        po6.o("FIS auth token or FIS ID is empty");
    }

    public final void W(rv9 rv9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(rv9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) rv9Var, (rv9) serializable);
    }

    public final void X() {
        ((TypedArray) this.c).recycle();
    }

    public final boolean Y(Object obj) {
        boolean remove;
        synchronized (((ArrayDeque) this.c)) {
            remove = ((ArrayDeque) this.c).remove(obj);
            if (remove) {
                ((ScheduledThreadPoolExecutor) this.d).execute(new yja(this, (byte) 23));
            }
        }
        return remove;
    }

    @Override
    public final void a(te8 te8Var) {
        long d;
        long j;
        ((ywd) this.c).getClass();
        String str = ghe.a;
        ywd ywdVar = (ywd) this.c;
        synchronized (ywdVar) {
            long j2 = ywdVar.c;
            if (j2 != -9223372036854775807L) {
                d = j2 + ywdVar.b;
            } else {
                d = ywdVar.d();
            }
            j = d;
        }
        long e2 = ((ywd) this.c).e();
        if (j != -9223372036854775807L && e2 != -9223372036854775807L) {
            cx4 cx4Var = (cx4) this.b;
            if (e2 != cx4Var.y) {
                bx4 a = cx4Var.a();
                a.x = e2;
                cx4 cx4Var2 = new cx4(a);
                this.b = cx4Var2;
                ((z5e) this.d).g(cx4Var2);
            }
            int a2 = te8Var.a();
            ((z5e) this.d).e(a2, te8Var);
            ((z5e) this.d).a(j, 1, a2, 0, null);
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z;
        yqf yqfVar = (yqf) this.b;
        String str = (String) this.c;
        cf6 cf6Var = (cf6) this.d;
        eth ethVar = (eth) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        if (yqfVar.G == 2) {
            z = true;
        } else {
            z = false;
        }
        g4h.j("Not connected to device", z);
        zif zifVar = (zif) ethVar.k();
        Parcel R = zifVar.R();
        R.writeString(str);
        hsf.c(R, cf6Var);
        zifVar.W(R, 13);
        synchronized (yqfVar.s) {
            if (yqfVar.p != null) {
                yqfVar.i(2477);
            }
            yqfVar.p = taskCompletionSource;
        }
    }

    @Override
    public final void b(ywd ywdVar, of4 of4Var, vae vaeVar) {
        this.c = ywdVar;
        vaeVar.a();
        vaeVar.b();
        z5e E0 = of4Var.E0(vaeVar.d, 5);
        this.d = E0;
        E0.g((cx4) this.b);
    }

    @Override
    public final int c(View view) {
        if ((view instanceof v1b) && (view.getLayoutParams() instanceof bp9)) {
            ((yya) this.b).h.getClass();
            int U = RecyclerView.U(view);
            if (U != -1) {
                return U;
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final int d(long j) {
        long[] jArr = (long[]) this.d;
        int b = ghe.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override
    public final void f() {
        qhe qheVar;
        boolean[] zArr = (boolean[]) this.b;
        if (!zArr[0] && (qheVar = (qhe) this.c) != null) {
            zArr[0] = true;
            qheVar.a(Boolean.TRUE);
        }
        an.i3(new h((x51) this.d, (byte) 1), 200L);
    }

    @Override
    public final boolean g() {
        return !((s1b) this.d).a;
    }

    @Override
    public final Object mo11get() {
        switch (this.a) {
            case 9:
                return new t63((Context) ((v9) this.b).a, (w9a) ((je9) this.c).mo11get(), (dd0) ((bbh) this.d).mo11get(), (byte) 18);
            case 10:
                return new nua((c23) ((zo4) this.b).b, (rvd) ((ie9) this.c).mo11get(), (lc3) ((ie9) this.d).mo11get());
            default:
                return new s9e(new Object(), new bbh((byte) 29), (ei3) ((jq2) this.b).mo11get(), (tc0) ((iv2) this.c).mo11get(), (ira) ((t5f) this.d).mo11get());
        }
    }

    @Override
    public final void h(ArrayList arrayList) {
        String str;
        if (!arrayList.isEmpty()) {
            str = ((vpa) arrayList.get(0)).c;
        } else {
            str = null;
        }
        if (str == null) {
            return;
        }
        Utilities.e.b(new l69(str, (rhe) this.b, (e) this.c, (qhe) this.d));
    }

    @Override
    public final Object i(int i) {
        if (i >= 0) {
            to9 adapter = ((yya) this.b).h.getAdapter();
            if (adapter instanceof p1b) {
                p1b p1bVar = (p1b) adapter;
                ArrayList arrayList = p1bVar.r;
                if (i < arrayList.size()) {
                    return arrayList.get(i);
                }
                int size = i - arrayList.size();
                fpb fpbVar = p1bVar.s;
                if (fpbVar != null && size < fpbVar.i.size()) {
                    return p1bVar.s.i.get(size);
                }
                return null;
            }
            h1b h1bVar = ((s1b) this.d).i1[0];
            ArrayList arrayList2 = h1bVar.a;
            int i2 = i - h1bVar.m;
            if (i2 >= 0 && i2 < arrayList2.size()) {
                return arrayList2.get(i2);
            }
            return null;
        }
        return null;
    }

    @Override
    public final void j0(Canvas canvas, View view, long j) {
        ((yya) this.b).h.drawChild(canvas, view, j);
    }

    @Override
    public final void k(ArrayList arrayList) {
        tle tleVar = (tle) this.d;
        if (tleVar.b == ((jrb) this.c)) {
            tleVar.g = arrayList;
        }
    }

    @Override
    public final int l() {
        return 0;
    }

    @Override
    public final void n(long j, long j2, boolean z) {
        ((ff1) this.b).h(j, j2, z);
    }

    @Override
    public final void onComplete(Task task) {
        String str = (String) this.c;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.d;
        x4b x4bVar = ((p7a) this.b).a;
        synchronized (x4bVar) {
            x4bVar.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    @Override
    public final void onError(rle rleVar, Exception exc) {
        utb utbVar = ((n39) this.d).R;
        if (utbVar != null) {
            utbVar.run();
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        urb urbVar = (urb) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        n39 n39Var = (n39) this.d;
        e30 e30Var = n39Var.L;
        if (e30Var != null && e30Var.g) {
            int i = n39Var.f;
            int i2 = n39Var.h;
            e30Var.d = true;
            e30Var.e = i;
            e30Var.f = i2;
            j35 j35Var = (j35) e30Var.c;
            if (j35Var != null) {
                j35Var.a(Integer.valueOf(i), Integer.valueOf(e30Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable != null) {
            n39Var.post(runnable);
            runnableArr[0] = null;
            Bitmap bitmap = n39Var.a;
            if (bitmap != null) {
                bitmap.recycle();
                if (urbVar.M0 == n39Var.a) {
                    urbVar.M0 = null;
                }
                n39Var.a = null;
                n39Var.invalidate();
                return;
            }
            return;
        }
        oje ojeVar = n39Var.n;
        if (ojeVar != null) {
            if (e30Var == null || !e30Var.g) {
                ojeVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new wi8(this, urbVar, (byte) 27)).start();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        n39 n39Var = (n39) this.d;
        rle rleVar = n39Var.e;
        if (rleVar == null) {
            return;
        }
        boolean c0 = rleVar.c0();
        m39 m39Var = n39Var.O;
        if (c0) {
            an.h3(m39Var);
        } else {
            an.r(m39Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((n39) this.d).h();
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        n39 n39Var = (n39) this.d;
        urb urbVar = (urb) this.b;
        if (urbVar != null) {
            trb V = n39Var.e.V(urbVar.d1);
            urbVar.d1 = V;
            oje ojeVar = n39Var.n;
            if (ojeVar != null) {
                ojeVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        n39Var.f = i4;
        int i5 = (int) (i2 * f);
        n39Var.h = i5;
        if (urbVar != null && (urbVar.k0 != i4 || urbVar.l0 != i5)) {
            urbVar.k0 = i4;
            urbVar.l0 = i5;
            urbVar.z();
        }
        n39Var.a();
        oje ojeVar2 = n39Var.n;
        if (ojeVar2 != null) {
            int i6 = n39Var.f;
            int i7 = n39Var.h;
            ojeVar2.d = i6;
            ojeVar2.e = i7;
            do4 do4Var = ojeVar2.b;
            if (do4Var != null) {
                do4Var.postRunnable(new ao4(do4Var, i6, i7, (byte) 0));
            }
        }
    }

    @Override
    public final void p() {
        tle tleVar = (tle) this.d;
        if (tleVar.b != ((jrb) this.c)) {
            return;
        }
        tleVar.i();
        tleVar.a.a();
    }

    @Override
    public final void s() {
        ((yya) this.b).h.K1();
        s1b s1bVar = (s1b) this.d;
        s1bVar.C();
        ea5 ea5Var = s1bVar.W1;
        if (ea5Var != null) {
            ea5Var.g();
        }
    }

    public final String t(int i, long j, long j2, String str) {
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

    public final String toString() {
        switch (this.a) {
            case 5:
                return (String) this.b;
            case 29:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                x5b x5bVar = (x5b) this.c;
                String str = "";
                while (true) {
                    x5bVar = (x5b) x5bVar.c;
                    if (x5bVar != null) {
                        Object obj = x5bVar.b;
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
        i4h.f(z);
        if (i < jArr.length) {
            z2 = true;
        }
        i4h.f(z2);
        return jArr[i];
    }

    @Override
    public final void v(float f, float f2, int i, int i2) {
        yya yyaVar = (yya) this.b;
        yyaVar.s.x1(i);
        s1b.K1(yyaVar, yyaVar.h.getWidth());
        yyaVar.h.e0();
        if (i2 >= 0) {
            f = f2;
        } else {
            i2 = 0;
        }
        yyaVar.s.g1(i2, Math.round(f) - yyaVar.h.getPaddingTop());
    }

    @Override
    public final boolean w(float f) {
        int i;
        int i2;
        yya yyaVar = (yya) this.b;
        s1b s1bVar = (s1b) this.d;
        if (yyaVar != s1bVar.b0[0] || !s1b.r0(yyaVar) || ((i = yyaVar.y) != 0 && !s1b.m0(i))) {
            return false;
        }
        if ((!s1bVar.d1 || !s1b.m0(yyaVar.y)) && !s1bVar.Z0 && !s1bVar.q0() && !s1bVar.t0() && !yyaVar.h.getFastScroll().n && f >= yyaVar.h.getPaddingTop() - s1b.e0(yyaVar.s.J)) {
            to9 adapter = yyaVar.h.getAdapter();
            if (adapter == null || ((i2 = adapter.b()) == 1 && adapter.d(0) == 2)) {
                i2 = 0;
            }
            if (i2 > 0 && !PhotoViewer.s0().W0()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final int x() {
        return an.M(18.0f);
    }

    @Override
    public final void z() {
        s1b s1bVar = (s1b) this.d;
        yya yyaVar = (yya) this.b;
        s1bVar.H1(yyaVar, true);
        int i = o0b.T;
        yyaVar.g();
        yyaVar.h.invalidate();
        ea5 ea5Var = s1bVar.W1;
        if (ea5Var != null) {
            ea5Var.g();
        }
    }

    @Override
    public final void j() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void onSeekFinished(nl nlVar) {
    }

    @Override
    public final void onSeekStarted(nl nlVar) {
    }

    public sh8(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public sh8(pga pgaVar, e8h e8hVar) {
        this.a = (byte) 26;
        this.c = e8hVar;
        g4h.h(pgaVar);
        this.b = pgaVar;
    }

    public sh8(coe coeVar, aoe aoeVar, x63 x63Var) {
        this.a = (byte) 22;
        coeVar.getClass();
        aoeVar.getClass();
        x63Var.getClass();
        this.b = coeVar;
        this.c = aoeVar;
        this.d = x63Var;
    }

    public sh8(String str, Boolean bool, yf1 yf1Var, String str2) {
        this.a = (byte) 15;
        this.b = str;
        this.c = str2;
        this.d = yf1Var;
    }

    public sh8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public sh8(View view) {
        this.a = (byte) 20;
        this.d = view;
        fje fjeVar = new fje(this, view);
        this.b = fjeVar;
        view.addOnLayoutChangeListener(fjeVar);
    }

    public sh8(String str, sv9[] sv9VarArr) {
        this.a = (byte) 5;
        System.currentTimeMillis();
        this.b = str;
        this.c = sv9VarArr;
        this.d = null;
    }

    public sh8(String str, byte b) {
        this.a = b;
        switch (b) {
            case 29:
                x5b x5bVar = new x5b((byte) 16, false);
                this.c = x5bVar;
                this.d = x5bVar;
                this.b = str;
                return;
            default:
                bx4 bx4Var = new bx4();
                bx4Var.r = vt7.n("video/mp2t");
                bx4Var.s = vt7.n(str);
                this.b = new cx4(bx4Var);
                return;
        }
    }

    public sh8(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.a = (byte) 12;
        this.c = new ArrayDeque();
        this.b = sharedPreferences;
        this.d = scheduledThreadPoolExecutor;
    }

    public sh8(Context context, TypedArray typedArray) {
        this.a = (byte) 14;
        this.b = context;
        this.c = typedArray;
    }

    public sh8(Context context, LocationManager locationManager) {
        this.a = (byte) 18;
        this.d = new Object();
        this.b = context;
        this.c = locationManager;
    }

    public sh8(yq4 yq4Var, FirebaseMessaging firebaseMessaging, hr4 hr4Var) {
        this.a = (byte) 16;
        this.b = hr4Var;
        this.c = yq4Var;
        this.d = firebaseMessaging;
    }

    @Override
    public final void onRenderedFirstFrame(nl nlVar) {
    }

    public sh8() {
        this.a = (byte) 8;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public sh8(View view, ipe ipeVar) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        this.a = (byte) 23;
        ke keVar = new ke(this, (byte) 21);
        this.b = view;
        this.c = ipeVar;
        view.addOnAttachStateChangeListener(keVar);
        if (!view.isAttachedToWindow() || (viewTreeObserver2 = (ViewTreeObserver) this.d) == (viewTreeObserver = view.getViewTreeObserver())) {
            return;
        }
        if (viewTreeObserver2 != null) {
            if (viewTreeObserver2.isAlive()) {
                ((ViewTreeObserver) this.d).removeOnPreDrawListener(ipeVar);
            }
            this.d = null;
        }
        this.d = viewTreeObserver;
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnPreDrawListener(ipeVar);
        }
    }

    public sh8(Object[] objArr, Object[] objArr2) {
        this.a = (byte) 13;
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
        this.c = y(objArr, iArr);
        this.d = y(objArr2, iArr);
    }

    public sh8(s1b s1bVar, yya yyaVar) {
        this.a = (byte) 11;
        this.d = s1bVar;
        this.c = new p42();
        this.b = yyaVar;
    }

    @Override
    public final void e(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
    }
}
