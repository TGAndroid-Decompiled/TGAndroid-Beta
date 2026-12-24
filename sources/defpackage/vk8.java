package defpackage;

import android.animation.AnimatorSet;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tlgen.TLMethod_messages_deletePollAnswer;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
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
        xq4 xq4Var;
        xq4 xq4Var2;
        boolean z;
        boolean z2;
        float f = 0.0f;
        int i = 0;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                rm8 rm8Var = (rm8) this.c;
                Drawable[] drawableArr = PhotoViewer.f9;
                rm8Var.e.h();
                rm8Var.c.postRunnable(new ft6((byte) 0));
                photoViewer.f0.removeView(photoViewer.O1);
                return;
            case 1:
                fn fnVar = (fn) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                ArrayList arrayList = fnVar.h;
                cn cnVar = fnVar.n;
                if (cnVar != null) {
                    arrayList.add(cnVar);
                }
                cn cnVar2 = fnVar.r;
                if (cnVar2 != null) {
                    arrayList.add(cnVar2);
                }
                cn cnVar3 = fnVar.s;
                if (cnVar3 != null) {
                    arrayList.add(cnVar3);
                }
                fnVar.n = new cn(bitmap);
                fnVar.r = null;
                fnVar.s = null;
                fnVar.t();
                return;
            case 2:
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer2 = ((fm8) this.b).c;
                ImageView imageView = photoViewer2.x3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                ln8 ln8Var = photoViewer2.F2;
                if (ln8Var != null) {
                    ln8Var.setOutlineProvider(null);
                    return;
                }
                return;
            case 3:
                nm8 nm8Var = (nm8) this.b;
                ctc ctcVar = (ctc) this.c;
                if (ctcVar.U() > 0 && ctcVar.S() >= ctcVar.U() - 590) {
                    nm8Var.a.f0.invalidate();
                    return;
                }
                return;
            case 4:
                s sVar = (s) this.b;
                rm8 rm8Var2 = (rm8) this.c;
                rm8Var2.e.h();
                rm8Var2.c.postRunnable(new ft6((byte) 0));
                try {
                    sVar.b.f0.removeView(rm8Var2);
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 5:
                ((v) this.b).r.r7.d();
                ((AnimatorSet) this.c).start();
                return;
            case 6:
                rn8 rn8Var = (rn8) this.c;
                ((v) this.b).r.r4 = false;
                if (!rn8Var.s) {
                    rn8Var.a.t0(false, true);
                    return;
                }
                return;
            case 7:
                Runnable runnable = (Runnable) this.c;
                if (((gm8) this.b).b.o4 == runnable) {
                    runnable.run();
                    return;
                }
                return;
            case 8:
                ap8 ap8Var = (ap8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (ap8Var.a == surfaceTexture && ap8Var.getSurfaceTexture() == null) {
                    ap8Var.setSurfaceTexture(surfaceTexture);
                    return;
                }
                return;
            case 9:
                bm.g((String) this.c);
                ((ws8) this.b).b(true);
                return;
            case 10:
                bm.g(fc7.i0(((TLRPC.PollAnswer) this.c).text, false));
                ((ws8) this.b).b(true);
                return;
            case 11:
                ws8 ws8Var = (ws8) this.b;
                byte[] bArr = (byte[]) this.c;
                pia B = pia.B(ws8Var.I.K1);
                fc7 fc7Var = ws8Var.I;
                if (fc7Var != null && (fc7.q1(fc7Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    long E0 = fc7.E0(fc7Var.k);
                    int i1 = fc7Var.i1();
                    TLMethod_messages_deletePollAnswer tLMethod_messages_deletePollAnswer = new TLMethod_messages_deletePollAnswer();
                    tLMethod_messages_deletePollAnswer.peer = B.getMessagesController().l1(E0);
                    tLMethod_messages_deletePollAnswer.msg_id = i1;
                    tLMethod_messages_deletePollAnswer.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    wr3 wr3Var = Utilities.d;
                    Objects.requireNonNull(wr3Var);
                    connectionsManager.sendRequestTyped(tLMethod_messages_deletePollAnswer, new wg2(wr3Var, (byte) 0), new ys8(B, (byte) 22));
                }
                ws8Var.b(true);
                return;
            case 12:
                vk9 vk9Var = (vk9) this.b;
                hd2 hd2Var = (hd2) this.c;
                vk9Var.getClass();
                hd2Var.run();
                vk9Var.a.remove(hd2Var);
                return;
            case 13:
                zt8 zt8Var = (zt8) this.b;
                TLObject tLObject = (TLObject) this.c;
                zt8Var.N = false;
                if (tLObject instanceof TLRPC.SearchPostsFlood) {
                    TLRPC.SearchPostsFlood searchPostsFlood = (TLRPC.SearchPostsFlood) tLObject;
                    zt8Var.d = searchPostsFlood;
                    if (searchPostsFlood.query_is_free) {
                        zt8Var.a(false);
                        return;
                    }
                    zt8Var.d();
                    zt8Var.c.g3.O(true);
                    return;
                }
                return;
            case 14:
                ((cqc) this.b).a((Bitmap) this.c);
                return;
            case 15:
                ((cx8) this.b).k((hkb) this.c);
                return;
            case 16:
                hkb hkbVar = (hkb) this.c;
                cx8 cx8Var = (cx8) ((ue3) this.b).d;
                Bitmap bitmap2 = cx8Var.a;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                    if (hkbVar.M0 == cx8Var.a) {
                        hkbVar.M0 = null;
                    }
                    cx8Var.a = null;
                    cx8Var.invalidate();
                    return;
                }
                return;
            case 17:
                mx8 mx8Var = (mx8) this.b;
                kx8 kx8Var = (kx8) this.c;
                synchronized (mx8Var.a) {
                    if (!mx8Var.f) {
                        ArrayList arrayList2 = (ArrayList) mx8Var.d.get(kx8Var);
                        if (arrayList2 != null) {
                            int size = arrayList2.size();
                            int i2 = 0;
                            while (i2 < size) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                if (((lx8) obj).a != null) {
                                    ix8 ix8Var = (ix8) mx8Var.c.get(kx8Var);
                                    if (ix8Var != null) {
                                        xq4Var2 = ix8Var.a;
                                    } else if (!mx8Var.a()) {
                                        xq4Var2 = new xq4((Object) null, mx8Var.n, (byte) 19);
                                    } else {
                                        try {
                                            n96 d = mx8Var.h.a.d(kx8Var.a, kx8Var.b);
                                            d.b();
                                            xq4Var = new xq4(d, (Object) null, (byte) 19);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e2) {
                                            try {
                                                zf4.g(e2, true);
                                            } catch (LinkageError | RuntimeException unused) {
                                            }
                                            xq4Var = new xq4((Object) null, e2, (byte) 19);
                                        }
                                        xq4Var2 = xq4Var;
                                    }
                                    synchronized (mx8Var.a) {
                                        if (!mx8Var.f) {
                                            if (ix8Var == null && ((Throwable) xq4Var2.c) == null) {
                                                mx8Var.d(kx8Var, xq4Var2);
                                            }
                                            ArrayList arrayList3 = (ArrayList) mx8Var.d.remove(kx8Var);
                                            if (arrayList3 != null) {
                                                int size2 = arrayList3.size();
                                                while (i < size2) {
                                                    Object obj2 = arrayList3.get(i);
                                                    i++;
                                                    lx8 lx8Var = (lx8) obj2;
                                                    try {
                                                        jx8 jx8Var = lx8Var.a;
                                                        lx8Var.a = null;
                                                        if (jx8Var != null) {
                                                            jx8Var.a(xq4Var2);
                                                        }
                                                    } catch (LinkageError | RuntimeException e3) {
                                                        try {
                                                            zf4.g(e3, true);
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
                        mx8Var.d.remove(kx8Var);
                        return;
                    }
                    return;
                }
            case 18:
                ((PrivacyControlActivity) this.b).J0((TLObject) this.c);
                return;
            case 19:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                privacyControlActivity.getClass();
                zArr[0] = true;
                if (zArr[1]) {
                    privacyControlActivity.C0();
                    return;
                }
                return;
            case 20:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.d = (TL_account.Password) this.c;
                privacySettingsActivity.C0();
                return;
            case 21:
                PrivacySettingsActivity privacySettingsActivity2 = (PrivacySettingsActivity) this.b;
                boolean z3 = !privacySettingsActivity2.W;
                privacySettingsActivity2.W = z3;
                ((kxb) this.c).setChecked(z3);
                return;
            case 22:
                ((iy8) this.b).getMessagesController().w5(null, ((Long) this.c).longValue());
                return;
            case 23:
                nz8 nz8Var = (nz8) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = nz8Var.a;
                int i3 = nz8Var.s;
                int size3 = arrayList4.size();
                nz8Var.s = size3;
                if (i3 != size3 && nz8Var.Q != null) {
                    nz8Var.g();
                }
                int size4 = arrayList5.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    kz8 kz8Var = (kz8) arrayList5.get(i4);
                    if (kz8Var.o && !kz8Var.p) {
                        arrayList4.add(kz8Var);
                    } else if (nz8.i(kz8Var.a, arrayList4) == null) {
                        nz8 nz8Var2 = kz8Var.y;
                        float f2 = nz8Var2.L;
                        RectF rectF = kz8Var.c;
                        RectF rectF2 = kz8Var.f;
                        ci6 ci6Var = kz8Var.r;
                        if (ci6Var != null) {
                            ci6Var.a();
                            kz8Var.t = false;
                            kz8Var.s = false;
                        }
                        kz8Var.o = true;
                        if (rectF.left - 1.0f <= f2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (rectF.right + 1.0f >= nz8Var2.getMeasuredWidth() - f2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z && z2) {
                            z2 = false;
                            z = false;
                        }
                        kz8Var.g.set(rectF);
                        rectF2.set(rectF);
                        if (z) {
                            rectF2.right = rectF2.left;
                        } else if (z2) {
                            rectF2.left = rectF2.right;
                        } else {
                            byte b = kz8Var.a;
                            if ((b == 3 || b == 2) && nz8Var2.F == 1) {
                                rectF2.left = rectF2.right;
                            } else {
                                float centerX = rectF2.centerX();
                                rectF2.right = centerX;
                                rectF2.left = centerX;
                            }
                        }
                        kz8Var.e.f(true, 0.0f);
                        arrayList4.add(kz8Var);
                    }
                }
                arrayList5.clear();
                arrayList5.addAll(arrayList4);
                nz8Var.invalidate();
                return;
            case 24:
                kz8 kz8Var2 = (kz8) this.c;
                mz8 mz8Var = ((nz8) this.b).y;
                byte b2 = kz8Var2.a;
                RectF rectF3 = kz8Var2.d;
                float f3 = rectF3.left;
                float f4 = rectF3.top;
                ProfileActivity profileActivity = ((oz8) mz8Var).b;
                RectF rectF4 = ProfileActivity.g7;
                profileActivity.H2(f3, f4, b2);
                return;
            case 25:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.c;
                RectF rectF5 = ProfileActivity.g7;
                long j = profileActivity2.B2;
                if (j != 0) {
                    TLRPC.User Z1 = profileActivity2.getMessagesController().Z1(Long.valueOf(j));
                    profileActivity2.getMessagesController().d0(profileActivity2.f1, Z1);
                    if (profileActivity2.F2 != null && Z1 != null && j41.a(profileActivity2)) {
                        j41.D(profileActivity2, Z1, profileActivity2.F2.title).j();
                    }
                    if (profileActivity2.v2.participants.participants.remove(chatParticipant)) {
                        profileActivity2.m4(true, false);
                        return;
                    }
                    return;
                }
                profileActivity2.getNotificationCenter().n(profileActivity2, 4);
                if (bm.S1()) {
                    profileActivity2.getNotificationCenter().k(4, Long.valueOf(-profileActivity2.f1));
                } else {
                    profileActivity2.getNotificationCenter().k(4, new Object[0]);
                }
                profileActivity2.getMessagesController().d0(profileActivity2.f1, profileActivity2.getMessagesController().Z1(Long.valueOf(profileActivity2.getUserConfig().e())));
                profileActivity2.J1 = (byte) 0;
                profileActivity2.finishFragment();
                return;
            case 26:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                RectF rectF6 = ProfileActivity.g7;
                profileActivity3.getClass();
                ((gxb) ((View) this.c)).setChecked(profileActivity3.t2.f());
                return;
            case 27:
                RectF rectF7 = ProfileActivity.g7;
                bm.g("https://" + ((ProfileActivity) this.b).getMessagesController().P2 + "/" + bf2.K((TLRPC.Chat) this.c, false));
                return;
            case 28:
                RectF rectF8 = ProfileActivity.g7;
                b41.e();
                s11.u(((ProfileActivity) this.b).getParentActivity(), ((TL_fragment.TL_collectibleInfo) this.c).url);
                return;
            default:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                RectF rectF9 = ProfileActivity.g7;
                v92 v92Var = ((z92) this.c).e;
                View s2 = profileActivity4.s2();
                RectF rectF10 = profileActivity4.r6;
                if (rwc.c(v92Var, s2, rectF10)) {
                    f = rectF10.left;
                }
                profileActivity4.q6 = f;
                profileActivity4.b2();
                return;
        }
    }
}
