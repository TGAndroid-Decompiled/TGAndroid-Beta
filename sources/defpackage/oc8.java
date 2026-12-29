package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.ImageView;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.m;
import org.telegram.ui.p;
import org.telegram.ui.s;
public final class oc8 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public oc8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        String G;
        boolean z;
        boolean z2;
        bxb O0;
        int i;
        int i2;
        String M0;
        String a0;
        o41 Q;
        String str;
        gd8 gd8Var;
        gd8 gd8Var2;
        long j;
        int i3;
        int i4;
        qlb qlbVar;
        kmb kmbVar;
        ts1 ts1Var;
        String str2 = "";
        int i5 = 0;
        switch (this.a) {
            case 0:
                m mVar = (m) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                mVar.V0(true, false);
                if (tL_error == null) {
                    if (mVar.getParentActivity() != null) {
                        ic8 ic8Var = mVar.h0;
                        if (ic8Var != null) {
                            nm.r(ic8Var);
                            mVar.h0 = null;
                        }
                        mVar.q0();
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("CODE_INVALID")) {
                    cy3 cy3Var = mVar.W;
                    try {
                        cy3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    nm.F3(2.5f, cy3Var, null);
                    cy3 cy3Var2 = mVar.W;
                    cy3Var2.a.setText("");
                    cy3Var2.setWillNotDraw(true);
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.A(tL_error.text).intValue();
                    if (intValue < 60) {
                        G = fj6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = fj6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    mVar.T0(fj6.M0(2131689472, null), fj6.a0("FloodWaitTime", null, 2131750604, G));
                    return;
                } else {
                    mVar.T0(fj6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 1:
                ((m) this.b).D0((gjd) this.c);
                return;
            case 2:
                m mVar2 = (m) this.b;
                TLRPC.Message[] messageArr = (TLRPC.Message[]) this.c;
                Context parentActivity = mVar2.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.N1;
                }
                if (parentActivity != null) {
                    mVar2.e1 = true;
                    mVar2.j1 = 1;
                    c7c c7cVar = mVar2.f1;
                    boolean z3 = c7cVar instanceof q7c;
                    if (z3 && (((q7c) c7cVar).purpose instanceof jbc)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z3 && (((q7c) c7cVar).purpose instanceof kbc)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z3 && (gd8Var2 = mVar2.d1) != null) {
                        gd8Var2.d(1);
                    }
                    mVar2.q0();
                    if (z3 && (gd8Var = mVar2.d1) != null) {
                        gd8Var.d(mVar2.j1);
                    }
                    long n0 = mVar2.n0();
                    int i6 = (n0 > 0L ? 1 : (n0 == 0L ? 0 : -1));
                    if (i6 > 0) {
                        str2 = faf.l(mVar2.getMessagesController().b2(Long.valueOf(n0)));
                    } else if (i6 < 0 && (O0 = mVar2.getMessagesController().O0(Long.valueOf(-n0))) != null) {
                        str2 = O0.title;
                    }
                    long m0 = mVar2.m0();
                    if (z3) {
                        if (!z && !z2) {
                            i = 2131624238;
                        } else {
                            i = 2131624237;
                        }
                    } else {
                        i = 2131624135;
                    }
                    int i7 = i;
                    if (!z3) {
                        M0 = null;
                    } else {
                        if (z2) {
                            i2 = 2131744512;
                        } else if (z) {
                            i2 = 2131744520;
                        } else {
                            i2 = 2131744579;
                        }
                        M0 = fj6.M0(i2, null);
                    }
                    if (z3) {
                        if (z2) {
                            a0 = fj6.H(',', "StarsGiveawaySentPopupInfo", (int) m0);
                        } else {
                            if (z) {
                                str = "StarsGiftSentPopupInfo";
                            } else {
                                str = "StarsAcquiredInfo";
                            }
                            a0 = fj6.K(str, (int) m0, ',', str2);
                        }
                    } else {
                        a0 = fj6.a0(null, null, 2131746933, mVar2.V0[0], mVar2.u0);
                    }
                    SpannableStringBuilder X2 = nm.X2(a0);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        v41 b0 = v41.b0(T);
                        if (i6 != 0 && M0 != null && !z2) {
                            Q = b0.L(i7, M0, X2, fj6.M0(2131742963, null), new ni6((byte) 3, n0));
                        } else {
                            String str3 = M0;
                            if (str3 != null) {
                                Q = b0.I(i7, str3, X2);
                            } else {
                                Q = b0.Q(i7, 36, X2);
                            }
                        }
                        Q.s = false;
                        Q.j = 5000;
                        if (messageArr[0] != null) {
                            f93 f93Var = new f93(mVar2, Q, z, messageArr, (byte) 4);
                            t31 t31Var = Q.e;
                            if (t31Var != null) {
                                t31Var.setOnClickListener(f93Var);
                            }
                        }
                        Q.k(z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                m mVar3 = (m) this.b;
                bid bidVar = (bid) this.c;
                ubf ubfVar = mVar3.h1;
                if (ubfVar != null) {
                    ubfVar.a(bidVar);
                }
                mVar3.R0(false);
                mVar3.D0 = true;
                mVar3.V0(true, true);
                ty2 ty2Var = mVar3.r;
                if (ty2Var != null) {
                    ty2Var.setVisibility(0);
                }
                r7 r7Var = mVar3.n;
                if (r7Var != null) {
                    r7Var.setEnabled(false);
                    mVar3.n.getContentView().setVisibility(4);
                }
                mVar3.getMessagesController().h4 = new fw2(mVar3, mVar3.getParentLayout(), mVar3.getParentActivity(), (byte) 21);
                WebView webView = mVar3.x;
                if (webView != null) {
                    webView.setVisibility(0);
                    WebView webView2 = mVar3.x;
                    String str4 = bidVar.url;
                    mVar3.y = str4;
                    webView2.loadUrl(str4);
                }
                mVar3.e1 = true;
                mVar3.j1 = 3;
                gd8 gd8Var3 = mVar3.d1;
                if (gd8Var3 != null) {
                    gd8Var3.d(3);
                    return;
                }
                return;
            case 4:
                ne8 ne8Var = (ne8) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    mk7 messagesController = ne8Var.getMessagesController();
                    messagesController.D4++;
                    messagesController.E4++;
                    ne8Var.getConnectionsManager().sendRequest((zpd) obj, new re7(messagesController, (byte) 27));
                }
                return;
            case 5:
                tg8 tg8Var = (tg8) this.b;
                an5 an5Var = (an5) this.c;
                tg8Var.removeView(an5Var);
                if (tg8Var.H1 == an5Var) {
                    tg8Var.H1 = null;
                    return;
                }
                return;
            case 6:
                tg8 tg8Var2 = (tg8) this.b;
                rlb D = rlb.D((Activity) this.c, tg8Var2.g2);
                d50 d50Var = tg8Var2.q2;
                if (d50Var != null && (kmbVar = (kmb) d50Var.c) != null) {
                    j = kmbVar.currentPosition;
                } else {
                    j = 0;
                }
                File f = tg8Var2.s1.f();
                TL_stories.StoryItem storyItem = tg8Var2.s1.a;
                fib fibVar = new fib();
                fibVar.n = true;
                fibVar.t = storyItem.media;
                int i8 = fibVar.a;
                fibVar.q = mk7.w1(i8).C1(storyItem.dialogId);
                fibVar.r = storyItem.id;
                fibVar.s = storyItem.caption;
                fibVar.L = f;
                fibVar.M = false;
                fibVar.k0 = 720;
                fibVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                    fibVar.K = false;
                    if (f != null) {
                        fibVar.h(f.getAbsolutePath());
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    fibVar.K = true;
                    TLRPC.Document document = messageMedia.document;
                    if (document != null && document.attributes != null) {
                        int i9 = 0;
                        while (true) {
                            if (i9 < storyItem.media.document.attributes.size()) {
                                u0c u0cVar = storyItem.media.document.attributes.get(i9);
                                if (u0cVar instanceof b1c) {
                                    fibVar.k0 = u0cVar.w;
                                    fibVar.l0 = u0cVar.h;
                                    fibVar.i = u0cVar.duration;
                                } else {
                                    i9++;
                                }
                            }
                        }
                    }
                    TLRPC.Document document2 = storyItem.media.document;
                    if (document2 != null) {
                        String str5 = storyItem.firstFramePath;
                        if (str5 != null) {
                            fibVar.N = str5;
                        } else if (document2.thumbs != null) {
                            for (int i10 = 0; i10 < storyItem.media.document.thumbs.size(); i10++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i10);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    fibVar.O = zt5.B(null, photoSize.bytes);
                                } else {
                                    pg4.I(i8);
                                    File M = pg4.M(photoSize, null, true, true);
                                    if (M != null && M.exists()) {
                                        fibVar.N = M.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                fibVar.z();
                fibVar.e(storyItem);
                llb d = nlb.d(tg8Var2.n0);
                RectF rectF = D.L;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i11 = D.c;
                if (!D.d) {
                    if (mk7.w1(i11).B2()) {
                        csg.b(i11);
                    } else {
                        D.y0 = false;
                        D.e = false;
                        D.G2 = false;
                        if (windowManager != null && (qlbVar = D.n) != null && qlbVar.getParent() == null) {
                            nm.x3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.O1 = fibVar;
                        gb1.a(i11, fibVar);
                        fib fibVar2 = D.O1;
                        if (fibVar2 != null && fibVar2.K) {
                            i3 = 1;
                        } else {
                            i3 = 0;
                        }
                        D.S1 = i3;
                        D.w0.g = false;
                        if (d != null) {
                            D.J = d;
                            D.N = d.a;
                            rectF.set(d.c);
                            D.K = d.b;
                            D.J.e();
                        } else {
                            D.N = false;
                            Point point = nm.q;
                            rectF.set(0.0f, nm.M(100.0f), point.x, nm.M(100.0f) + point.y);
                            D.K = nm.M(8.0f);
                        }
                        D.r.c();
                        flb flbVar = D.l0;
                        boolean z4 = D.N;
                        if (!z4 && z4) {
                            i4 = -14737633;
                        } else {
                            i4 = 0;
                        }
                        flbVar.setBackgroundColor(i4);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.O = 0.0f;
                        nm.i2(D.b);
                        fib fibVar3 = D.O1;
                        if (fibVar3 != null) {
                            D.g1.setText(fibVar3.C0);
                        }
                        D.K(new bkb(D, (byte) 20), j);
                        D.f1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.z0 = 0L;
                        D.A0 = "";
                    }
                }
                D.U = new bf8(tg8Var2, (byte) 12);
                D.V = new x95(tg8Var2, D, (byte) 1);
                return;
            case 7:
                ((cmb) ((og8) this.b).x.u1).h(new dv8(((lmb) this.c).f, 14, false));
                return;
            case 8:
                ((wj8) this.b).s((Bitmap) this.c);
                return;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Drawable[] drawableArr = PhotoViewer.m9;
                nk5.V0(photoViewer.I, photoViewer.o4, (y73) this.c, null);
                return;
            case 10:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                vl8 vl8Var = (vl8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.m9;
                if (vl8Var.getWindow() != null) {
                    vl8Var.s0(true);
                    yv1 yv1Var = photoViewer2.n4;
                    if (yv1Var != null && (ts1Var = yv1Var.e0) != null) {
                        ts1Var.Q0(false);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                Drawable[] drawableArr3 = PhotoViewer.m9;
                ((k3f) this.b).a((Bitmap) this.c);
                return;
            case 12:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                im8 im8Var = (im8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.m9;
                im8Var.e.h();
                im8Var.c.postRunnable(new ln6((byte) 3));
                photoViewer3.i0.removeView(photoViewer3.R1);
                return;
            case 13:
                rn rnVar = (rn) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.m9;
                ArrayList arrayList2 = rnVar.h;
                on onVar = rnVar.n;
                if (onVar != null) {
                    arrayList2.add(onVar);
                }
                on onVar2 = rnVar.r;
                if (onVar2 != null) {
                    arrayList2.add(onVar2);
                }
                on onVar3 = rnVar.s;
                if (onVar3 != null) {
                    arrayList2.add(onVar3);
                }
                rnVar.n = new on(bitmap);
                rnVar.r = null;
                rnVar.s = null;
                rnVar.t();
                return;
            case 14:
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = ((xl8) this.b).c;
                ImageView imageView = photoViewer4.A3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                an8 an8Var = photoViewer4.I2;
                if (an8Var != null) {
                    an8Var.setOutlineProvider(null);
                    return;
                }
                return;
            case 15:
                em8 em8Var = (em8) this.b;
                yff yffVar = (yff) this.c;
                if (yffVar.U() > 0 && yffVar.S() >= yffVar.U() - 590) {
                    em8Var.a.i0.invalidate();
                    return;
                }
                return;
            case 16:
                p pVar = (p) this.b;
                im8 im8Var2 = (im8) this.c;
                im8Var2.e.h();
                im8Var2.c.postRunnable(new ln6((byte) 3));
                try {
                    pVar.b.i0.removeView(im8Var2);
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 17:
                ((s) this.b).r.y7.d();
                ((AnimatorSet) this.c).start();
                return;
            case 18:
                gn8 gn8Var = (gn8) this.c;
                ((s) this.b).r.u4 = false;
                if (!gn8Var.s) {
                    gn8Var.a.t0(false, true);
                    return;
                }
                return;
            case 19:
                Runnable runnable = (Runnable) this.c;
                if (((yl8) this.b).b.r4 == runnable) {
                    runnable.run();
                    return;
                }
                return;
            case 20:
                qo8 qo8Var = (qo8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (qo8Var.a == surfaceTexture && qo8Var.getSurfaceTexture() == null) {
                    qo8Var.setSurfaceTexture(surfaceTexture);
                    return;
                }
                return;
            case 21:
                ((wgf) this.b).e((ahf) this.c);
                return;
            case 22:
                nm.g((String) this.c);
                ((ns8) this.b).b(true);
                return;
            case 23:
                nm.g(dc7.i0(((TLRPC.PollAnswer) this.c).text, false));
                ((ns8) this.b).b(true);
                return;
            case 24:
                ns8 ns8Var = (ns8) this.b;
                byte[] bArr = (byte[]) this.c;
                oha B = oha.B(ns8Var.L.K1);
                dc7 dc7Var = ns8Var.L;
                if (dc7Var != null && (dc7.r1(dc7Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    long E0 = dc7.E0(dc7Var.k);
                    int j1 = dc7Var.j1();
                    ?? tLMethod = new TLMethod();
                    tLMethod.peer = B.getMessagesController().n1(E0);
                    tLMethod.msg_id = j1;
                    tLMethod.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    js3 js3Var = Utilities.d;
                    Objects.requireNonNull(js3Var);
                    connectionsManager.sendRequestTyped(tLMethod, new jg2(js3Var, (byte) 0), new ps8(B, (byte) 22));
                }
                ns8Var.b(true);
                return;
            case 25:
                nk4 nk4Var = (nk4) this.b;
                xc2 xc2Var = (xc2) this.c;
                nk4Var.getClass();
                xc2Var.run();
                ((HashMap) nk4Var.a).remove(xc2Var);
                return;
            case 26:
                rt8 rt8Var = (rt8) this.b;
                TLObject tLObject = (TLObject) this.c;
                rt8Var.Q = false;
                if (tLObject instanceof dpc) {
                    dpc dpcVar = (dpc) tLObject;
                    rt8Var.d = dpcVar;
                    if (dpcVar.query_is_free) {
                        rt8Var.a(false);
                        return;
                    }
                    rt8Var.d();
                    rt8Var.c.j3.O(true);
                    return;
                }
                return;
            case 27:
                ((ubf) this.b).a((Bitmap) this.c);
                return;
            case 28:
                ((tw8) this.b).k((fib) this.c);
                return;
            default:
                fib fibVar4 = (fib) this.c;
                tw8 tw8Var = (tw8) ((cc7) this.b).d;
                Bitmap bitmap2 = tw8Var.a;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                    if (fibVar4.M0 == tw8Var.a) {
                        fibVar4.M0 = null;
                    }
                    tw8Var.a = null;
                    tw8Var.invalidate();
                    return;
                }
                return;
        }
    }
}
