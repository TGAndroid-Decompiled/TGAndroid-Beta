package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLException;
import android.os.Bundle;
import android.util.SparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPDebugToSend;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.webrtc.EglBase;
import org.webrtc.EglBase14;
import org.webrtc.Logging;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
public final class hub implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public hub(VoIPService voIPService, TLRPC.TL_error tL_error, String str) {
        this.a = (byte) 26;
        this.b = voIPService;
        this.d = tL_error;
        this.c = str;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        int i;
        int i2;
        fn fnVar;
        String absolutePath;
        Object obj;
        String absolutePath2;
        fn fnVar2;
        boolean z;
        EGLContext eglCreateContext;
        int i3 = 2;
        vv1 vv1Var = null;
        EGLContext eGLContext = null;
        vv1Var = null;
        vv1Var = null;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                ((iub) this.b).q((String) this.c, (Bundle) this.d);
                return;
            case 1:
                dyb dybVar = (dyb) this.b;
                TLObject tLObject = (TLObject) this.c;
                dyb dybVar2 = (dyb) this.d;
                if (tLObject instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject;
                    dybVar.h0 = xf4.s(null, tL_wallPaper.document);
                    sv7.f(dybVar.F).a(dybVar, 145);
                    sv7.f(dybVar.F).a(dybVar, 146);
                    xf4.H(dybVar2.F).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    return;
                }
                dybVar.r();
                return;
            case 2:
                ((h1c) this.b).d0((TLRPC.TL_error) this.c, (TL_account.updateTheme) this.d);
                return;
            case 3:
                h1c h1cVar = (h1c) this.b;
                String str = (String) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                h1cVar.y = 0;
                String str2 = h1cVar.E;
                if (str2 != null && str2.equals(str)) {
                    if (tL_error != null && ("THEME_SLUG_INVALID".equals(tL_error.text) || "THEME_SLUG_OCCUPIED".equals(tL_error.text))) {
                        h1cVar.g0(eyb.j7, ii6.M0(2131745140, null));
                        return;
                    } else {
                        h1cVar.g0(eyb.q6, ii6.a0("SetUrlAvailable", null, 2131745142, str));
                        return;
                    }
                }
                return;
            case 4:
                dyb dybVar3 = (dyb) this.c;
                dybVar3.f = !dybVar3.b((File) this.d, dybVar3.c);
                bm.f3(new apb((f) this.b, dybVar3, (byte) 8));
                return;
            case 5:
                h3c h3cVar = (h3c) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList = h3cVar.d;
                if (tLObject2 instanceof TLRPC.TL_help_timezonesList) {
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_help_timezonesList) tLObject2).timezones);
                    SerializedData serializedData = new SerializedData(tLObject2.getObjectSize());
                    tLObject2.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    sv7.f(h3cVar.a).k(218, new Object[0]);
                }
                h3cVar.c = true;
                h3cVar.b = false;
                return;
            case 6:
                u3c u3cVar = (u3c) this.b;
                gw1 gw1Var = (gw1) this.c;
                bb7 bb7Var = u3cVar.H;
                int i4 = ((TLRPC.TodoItem) this.d).id;
                if (bb7Var != null && (message = bb7Var.k) != null && (message.media instanceof TLRPC.TL_messageMediaToDo)) {
                    bb7.B0(message);
                    ?? obj2 = new Object();
                    obj2.a = bb7Var;
                    obj2.b = -1;
                    obj2.c = -1;
                    obj2.g = true;
                    obj2.d = i4;
                    obj2.f();
                    vv1Var = obj2;
                }
                gw1Var.dc(bb7Var, vv1Var);
                u3cVar.b(false);
                return;
            case 7:
                l7c l7cVar = (l7c) this.b;
                ArrayList arrayList2 = l7cVar.h;
                arrayList2.clear();
                ArrayList arrayList3 = l7cVar.f;
                arrayList3.clear();
                arrayList2.addAll((ArrayList) this.c);
                arrayList3.addAll(((TLRPC.TL_messages_inactiveChats) this.d).chats);
                l7cVar.d.f();
                if (l7cVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    l7cVar.E = ofFloat;
                    ofFloat.addUpdateListener(new wjb(l7cVar, (byte) 8));
                    l7cVar.E.setDuration(100L);
                    l7cVar.E.start();
                } else {
                    l7cVar.F = 1.0f;
                }
                bm.r(l7cVar.J);
                if (l7cVar.G.getVisibility() == 0) {
                    l7cVar.G.animate().alpha(0.0f).setListener(new h7c(l7cVar, (byte) 2)).start();
                    return;
                }
                return;
            case 8:
                bac bacVar = (bac) this.b;
                bacVar.s.d((ArrayList) this.c, bacVar.a);
                ((Runnable) this.d).run();
                return;
            case 9:
                x9c x9cVar = (x9c) this.b;
                String str3 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                ArrayList arrayList4 = x9cVar.g0;
                if (str3.equals(x9cVar.e0)) {
                    int i5 = x9cVar.n0;
                    x9cVar.s0 = false;
                    x9cVar.o0 = false;
                    if (tLObject3 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject3;
                        for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                            i = ((e) x9cVar.w0).currentAccount;
                            bb7 bb7Var2 = new bb7(i, messages_messages.messages.get(i6), false, false);
                            bb7Var2.O5(str3, true);
                            arrayList4.add(bb7Var2);
                        }
                        x9cVar.N();
                        if (arrayList4.size() < messages_messages.count && !messages_messages.messages.isEmpty()) {
                            z2 = true;
                        }
                        x9cVar.p0 = z2;
                    } else {
                        x9cVar.p0 = false;
                    }
                    if (x9cVar.n0 == 0) {
                        x9cVar.q0.e(x9cVar.o0, true);
                    }
                    x9cVar.r0.b(i5);
                    return;
                }
                return;
            case 10:
                jfc jfcVar = (jfc) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                storyItem.detectedLng = "und";
                jfcVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
                jfcVar.K.remove((hfc) this.d);
                return;
            case 11:
                lgc lgcVar = (lgc) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                SparseArray sparseArray = lgcVar.f;
                ArrayList arrayList5 = lgcVar.e;
                ArrayList arrayList6 = lgcVar.n;
                SparseArray sparseArray2 = lgcVar.d;
                lgcVar.r = false;
                if (tL_error2 == null && (tLObject4 instanceof TLRPC.TL_messages_featuredStickers)) {
                    ArrayList<TLRPC.StickerSetCovered> arrayList7 = ((TLRPC.TL_messages_featuredStickers) tLObject4).sets;
                    if (arrayList7.size() < 40) {
                        lgcVar.s = true;
                    }
                    if (!arrayList7.isEmpty()) {
                        if (arrayList6.isEmpty()) {
                            int i7 = lgcVar.x;
                            lgcVar.x = i7 + 1;
                            sparseArray2.put(i7, -1);
                        }
                        arrayList6.addAll(arrayList7);
                        int size = arrayList5.size();
                        for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                            TLRPC.StickerSetCovered stickerSetCovered = arrayList7.get(i8);
                            if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                                arrayList5.add(stickerSetCovered);
                                sparseArray.put(lgcVar.x, stickerSetCovered);
                                int i9 = lgcVar.x;
                                lgcVar.x = i9 + 1;
                                int i10 = size + 1;
                                sparseArray2.put(i9, Integer.valueOf(size));
                                if (!stickerSetCovered.covers.isEmpty()) {
                                    i2 = (int) Math.ceil(stickerSetCovered.covers.size() / lgcVar.w);
                                    for (int i11 = 0; i11 < stickerSetCovered.covers.size(); i11++) {
                                        sparseArray2.put(lgcVar.x + i11, stickerSetCovered.covers.get(i11));
                                    }
                                } else {
                                    sparseArray2.put(lgcVar.x, stickerSetCovered.cover);
                                    i2 = 1;
                                }
                                int i12 = 0;
                                while (true) {
                                    int i13 = lgcVar.w * i2;
                                    int i14 = lgcVar.x;
                                    if (i12 < i13) {
                                        sparseArray.put(i14 + i12, stickerSetCovered);
                                        i12++;
                                    } else {
                                        lgcVar.x = i13 + i14;
                                        size = i10;
                                    }
                                }
                            }
                        }
                        lgcVar.f();
                        return;
                    }
                    return;
                }
                lgcVar.s = true;
                return;
            case 12:
                kmc kmcVar = (kmc) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                q4a q4aVar = kmcVar.f;
                if (kmcVar.n) {
                    kmcVar.h = null;
                    kmcVar.d = arrayList8;
                    kmcVar.e = arrayList9;
                    q4aVar.f(arrayList8, null);
                    if (kmcVar.n && !q4aVar.e()) {
                        kmcVar.w.f.e(false, true);
                    }
                    kmcVar.f();
                    return;
                }
                return;
            case 13:
                oe6 oe6Var = (oe6) this.b;
                nka nkaVar = (nka) this.c;
                try {
                    try {
                        nkaVar.n(((ky) this.d).apply(pye.a(oe6Var)));
                        return;
                    } catch (Throwable th) {
                        nkaVar.m(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    nkaVar.m(e);
                    return;
                } catch (CancellationException unused) {
                    nkaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    nkaVar.m(e);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    nkaVar.m(e);
                    return;
                }
            case 14:
                nka nkaVar2 = (nka) this.b;
                oo6 oo6Var = (oo6) this.c;
                nja njaVar = (nja) this.d;
                try {
                    if (!(nkaVar2.a instanceof i2)) {
                        oo6Var.run();
                        nkaVar2.l(njaVar);
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    nkaVar2.m(th2);
                    return;
                }
            case 15:
                int[] iArr = (int[]) this.b;
                Runnable runnable = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i15 = iArr[0] + 1;
                iArr[0] = i15;
                if (i15 == ((zmc[]) this.c).length) {
                    runnable.run();
                    return;
                }
                return;
            case 16:
                ((VideoAds) this.b).lambda$show$3((e41) this.c, (TLRPC.TL_sponsoredMessage) this.d);
                return;
            case 17:
                ((VideoAds) this.b).lambda$show$5((e41) this.c, (boolean[]) this.d);
                return;
            case 18:
                VideoFileRenderer.d((VideoFileRenderer) this.b, (VideoFrame.I420Buffer) this.c, (VideoFrame) this.d);
                return;
            case 19:
                ((VideoPlayerHolderBase) this.b).lambda$release$3((TLRPC.Document) this.c, (Runnable) this.d);
                return;
            case 20:
                is4 is4Var = (is4) this.c;
                String str4 = pmc.a;
                r94 r94Var = ((m94) ((hqc) ((sgc) this.b).c)).a;
                r94Var.S = is4Var;
                zc3 zc3Var = r94Var.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1017, new vc3(U, is4Var, (rc3) this.d, (byte) 19));
                return;
            case 21:
                final rk8 rk8Var = (rk8) this.b;
                Uri uri = (Uri) this.c;
                bb7 bb7Var3 = (bb7) this.d;
                rk8Var.getClass();
                if ("tg".equals(uri.getScheme())) {
                    int intValue = Utilities.z(uri.getQueryParameter("account")).intValue();
                    Object obj3 = xf4.H(intValue).H.get(Utilities.z(uri.getQueryParameter("rid")));
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    tL_document.access_hash = Utilities.A(uri.getQueryParameter("hash")).longValue();
                    tL_document.id = Utilities.A(uri.getQueryParameter("id")).longValue();
                    tL_document.size = Utilities.A(uri.getQueryParameter("size")).longValue();
                    tL_document.dc_id = Utilities.z(uri.getQueryParameter("dc")).intValue();
                    tL_document.mime_type = uri.getQueryParameter("mime");
                    tL_document.file_reference = Utilities.v(uri.getQueryParameter("reference"));
                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                    tL_documentAttributeFilename.file_name = uri.getQueryParameter("name");
                    tL_document.attributes.add(tL_documentAttributeFilename);
                    tL_document.attributes.add(new TLRPC.TL_documentAttributeVideo());
                    if (xf4.H(intValue).U(xf4.s(null, tL_document))) {
                        File A = xf4.A(4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(tL_document.dc_id);
                        sb.append("_");
                        absolutePath = new File(A, e37.p(sb, tL_document.id, ".temp")).getAbsolutePath();
                    } else {
                        xf4.H(intValue);
                        absolutePath = xf4.L(tL_document, null, false, true).getAbsolutePath();
                    }
                    fnVar = new fn(new File(absolutePath), true, tL_document.size, 1, tL_document, null, obj3, 0L, intValue, true);
                    rk8Var.b = fnVar;
                } else {
                    fnVar = new fn(new File(uri.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    rk8Var.b = fnVar;
                }
                rk8Var.c = fnVar.d[4];
                float f = rk8Var.h;
                if (f != 0.0f) {
                    rk8Var.e(bb7Var3, f, rk8Var.r);
                    rk8Var.h = 0.0f;
                }
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        rk8 rk8Var2 = rk8Var;
                        switch (b) {
                            case 0:
                                rk8Var2.a = true;
                                rk8Var2.e = null;
                                if (rk8Var2.b != null) {
                                    rk8Var2.s = true;
                                    PhotoViewer photoViewer = rk8Var2.N.a;
                                    Drawable[] drawableArr = PhotoViewer.f9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                rk8Var2.a = true;
                                rk8Var2.e = null;
                                if (rk8Var2.b != null) {
                                    rk8Var2.s = true;
                                    PhotoViewer photoViewer2 = rk8Var2.N.a;
                                    Drawable[] drawableArr2 = PhotoViewer.f9;
                                    if (photoViewer2.u3) {
                                        photoViewer2.l2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 22:
                final rk8 rk8Var2 = (rk8) this.b;
                upc upcVar = (upc) this.c;
                bb7 bb7Var4 = (bb7) this.d;
                rk8Var2.getClass();
                if (upcVar.b()) {
                    fnVar2 = new fn(new File(upcVar.d.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    rk8Var2.b = fnVar2;
                } else {
                    int i16 = glc.t0;
                    try {
                        i16 = Utilities.z(upcVar.d.getQueryParameter("account")).intValue();
                    } catch (Exception e4) {
                        cg4.g(e4, true);
                    }
                    int i17 = i16;
                    try {
                        obj = xf4.H(i17).H.get(Utilities.z(upcVar.d.getQueryParameter("rid")));
                    } catch (Exception e5) {
                        cg4.g(e5, true);
                        obj = null;
                    }
                    TLRPC.Document document = upcVar.g;
                    if (xf4.H(i17).U(xf4.s(null, document))) {
                        File A2 = xf4.A(4);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(document.dc_id);
                        sb2.append("_");
                        absolutePath2 = new File(A2, e37.p(sb2, document.id, ".temp")).getAbsolutePath();
                    } else {
                        xf4.H(i17);
                        absolutePath2 = xf4.L(document, null, false, true).getAbsolutePath();
                    }
                    fnVar2 = new fn(new File(absolutePath2), true, document.size, 1, document, null, obj, 0L, i17, true);
                    rk8Var2.b = fnVar2;
                }
                rk8Var2.c = fnVar2.d[4];
                float f2 = rk8Var2.h;
                if (f2 != 0.0f) {
                    rk8Var2.e(bb7Var4, f2, rk8Var2.r);
                    rk8Var2.h = 0.0f;
                }
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        rk8 rk8Var22 = rk8Var2;
                        switch (b) {
                            case 0:
                                rk8Var22.a = true;
                                rk8Var22.e = null;
                                if (rk8Var22.b != null) {
                                    rk8Var22.s = true;
                                    PhotoViewer photoViewer = rk8Var22.N.a;
                                    Drawable[] drawableArr = PhotoViewer.f9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                rk8Var22.a = true;
                                rk8Var22.e = null;
                                if (rk8Var22.b != null) {
                                    rk8Var22.s = true;
                                    PhotoViewer photoViewer2 = rk8Var22.N.a;
                                    Drawable[] drawableArr2 = PhotoViewer.f9;
                                    if (photoViewer2.u3) {
                                        photoViewer2.l2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 23:
                rtc rtcVar = (rtc) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TL_stories.TL_stories_getStoriesViews tL_stories_getStoriesViews = (TL_stories.TL_stories_getStoriesViews) this.d;
                toc tocVar = rtcVar.f;
                int i18 = rtcVar.b;
                rtc.g = System.currentTimeMillis();
                if (tLObject5 != null) {
                    TL_stories.TL_stories_storyViews tL_stories_storyViews = (TL_stories.TL_stories_storyViews) tLObject5;
                    mj7.s1(i18).k4(tL_stories_storyViews.users, false);
                    if (!rtcVar.d(tL_stories_getStoriesViews.id, tL_stories_storyViews)) {
                        rtcVar.d = 0;
                        rtcVar.e = false;
                        return;
                    }
                    sv7.f(i18).k(330, new Object[0]);
                }
                rtcVar.d = 0;
                if (rtcVar.e) {
                    bm.r(tocVar);
                    bm.g3(tocVar, 10000L);
                    return;
                }
                return;
            case 24:
                VoIPDebugToSend.c((VoIPDebugToSend) this.b, (File) this.c, (TL_phone.saveCallDebug) this.d);
                return;
            case 25:
                gxb gxbVar = (gxb) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                int[] iArr2 = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("VoIPEglBase.create context, shared: ");
                if (context != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb3.append(z);
                gxbVar.c(sb3.toString());
                if (context != null && !(context instanceof EglBase14.Context)) {
                    hi6.j("Only an EGL 1.4 context can be shared");
                    return;
                }
                if (context != null) {
                    eGLContext = ((EglBase14.Context) context).getRawContext();
                }
                ?? obj4 = new Object();
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                obj4.d = eGLSurface;
                obj4.e = eGLSurface;
                EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
                if (eglGetDisplay != EGL14.EGL_NO_DISPLAY) {
                    int[] iArr3 = new int[2];
                    if (EGL14.eglInitialize(eglGetDisplay, iArr3, 0, iArr3, 1)) {
                        obj4.c = eglGetDisplay;
                        EGLConfig[] eGLConfigArr = new EGLConfig[1];
                        int[] iArr4 = new int[1];
                        if (EGL14.eglChooseConfig(eglGetDisplay, iArr2, 0, eGLConfigArr, 0, 1, iArr4, 0)) {
                            if (iArr4[0] > 0) {
                                EGLConfig eGLConfig = eGLConfigArr[0];
                                if (eGLConfig != null) {
                                    obj4.b = eGLConfig;
                                    int i19 = 0;
                                    while (true) {
                                        if (i19 < iArr2.length - 1) {
                                            if (iArr2[i19] == 12352) {
                                                int i20 = iArr2[i19 + 1];
                                                if (i20 != 4) {
                                                    if (i20 == 64) {
                                                        i3 = 3;
                                                    }
                                                }
                                            } else {
                                                i19++;
                                            }
                                        }
                                    }
                                    i3 = 1;
                                    Logging.d("VoIPEglBase", "Using OpenGL ES version " + i3);
                                    EGLDisplay eGLDisplay = obj4.c;
                                    EGLConfig eGLConfig2 = obj4.b;
                                    if (eGLContext != null && eGLContext == EGL14.EGL_NO_CONTEXT) {
                                        lm4.j("Invalid sharedContext");
                                        return;
                                    }
                                    int[] iArr5 = {12440, i3, 12344};
                                    if (eGLContext == null) {
                                        eGLContext = EGL14.EGL_NO_CONTEXT;
                                    }
                                    synchronized (EglBase.lock) {
                                        eglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig2, eGLContext, iArr5, 0);
                                    }
                                    if (eglCreateContext != EGL14.EGL_NO_CONTEXT) {
                                        obj4.a = eglCreateContext;
                                        gxbVar.r = obj4;
                                        return;
                                    }
                                    throw new GLException(EGL14.eglGetError(), "Failed to create EGL context: 0x" + Integer.toHexString(EGL14.eglGetError()));
                                }
                                lm4.j("eglChooseConfig returned null");
                                return;
                            }
                            lm4.j("Unable to find any matching EGL config");
                            return;
                        }
                        throw new GLException(EGL14.eglGetError(), "eglChooseConfig failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
                    }
                    throw new GLException(EGL14.eglGetError(), "Unable to initialize EGL14: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                throw new GLException(EGL14.eglGetError(), "Unable to get EGL14 display: 0x" + Integer.toHexString(EGL14.eglGetError()));
            case 26:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$56((TLRPC.TL_error) this.d, (String) this.c);
                return;
            case 27:
                ((VoIPService) this.b).lambda$onBroadcastStateChanged$17((ze2) this.c, (NativeInstance) this.d);
                return;
            case 28:
                ((xzc) this.b).run();
                ((t06) this.c).N((t06) this.d);
                return;
            default:
                umc umcVar = (umc) this.b;
                yr7[] yr7VarArr = (yr7[]) this.c;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) this.d;
                if (umcVar == null) {
                    yr7 yr7Var = yr7VarArr[0];
                    if (yr7Var != null) {
                        yr7Var.dismiss();
                    }
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(gw1.da(wallettransactionpeeruser.user_id));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public hub(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
