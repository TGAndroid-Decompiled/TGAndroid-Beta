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
import org.telegram.tlgen.TLMethod_messages_deletePollAnswer;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.s;
import org.telegram.ui.v;
public final class vk8 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public vk8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        long j;
        int i;
        int i2;
        tub tubVar;
        mvb mvbVar;
        ju1 ju1Var;
        at4 at4Var;
        at4 at4Var2;
        int i3 = 0;
        switch (this.a) {
            case 0:
                jm8 jm8Var = (jm8) this.b;
                ss5 ss5Var = (ss5) this.c;
                jm8Var.removeView(ss5Var);
                if (jm8Var.H1 == ss5Var) {
                    jm8Var.H1 = null;
                    return;
                }
                return;
            case 1:
                jm8 jm8Var2 = (jm8) this.b;
                uub D = uub.D((Activity) this.c, jm8Var2.g2);
                u50 u50Var = jm8Var2.q2;
                if (u50Var != null && (mvbVar = (mvb) u50Var.c) != null) {
                    j = mvbVar.currentPosition;
                } else {
                    j = 0;
                }
                File f = jm8Var2.s1.f();
                TL_stories.StoryItem storyItem = jm8Var2.s1.a;
                crb crbVar = new crb();
                crbVar.n = true;
                crbVar.t = storyItem.media;
                int i4 = crbVar.a;
                crbVar.q = cq7.w1(i4).C1(storyItem.dialogId);
                crbVar.r = storyItem.id;
                crbVar.s = storyItem.caption;
                crbVar.L = f;
                crbVar.M = false;
                crbVar.k0 = 720;
                crbVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                    crbVar.K = false;
                    if (f != null) {
                        crbVar.h(f.getAbsolutePath());
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    crbVar.K = true;
                    TLRPC.Document document = messageMedia.document;
                    if (document != null && document.attributes != null) {
                        int i5 = 0;
                        while (true) {
                            if (i5 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i5);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    crbVar.k0 = documentAttribute.w;
                                    crbVar.l0 = documentAttribute.h;
                                    crbVar.i = documentAttribute.duration;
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
                            crbVar.N = str;
                        } else if (document2.thumbs != null) {
                            for (int i6 = 0; i6 < storyItem.media.document.thumbs.size(); i6++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i6);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    crbVar.O = sz5.B(null, photoSize.bytes);
                                } else {
                                    mk4.I(i4);
                                    File M = mk4.M(photoSize, null, true, true);
                                    if (M != null && M.exists()) {
                                        crbVar.N = M.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                crbVar.z();
                crbVar.e(storyItem);
                nub d = pub.d(jm8Var2.n0);
                RectF rectF = D.L;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i7 = D.c;
                if (!D.d) {
                    if (cq7.w1(i7).B2()) {
                        i5.b(i7);
                    } else {
                        D.y0 = false;
                        D.e = false;
                        D.G2 = false;
                        if (windowManager != null && (tubVar = D.n) != null && tubVar.getParent() == null) {
                            cn.w3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.O1 = crbVar;
                        atb.a(i7, crbVar);
                        crb crbVar2 = D.O1;
                        if (crbVar2 != null && crbVar2.K) {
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
                            Point point = cn.q;
                            rectF.set(0.0f, cn.M(100.0f), point.x, cn.M(100.0f) + point.y);
                            D.K = cn.M(8.0f);
                        }
                        D.r.c();
                        hub hubVar = D.l0;
                        boolean z = D.N;
                        if (!z && z) {
                            i2 = -14737633;
                        } else {
                            i2 = 0;
                        }
                        hubVar.setBackgroundColor(i2);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.O = 0.0f;
                        cn.i2(D.b);
                        crb crbVar3 = D.O1;
                        if (crbVar3 != null) {
                            D.g1.setText(crbVar3.C0);
                        }
                        D.K(new dtb(D, (byte) 20), j);
                        D.f1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.z0 = 0L;
                        D.A0 = "";
                    }
                }
                D.U = new qk8(jm8Var2, (byte) 12);
                D.V = new de5(jm8Var2, D, (byte) 1);
                return;
            case 2:
                ((evb) ((em8) this.b).x.u1).h(new a19(((nvb) this.c).f, 14, false));
                return;
            case 3:
                ((sp8) this.b).s((Bitmap) this.c);
                return;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                eq5.V0(photoViewer.I, photoViewer.o4, (ab3) this.c, null);
                return;
            case 5:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                rr8 rr8Var = (rr8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.i9;
                if (rr8Var.getWindow() != null) {
                    rr8Var.r0(true);
                    wx1 wx1Var = photoViewer2.n4;
                    if (wx1Var != null && (ju1Var = wx1Var.e0) != null) {
                        ju1Var.Q0(false);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                Drawable[] drawableArr3 = PhotoViewer.i9;
                ((ooc) this.b).a((Bitmap) this.c);
                return;
            case 7:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                es8 es8Var = (es8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.i9;
                es8Var.e.h();
                es8Var.c.postRunnable(new sy6((byte) 0));
                photoViewer3.i0.removeView(photoViewer3.R1);
                return;
            case 8:
                ho hoVar = (ho) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.i9;
                ArrayList arrayList = hoVar.h;
                eo eoVar = hoVar.n;
                if (eoVar != null) {
                    arrayList.add(eoVar);
                }
                eo eoVar2 = hoVar.r;
                if (eoVar2 != null) {
                    arrayList.add(eoVar2);
                }
                eo eoVar3 = hoVar.s;
                if (eoVar3 != null) {
                    arrayList.add(eoVar3);
                }
                hoVar.n = new eo(bitmap);
                hoVar.r = null;
                hoVar.s = null;
                hoVar.t();
                return;
            case 9:
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = ((tr8) this.b).c;
                ImageView imageView = photoViewer4.A3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                xs8 xs8Var = photoViewer4.I2;
                if (xs8Var != null) {
                    xs8Var.setOutlineProvider(null);
                    return;
                }
                return;
            case 10:
                as8 as8Var = (as8) this.b;
                a1d a1dVar = (a1d) this.c;
                if (a1dVar.U() > 0 && a1dVar.S() >= a1dVar.U() - 590) {
                    as8Var.a.i0.invalidate();
                    return;
                }
                return;
            case 11:
                s sVar = (s) this.b;
                es8 es8Var2 = (es8) this.c;
                es8Var2.e.h();
                es8Var2.c.postRunnable(new sy6((byte) 0));
                try {
                    sVar.b.i0.removeView(es8Var2);
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 12:
                ((v) this.b).r.u7.d();
                ((AnimatorSet) this.c).start();
                return;
            case 13:
                dt8 dt8Var = (dt8) this.c;
                ((v) this.b).r.u4 = false;
                if (!dt8Var.s) {
                    dt8Var.a.u0(false, true);
                    return;
                }
                return;
            case 14:
                Runnable runnable = (Runnable) this.c;
                if (((ur8) this.b).b.r4 == runnable) {
                    runnable.run();
                    return;
                }
                return;
            case 15:
                mu8 mu8Var = (mu8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (mu8Var.a == surfaceTexture && mu8Var.getSurfaceTexture() == null) {
                    mu8Var.setSurfaceTexture(surfaceTexture);
                    return;
                }
                return;
            case 16:
                ((w1d) this.b).b((a2d) this.c);
                return;
            case 17:
                cn.g((String) this.c);
                ((ky8) this.b).b(true);
                return;
            case 18:
                cn.g(qh7.i0(((TLRPC.PollAnswer) this.c).text, false));
                ((ky8) this.b).b(true);
                return;
            case 19:
                ky8 ky8Var = (ky8) this.b;
                byte[] bArr = (byte[]) this.c;
                epa B = epa.B(ky8Var.L.K1);
                qh7 qh7Var = ky8Var.L;
                if (qh7Var != null && (qh7.q1(qh7Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    long E0 = qh7.E0(qh7Var.k);
                    int i1 = qh7Var.i1();
                    TLMethod_messages_deletePollAnswer tLMethod_messages_deletePollAnswer = new TLMethod_messages_deletePollAnswer();
                    tLMethod_messages_deletePollAnswer.peer = B.getMessagesController().n1(E0);
                    tLMethod_messages_deletePollAnswer.msg_id = i1;
                    tLMethod_messages_deletePollAnswer.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    nv3 nv3Var = Utilities.d;
                    Objects.requireNonNull(nv3Var);
                    connectionsManager.sendRequestTyped(tLMethod_messages_deletePollAnswer, new bj2(nv3Var, (byte) 0), new my8(B, (byte) 22));
                }
                ky8Var.b(true);
                return;
            case 20:
                ap8 ap8Var = (ap8) this.b;
                lf2 lf2Var = (lf2) this.c;
                ap8Var.getClass();
                lf2Var.run();
                ((HashMap) ap8Var.b).remove(lf2Var);
                return;
            case 21:
                oz8 oz8Var = (oz8) this.b;
                TLObject tLObject = (TLObject) this.c;
                oz8Var.Q = false;
                if (tLObject instanceof TLRPC.SearchPostsFlood) {
                    TLRPC.SearchPostsFlood searchPostsFlood = (TLRPC.SearchPostsFlood) tLObject;
                    oz8Var.d = searchPostsFlood;
                    if (searchPostsFlood.query_is_free) {
                        oz8Var.a(false);
                        return;
                    }
                    oz8Var.d();
                    oz8Var.c.j3.O(true);
                    return;
                }
                return;
            case 22:
                ((cxc) this.b).a((Bitmap) this.c);
                return;
            case 23:
                ((s29) this.b).k((crb) this.c);
                return;
            case 24:
                crb crbVar4 = (crb) this.c;
                s29 s29Var = (s29) ((xg8) this.b).d;
                Bitmap bitmap2 = s29Var.a;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                    if (crbVar4.M0 == s29Var.a) {
                        crbVar4.M0 = null;
                    }
                    s29Var.a = null;
                    s29Var.invalidate();
                    return;
                }
                return;
            case 25:
                c39 c39Var = (c39) this.b;
                a39 a39Var = (a39) this.c;
                synchronized (c39Var.a) {
                    if (!c39Var.f) {
                        ArrayList arrayList2 = (ArrayList) c39Var.d.get(a39Var);
                        if (arrayList2 != null) {
                            int size = arrayList2.size();
                            int i8 = 0;
                            while (i8 < size) {
                                Object obj = arrayList2.get(i8);
                                i8++;
                                if (((b39) obj).a != null) {
                                    y29 y29Var = (y29) c39Var.c.get(a39Var);
                                    if (y29Var != null) {
                                        at4Var2 = y29Var.a;
                                    } else if (!c39Var.a()) {
                                        at4Var2 = new at4(null, c39Var.n, (byte) 21);
                                    } else {
                                        try {
                                            lf6 d2 = c39Var.h.a.d(a39Var.a, a39Var.b);
                                            d2.b();
                                            at4Var = new at4(d2, null, (byte) 21);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e2) {
                                            try {
                                                rk4.g(e2, true);
                                            } catch (LinkageError | RuntimeException unused) {
                                            }
                                            at4Var = new at4(null, e2, (byte) 21);
                                        }
                                        at4Var2 = at4Var;
                                    }
                                    synchronized (c39Var.a) {
                                        if (!c39Var.f) {
                                            if (y29Var == null && ((Throwable) at4Var2.c) == null) {
                                                c39Var.d(a39Var, at4Var2);
                                            }
                                            ArrayList arrayList3 = (ArrayList) c39Var.d.remove(a39Var);
                                            if (arrayList3 != null) {
                                                int size2 = arrayList3.size();
                                                while (i3 < size2) {
                                                    Object obj2 = arrayList3.get(i3);
                                                    i3++;
                                                    b39 b39Var = (b39) obj2;
                                                    try {
                                                        z29 z29Var = b39Var.a;
                                                        b39Var.a = null;
                                                        if (z29Var != null) {
                                                            z29Var.g(at4Var2);
                                                        }
                                                    } catch (LinkageError | RuntimeException e3) {
                                                        try {
                                                            rk4.g(e3, true);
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
                        c39Var.d.remove(a39Var);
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
                ((a4c) this.c).setChecked(z2);
                return;
        }
    }
}
