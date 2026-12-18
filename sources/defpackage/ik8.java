package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.s;
import org.telegram.ui.v;
public final class ik8 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ik8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        long j;
        int i;
        int i2;
        ptb ptbVar;
        jub jubVar;
        ot1 ot1Var;
        lu4 lu4Var;
        lu4 lu4Var2;
        int i3 = 0;
        switch (this.a) {
            case 0:
                xl8 xl8Var = (xl8) this.b;
                pr5 pr5Var = (pr5) this.c;
                xl8Var.removeView(pr5Var);
                if (xl8Var.H1 == pr5Var) {
                    xl8Var.H1 = null;
                    return;
                }
                return;
            case 1:
                xl8 xl8Var2 = (xl8) this.b;
                qtb D = qtb.D((Activity) this.c, xl8Var2.g2);
                u40 u40Var = xl8Var2.q2;
                if (u40Var != null && (jubVar = (jub) u40Var.c) != null) {
                    j = jubVar.currentPosition;
                } else {
                    j = 0;
                }
                File f = xl8Var2.s1.f();
                TL_stories.StoryItem storyItem = xl8Var2.s1.a;
                aqb aqbVar = new aqb();
                aqbVar.n = true;
                aqbVar.t = storyItem.media;
                int i4 = aqbVar.a;
                aqbVar.q = ep7.s1(i4).y1(storyItem.dialogId);
                aqbVar.r = storyItem.id;
                aqbVar.s = storyItem.caption;
                aqbVar.L = f;
                aqbVar.M = false;
                aqbVar.k0 = 720;
                aqbVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                    aqbVar.K = false;
                    if (f != null) {
                        aqbVar.h(f.getAbsolutePath());
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    aqbVar.K = true;
                    TLRPC.Document document = messageMedia.document;
                    if (document != null && document.attributes != null) {
                        int i5 = 0;
                        while (true) {
                            if (i5 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i5);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    aqbVar.k0 = documentAttribute.w;
                                    aqbVar.l0 = documentAttribute.h;
                                    aqbVar.i = documentAttribute.duration;
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                    TLRPC.Document document2 = storyItem.media.document;
                    if (document2 != null) {
                        String str = storyItem.firstFramePath;
                        if (str != null) {
                            aqbVar.N = str;
                        } else if (document2.thumbs != null) {
                            for (int i6 = 0; i6 < storyItem.media.document.thumbs.size(); i6++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i6);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    aqbVar.O = py5.B(null, photoSize.bytes);
                                } else {
                                    kj4.H(i4);
                                    File L = kj4.L(photoSize, null, true, true);
                                    if (L != null && L.exists()) {
                                        aqbVar.N = L.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                aqbVar.z();
                aqbVar.e(storyItem);
                ktb d = mtb.d(xl8Var2.n0);
                RectF rectF = D.L;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i7 = D.c;
                if (!D.d) {
                    if (ep7.s1(i7).x2()) {
                        i5.b(i7);
                    } else {
                        D.y0 = false;
                        D.e = false;
                        D.G2 = false;
                        if (windowManager != null && (ptbVar = D.n) != null && ptbVar.getParent() == null) {
                            cm.v3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.O1 = aqbVar;
                        wrb.a(i7, aqbVar);
                        aqb aqbVar2 = D.O1;
                        if (aqbVar2 != null && aqbVar2.K) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        D.S1 = i;
                        D.w0.g = false;
                        if (d != null) {
                            D.J = d;
                            D.N = d.a;
                            rectF.set(d.c);
                            D.K = d.b;
                            D.J.e();
                        } else {
                            D.N = false;
                            Point point = cm.q;
                            rectF.set(0.0f, cm.M(100.0f), point.x, cm.M(100.0f) + point.y);
                            D.K = cm.M(8.0f);
                        }
                        D.r.c();
                        etb etbVar = D.l0;
                        boolean z = D.N;
                        if (!z && z) {
                            i2 = -14737633;
                        } else {
                            i2 = 0;
                        }
                        etbVar.setBackgroundColor(i2);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.O = 0.0f;
                        cm.h2(D.b);
                        aqb aqbVar3 = D.O1;
                        if (aqbVar3 != null) {
                            D.g1.setText(aqbVar3.C0);
                        }
                        D.K(new zrb(D, (byte) 19), j);
                        D.f1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.z0 = 0L;
                        D.A0 = "";
                    }
                }
                D.U = new dk8(xl8Var2, (byte) 12);
                D.V = new yc5(xl8Var2, D, (byte) 1);
                return;
            case 2:
                ((bub) ((sl8) this.b).x.u1).h(new m09(((kub) this.c).f, 14, false));
                return;
            case 3:
                ((ep8) this.b).s((Bitmap) this.c);
                return;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                bp5.U0(photoViewer.I, photoViewer.o4, (y93) this.c, null);
                return;
            case 5:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                dr8 dr8Var = (dr8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.i9;
                if (dr8Var.getWindow() != null) {
                    dr8Var.q0(true);
                    zw1 zw1Var = photoViewer2.n4;
                    if (zw1Var != null && (ot1Var = zw1Var.d0) != null) {
                        ot1Var.P0(false);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                Drawable[] drawableArr3 = PhotoViewer.i9;
                ((rnc) this.b).a((Bitmap) this.c);
                return;
            case 7:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                rr8 rr8Var = (rr8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.i9;
                rr8Var.e.h();
                rr8Var.c.postRunnable(new us6((byte) 1));
                photoViewer3.i0.removeView(photoViewer3.R1);
                return;
            case 8:
                gn gnVar = (gn) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.i9;
                ArrayList arrayList = gnVar.h;
                dn dnVar = gnVar.n;
                if (dnVar != null) {
                    arrayList.add(dnVar);
                }
                dn dnVar2 = gnVar.r;
                if (dnVar2 != null) {
                    arrayList.add(dnVar2);
                }
                dn dnVar3 = gnVar.s;
                if (dnVar3 != null) {
                    arrayList.add(dnVar3);
                }
                gnVar.n = new dn(bitmap);
                gnVar.r = null;
                gnVar.s = null;
                gnVar.t();
                return;
            case 9:
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = ((fr8) this.b).c;
                ImageView imageView = photoViewer4.A3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                ks8 ks8Var = photoViewer4.I2;
                if (ks8Var != null) {
                    ks8Var.setOutlineProvider(null);
                    return;
                }
                return;
            case 10:
                mr8 mr8Var = (mr8) this.b;
                b0d b0dVar = (b0d) this.c;
                if (b0dVar.U() > 0 && b0dVar.S() >= b0dVar.U() - 590) {
                    mr8Var.a.i0.invalidate();
                    return;
                }
                return;
            case 11:
                s sVar = (s) this.b;
                rr8 rr8Var2 = (rr8) this.c;
                rr8Var2.e.h();
                rr8Var2.c.postRunnable(new us6((byte) 1));
                try {
                    sVar.b.i0.removeView(rr8Var2);
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 12:
                ((v) this.b).r.u7.d();
                ((AnimatorSet) this.c).start();
                return;
            case 13:
                qs8 qs8Var = (qs8) this.c;
                ((v) this.b).r.u4 = false;
                if (!qs8Var.s) {
                    qs8Var.a.u0(false, true);
                    return;
                }
                return;
            case 14:
                Runnable runnable = (Runnable) this.c;
                if (((gr8) this.b).b.r4 == runnable) {
                    runnable.run();
                    return;
                }
                return;
            case 15:
                au8 au8Var = (au8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (au8Var.a == surfaceTexture && au8Var.getSurfaceTexture() == null) {
                    au8Var.setSurfaceTexture(surfaceTexture);
                    return;
                }
                return;
            case 16:
                ((x0d) this.b).b((b1d) this.c);
                return;
            case 17:
                cm.g((String) this.c);
                ((xx8) this.b).b(true);
                return;
            case 18:
                cm.g(ug7.h0(((TLRPC.PollAnswer) this.c).text, false));
                ((xx8) this.b).b(true);
                return;
            case 19:
                xx8 xx8Var = (xx8) this.b;
                byte[] bArr = (byte[]) this.c;
                noa B = noa.B(xx8Var.L.K1);
                ug7 ug7Var = xx8Var.L;
                if (ug7Var != null && (ug7.n1(ug7Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    long B0 = ug7.B0(ug7Var.k);
                    int f1 = ug7Var.f1();
                    TLRPC.TL_messages_deletePollAnswer tL_messages_deletePollAnswer = new TLRPC.TL_messages_deletePollAnswer();
                    tL_messages_deletePollAnswer.peer = B.getMessagesController().j1(B0);
                    tL_messages_deletePollAnswer.msg_id = f1;
                    tL_messages_deletePollAnswer.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    iu3 iu3Var = Utilities.d;
                    Objects.requireNonNull(iu3Var);
                    connectionsManager.sendRequestTyped(tL_messages_deletePollAnswer, new zh2(iu3Var, (byte) 0), new zx8(B, (byte) 22));
                }
                xx8Var.b(true);
                return;
            case 20:
                kf8 kf8Var = (kf8) this.b;
                le2 le2Var = (le2) this.c;
                kf8Var.getClass();
                le2Var.run();
                ((HashMap) kf8Var.b).remove(le2Var);
                return;
            case 21:
                az8 az8Var = (az8) this.b;
                TLObject tLObject = (TLObject) this.c;
                az8Var.Q = false;
                if (tLObject instanceof TLRPC.SearchPostsFlood) {
                    TLRPC.SearchPostsFlood searchPostsFlood = (TLRPC.SearchPostsFlood) tLObject;
                    az8Var.d = searchPostsFlood;
                    if (searchPostsFlood.query_is_free) {
                        az8Var.a(false);
                        return;
                    }
                    az8Var.d();
                    az8Var.c.k3.O(true);
                    return;
                }
                return;
            case 22:
                ((yvc) this.b).a((Bitmap) this.c);
                return;
            case 23:
                ((f29) this.b).k((aqb) this.c);
                return;
            case 24:
                aqb aqbVar4 = (aqb) this.c;
                f29 f29Var = (f29) ((e29) this.b).d;
                Bitmap bitmap2 = f29Var.a;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                    if (aqbVar4.M0 == f29Var.a) {
                        aqbVar4.M0 = null;
                    }
                    f29Var.a = null;
                    f29Var.invalidate();
                    return;
                }
                return;
            case 25:
                p29 p29Var = (p29) this.b;
                n29 n29Var = (n29) this.c;
                synchronized (p29Var.a) {
                    if (!p29Var.f) {
                        ArrayList arrayList2 = (ArrayList) p29Var.d.get(n29Var);
                        if (arrayList2 != null) {
                            int size = arrayList2.size();
                            int i8 = 0;
                            while (i8 < size) {
                                Object obj = arrayList2.get(i8);
                                i8++;
                                if (((o29) obj).a != null) {
                                    l29 l29Var = (l29) p29Var.c.get(n29Var);
                                    if (l29Var != null) {
                                        lu4Var2 = l29Var.a;
                                    } else if (!p29Var.a()) {
                                        lu4Var2 = new lu4((Object) null, p29Var.n, (byte) 21);
                                    } else {
                                        try {
                                            fe6 c = p29Var.h.a.c(n29Var.a, n29Var.b);
                                            c.b();
                                            lu4Var = new lu4(c, (Object) null, (byte) 21);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e2) {
                                            try {
                                                pj4.g(e2, true);
                                            } catch (LinkageError | RuntimeException unused) {
                                            }
                                            lu4Var = new lu4((Object) null, e2, (byte) 21);
                                        }
                                        lu4Var2 = lu4Var;
                                    }
                                    synchronized (p29Var.a) {
                                        if (!p29Var.f) {
                                            if (l29Var == null && ((Throwable) lu4Var2.c) == null) {
                                                p29Var.c(n29Var, lu4Var2);
                                            }
                                            ArrayList arrayList3 = (ArrayList) p29Var.d.remove(n29Var);
                                            if (arrayList3 != null) {
                                                int size2 = arrayList3.size();
                                                while (i3 < size2) {
                                                    Object obj2 = arrayList3.get(i3);
                                                    i3++;
                                                    o29 o29Var = (o29) obj2;
                                                    try {
                                                        m29 m29Var = o29Var.a;
                                                        o29Var.a = null;
                                                        if (m29Var != null) {
                                                            m29Var.g(lu4Var2);
                                                        }
                                                    } catch (LinkageError | RuntimeException e3) {
                                                        try {
                                                            pj4.g(e3, true);
                                                        } catch (LinkageError | RuntimeException unused2) {
                                                        }
                                                    }
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                }
                            }
                        }
                        p29Var.d.remove(n29Var);
                        return;
                    }
                    return;
                }
            case 26:
                ((PrivacyControlActivity) this.b).Q0((TLObject) this.c);
                return;
            case 27:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                privacyControlActivity.getClass();
                zArr[0] = true;
                if (zArr[1]) {
                    privacyControlActivity.J0();
                    return;
                }
                return;
            case 28:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.d = (TL_account.Password) this.c;
                privacySettingsActivity.J0();
                return;
            default:
                PrivacySettingsActivity privacySettingsActivity2 = (PrivacySettingsActivity) this.b;
                boolean z2 = !privacySettingsActivity2.Z;
                privacySettingsActivity2.Z = z2;
                ((f3c) this.c).setChecked(z2);
                return;
        }
    }
}
