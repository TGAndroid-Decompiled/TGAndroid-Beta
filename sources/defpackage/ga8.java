package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.webrtc.AudioSource;
import org.webrtc.AudioTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.VideoSource;
import org.webrtc.VideoTrack;
public final class ga8 implements NativeLifecycleLock.NativePointerCallable, bcb, te, sd8, OnFailureListener, qk, qx4, dl3, mwa, wjf, CameraView.CameraViewDelegate, Continuation, gb9, vv3, an9, fm7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public ga8(ym8 ym8Var, hgc hgcVar, ArrayList arrayList) {
        this.a = (byte) 12;
        this.c = ym8Var;
        this.b = hgcVar;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.b;
        ym8 ym8Var = (ym8) this.c;
        switch (b) {
            case 11:
                fn8 fn8Var = ym8Var.a;
                fn8Var.i0.a((kgc) obj);
                fn8Var.finishFragment();
                return;
            default:
                fn8 fn8Var2 = ym8Var.a;
                fn8Var2.i0.a((hgc) obj);
                fn8Var2.finishFragment();
                return;
        }
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void a(nxc nxcVar, long j, boolean z) {
        cz8 cz8Var = (cz8) this.c;
        cz8Var.e.l.remove((etc) this.b);
        cz8Var.g(true);
        int i = cz8Var.b;
        int i2 = (j > zhf.h(i).e() ? 1 : (j == zhf.h(i).e() ? 0 : -1));
        sja sjaVar = cz8Var.a;
        if (i2 == 0) {
            j41 b0 = j41.b0(sjaVar.a);
            TLRPC.Document b = roe.b(nxcVar);
            String M0 = rf6.M0(2131752830, null);
            StringBuilder sb = new StringBuilder();
            sb.append(nxcVar.title);
            sb.append(" #");
            c41 O = b0.O(b, M0, rf6.a0(null, null, 2131752831, zo6.m(nxcVar.num, ',', sb)));
            O.s = false;
            O.j();
        } else {
            c41 O2 = j41.b0(sjaVar.a).O(roe.b(nxcVar), rf6.M0(2131752828, null), rf6.a0(null, null, 2131752829, nth.r(i, j)));
            O2.s = false;
            O2.j();
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.z0.c(true);
        }
    }

    @Override
    public final void b(Canvas canvas) {
        View view = (View) this.b;
        ep9 ep9Var = ((yo9) this.c).c0;
        AtomicReference atomicReference = ep9Var.H;
        StaticLayout staticLayout = ep9Var.b;
        ArrayList arrayList = ep9Var.x;
        ssa.g(view, false, -1, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        pn.drawAnimatedEmojis(canvas, ep9Var.b, ep9Var.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void c(rcb rcbVar, boolean z, boolean z2, boolean z3, boolean z4, h4c h4cVar, int i, q8b q8bVar, jva jvaVar) {
        boolean z5;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                xb8 xb8Var = (xb8) obj2;
                e0d e0dVar = (e0d) obj;
                cme cmeVar = new cme();
                cmeVar.peer = gg7.w1(xb8Var.g2).n1(e0dVar.dialogId);
                cmeVar.id = e0dVar.id;
                cmeVar.flags |= 4;
                cmeVar.privacy_rules = rcbVar.b;
                ConnectionsManager.getInstance(xb8Var.g2).sendRequest(cmeVar, new gv0(xb8Var, q8bVar, e0dVar, rcbVar, (byte) 15));
                return;
            default:
                sb8 sb8Var = (sb8) obj2;
                tcb tcbVar = (tcb) obj;
                xb8 xb8Var2 = sb8Var.x;
                wb8 wb8Var = xb8Var2.s1;
                e0d e0dVar2 = wb8Var.a;
                if (e0dVar2 != null && e0dVar2.pinned) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5 != z3) {
                    gg7.w1(xb8Var2.g2).S1().r0(xb8Var2.f1, xb8Var2.Z0, z3, null);
                }
                e0d e0dVar3 = wb8Var.a;
                if (e0dVar3 != null) {
                    mfc mfcVar = e0dVar3.media;
                    if (mfcVar instanceof ngc) {
                        c2c c2cVar = ((ngc) mfcVar).call;
                        ?? tLMethod = new TLMethod();
                        tLMethod.call = c2cVar;
                        tLMethod.messages_enabled = Boolean.valueOf(z);
                        tLMethod.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(xb8Var2.g2).sendRequest(tLMethod, new pa7(sb8Var, tcbVar, (byte) 10));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final Object call(long j) {
        AudioTrack lambda$createAudioTrack$7;
        VideoTrack lambda$createVideoTrack$4;
        switch (this.a) {
            case 0:
                lambda$createAudioTrack$7 = PeerConnectionFactory.lambda$createAudioTrack$7((AudioSource) this.c, (String) this.b, j);
                return lambda$createAudioTrack$7;
            default:
                lambda$createVideoTrack$4 = PeerConnectionFactory.lambda$createVideoTrack$4((VideoSource) this.c, (String) this.b, j);
                return lambda$createVideoTrack$4;
        }
    }

    @Override
    public final void d(int i, int i2) {
        rd8 rd8Var = (rd8) this.c;
        js6 js6Var = rd8Var.e;
        ((sd8) this.b).d(i, i2);
        TextView textView = rd8Var.b;
        if (i2 > 0) {
            textView.setText("+" + i2);
        } else {
            textView.setText(String.valueOf(i2));
        }
        if (textView.getTag() == null) {
            AnimatorSet animatorSet = rd8Var.d;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            textView.setTag(1);
            AnimatorSet animatorSet2 = new AnimatorSet();
            rd8Var.d = animatorSet2;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(rd8Var.a, property, 0.0f));
            rd8Var.d.setDuration(250L);
            rd8Var.d.setInterpolator(new DecelerateInterpolator());
            rd8Var.d.addListener(new eu7(rd8Var, (byte) 13));
            rd8Var.d.start();
            return;
        }
        pm.r(js6Var);
        pm.i3(js6Var, 1000L);
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        etc etcVar;
        xk xkVar;
        th9 th9Var = (th9) this.c;
        sh9 sh9Var = (sh9) this.b;
        aff G = th9Var.g2.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof fwc) {
                fwc fwcVar = (fwc) obj;
                boolean z = G.s;
                if (!TextUtils.isEmpty(fwcVar.gift_address) && th9Var.f2 && !gg7.w1(th9Var.a).r4.z.f) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, th9Var.K0, th9Var.getContext());
                    alertDialog$Builder.a.V = rf6.M0(2131749658, null);
                    alertDialog$Builder.a.X = rf6.M0(2131749659, null);
                    c50.v(null, 2131747363, alertDialog$Builder, null);
                    return;
                }
                if (z) {
                    if (fwcVar instanceof nxc) {
                        nxc nxcVar = (nxc) G.H;
                        if (mz7.p(nxcVar)) {
                            if (!th9Var.Z1) {
                                if (!gg7.w1(th9Var.a).r4.D0.f) {
                                    th9Var.dismiss();
                                    rua ruaVar = th9Var.b2;
                                    if (ruaVar != null) {
                                        ruaVar.run();
                                        return;
                                    }
                                    return;
                                }
                                bf bfVar = new bf(3, null, th9Var.getContext());
                                yjf[] yjfVarArr = new yjf[1];
                                Context context = th9Var.getContext();
                                int i2 = th9Var.a;
                                wue wueVar = th9Var.K0;
                                mz7.d(context, i2, nxcVar, 0L, null, true, wueVar, new i75(th9Var, bfVar, (byte) 29), new j41(th9Var.c, wueVar), new qh9(th9Var, yjfVarArr, nxcVar), new qh9(th9Var, nxcVar, yjfVarArr), new nv8(yjfVarArr, (byte) 28), th9Var.a2);
                                return;
                            }
                            return;
                        }
                        bf bfVar2 = new bf(3, null, th9Var.getContext());
                        bfVar2.r(400L);
                        long e = zhf.h(th9Var.a).e();
                        if (nxcVar.resale_ton_only) {
                            xkVar = xk.b;
                        } else {
                            xkVar = xk.a;
                        }
                        xk xkVar2 = xkVar;
                        l0b.u(th9Var.a, xkVar2).E(nxcVar, e, null, true, new x88(th9Var, bfVar2, xkVar2, nxcVar, e));
                        return;
                    }
                } else {
                    ArrayList arrayList = sh9Var.c.l;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size) {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            etcVar = (etc) obj2;
                            if (etcVar.gift == fwcVar) {
                                break;
                            }
                        } else {
                            etcVar = null;
                            break;
                        }
                    }
                    if (etcVar != null && etcVar.can_craft_at > 0 && etcVar.can_craft_at > ConnectionsManager.getInstance(th9Var.a).getCurrentTime()) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(th9Var.getContext());
                        alertDialog$Builder2.a.V = rf6.M0(2131749618, null);
                        alertDialog$Builder2.a.X = pm.X2(rf6.a0(null, null, 2131749619, rf6.x(etcVar.can_craft_at, true)));
                        c50.v(null, 2131747363, alertDialog$Builder2, null);
                        return;
                    }
                }
                th9Var.c2.a(fwcVar);
                th9Var.dismiss();
            }
        }
    }

    public final File f() {
        byte b = this.a;
        Object obj = this.b;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        switch (b) {
            case 7:
                Drawable[] drawableArr = PhotoViewer.m9;
                le4.I(photoViewer.X);
                return le4.M((TLObject) obj, null, true, true);
            default:
                Drawable[] drawableArr2 = PhotoViewer.m9;
                le4.I(photoViewer.X);
                return le4.P((fac) obj, false, true);
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        boolean z;
        boolean z2;
        ez8 ez8Var = (ez8) this.c;
        k61 k61Var = (k61) this.b;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        long j = ((etc) ((aff) obj).H).gift.id;
        if (ez8Var.k1 == j) {
            ez8Var.k1 = 0L;
            j = 0;
        } else {
            ez8Var.k1 = j;
        }
        if (j != 0) {
            z = true;
        } else {
            z = false;
        }
        k61Var.setEnabled(z);
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof e98) {
                    e98 e98Var = (e98) childAt;
                    if (ez8Var.k1 == e98Var.getGiftId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    e98Var.b(z2, true);
                }
            }
        }
    }

    @Override
    public final Object k(Object obj) {
        yq8 yq8Var = (yq8) this.b;
        Void r8 = (Void) obj;
        PremiumPreviewFragment premiumPreviewFragment = ((zq8) ((st) this.c).e).n;
        premiumPreviewFragment.r0.d(0, 0.0f, 0, yq8Var.getMeasuredWidth(), -yq8Var.getTier().h, premiumPreviewFragment.S);
        return premiumPreviewFragment.r0.f;
    }

    @Override
    public final void l() {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 26:
                ((gk4) obj2).L();
                ((pj9) obj).v0();
                return;
            default:
                tp9 tp9Var = (tp9) obj2;
                wp9 wp9Var = (wp9) obj;
                kmc kmcVar = wp9Var.b;
                if (kmcVar != null) {
                    gqe.d(kmcVar, wp9Var.a.getText());
                }
                wl9 wl9Var = tp9Var.I;
                if (wl9Var != null && tp9Var.a != null) {
                    wl9Var.a.f4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onCameraInit() {
        l49 l49Var = (l49) this.c;
        ((CameraView) this.b).animate().alpha(1.0f).setDuration(180L).start();
        if (!l49Var.c0 && !l49Var.l0 && !l49Var.p0) {
            l49Var.l0 = true;
            l49Var.k0.postDelayed(l49Var.C0, 150L);
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        bf8 bf8Var = (bf8) this.c;
        Bitmap bitmap = (Bitmap) this.b;
        bf8Var.G0 = false;
        qe4.g(exc, true);
        if (Build.VERSION.SDK_INT >= 24 && (exc instanceof yj7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && bf8Var.isAttachedToWindow()) {
            pm.i3(new y78(bf8Var, bitmap, (byte) 8), 2000L);
        } else {
            bf8Var.H0 = true;
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        ArrayList arrayList;
        TLRPC.EncryptedChat encryptedChat;
        int i2;
        byte b = this.a;
        int i3 = 1;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 4:
                sb8 sb8Var = (sb8) obj2;
                id6 id6Var = ((efb) obj).E0;
                if (id6Var != null) {
                    if (!id6Var.w) {
                        ?? tLMethod = new TLMethod();
                        tLMethod.call = id6Var.f;
                        ConnectionsManager.getInstance(id6Var.e).sendRequest(tLMethod, new fd6(id6Var, (byte) 2));
                        id6Var.h();
                        return;
                    }
                    return;
                }
                sb8Var.x.o0();
                return;
            case 9:
                PhotoViewer photoViewer = ((mg8) obj2).b;
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.k2((ArrayList) obj);
                return;
            case 10:
                boolean[] zArr = (boolean[]) obj;
                PhotoViewer photoViewer2 = ((mg8) obj2).b;
                ki8 ki8Var = photoViewer2.d;
                ArrayList arrayList2 = photoViewer2.c7;
                ArrayList arrayList3 = photoViewer2.f7;
                ArrayList arrayList4 = photoViewer2.a7;
                ArrayList arrayList5 = photoViewer2.g7;
                ArrayList arrayList6 = photoViewer2.h7;
                if (!ki8Var.N()) {
                    photoViewer2.A(false, false);
                    return;
                } else if (!arrayList4.isEmpty()) {
                    int i4 = photoViewer2.R4;
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        z77 z77Var = (z77) arrayList4.get(photoViewer2.R4);
                        if (z77Var.D4()) {
                            photoViewer2.A(false, false);
                            ArrayList arrayList7 = new ArrayList();
                            int i5 = photoViewer2.w;
                            if (i5 != 0) {
                                arrayList7.add(Integer.valueOf(i5));
                            } else {
                                arrayList7.add(Integer.valueOf(z77Var.j1()));
                            }
                            if (nth.B(z77.E0(z77Var.k)) && z77Var.k.random_id != 0) {
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.add(Long.valueOf(z77Var.k.random_id));
                                arrayList = arrayList8;
                                encryptedChat = gg7.w1(photoViewer2.X).c1(Integer.valueOf((int) (z77.E0(z77Var.k) & 4294967295L)));
                            } else {
                                arrayList = null;
                                encryptedChat = null;
                            }
                            gg7 w1 = gg7.w1(photoViewer2.X);
                            long E0 = z77.E0(z77Var.k);
                            int N1 = z77.N1(z77Var.k);
                            boolean z = zArr[0];
                            if (!z77Var.r1) {
                                if (z77.r5(z77Var.k)) {
                                    i3 = 9;
                                } else if (z77.o4(z77Var.k)) {
                                    i3 = 5;
                                } else {
                                    i2 = 0;
                                    w1.X(arrayList7, arrayList, encryptedChat, E0, N1, z, i2);
                                    return;
                                }
                            }
                            i2 = i3;
                            w1.X(arrayList7, arrayList, encryptedChat, E0, N1, z, i2);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (!arrayList6.isEmpty()) {
                    int i6 = photoViewer2.R4;
                    if (i6 >= 0 && i6 < arrayList6.size()) {
                        fac facVar = (fac) arrayList3.get(photoViewer2.R4);
                        if (facVar != null) {
                            ArrayList arrayList9 = new ArrayList();
                            arrayList9.add(Integer.valueOf(facVar.id));
                            gg7.w1(photoViewer2.X).X(arrayList9, null, null, z77.E0(facVar), facVar.quick_reply_shortcut_id, true, 0);
                            ws7.f(photoViewer2.X).k(42, new Object[0]);
                        }
                        if (photoViewer2.L0()) {
                            int i7 = (photoViewer2.B5 > 0L ? 1 : (photoViewer2.B5 == 0L ? 0 : -1));
                            int i8 = photoViewer2.X;
                            if (i7 > 0) {
                                gg7.w1(i8).k0(null);
                            } else {
                                gg7.w1(i8).z(-photoViewer2.B5, null, null, null, null, 0.0d, null, null, null, null);
                            }
                            photoViewer2.A(false, false);
                            return;
                        }
                        TLRPC.Photo photo = (TLRPC.Photo) arrayList6.get(photoViewer2.R4);
                        if (photo != null) {
                            x4c x4cVar = new x4c((byte) 0);
                            x4cVar.id = photo.id;
                            x4cVar.access_hash = photo.access_hash;
                            byte[] bArr = photo.file_reference;
                            x4cVar.file_reference = bArr;
                            if (bArr == null) {
                                x4cVar.file_reference = new byte[0];
                            }
                            if (photoViewer2.B5 > 0) {
                                gg7.w1(photoViewer2.X).k0(x4cVar);
                            }
                            wi7 c0 = wi7.c0(photoViewer2.X);
                            c0.a.b(new zg7(c0, photoViewer2.B5, photo.id, (byte) 0));
                            arrayList2.remove(photoViewer2.R4);
                            photoViewer2.e7.remove(photoViewer2.R4);
                            photoViewer2.d7.remove(photoViewer2.R4);
                            arrayList3.remove(photoViewer2.R4);
                            arrayList6.remove(photoViewer2.R4);
                            if (arrayList2.isEmpty()) {
                                photoViewer2.A(false, false);
                            } else {
                                int i9 = photoViewer2.R4;
                                if (i9 >= arrayList6.size()) {
                                    i9 = arrayList6.size() - 1;
                                }
                                photoViewer2.R4 = -1;
                                photoViewer2.L1(i9);
                            }
                            if (facVar == null) {
                                ws7.f(photoViewer2.X).k(42, new Object[0]);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                } else if (!arrayList5.isEmpty() && photoViewer2.d != null) {
                    arrayList5.remove(photoViewer2.R4);
                    photoViewer2.d.A(photoViewer2.R4);
                    if (arrayList5.isEmpty()) {
                        photoViewer2.A(false, false);
                        return;
                    }
                    int i10 = photoViewer2.R4;
                    if (i10 >= arrayList5.size()) {
                        i10 = arrayList5.size() - 1;
                    }
                    photoViewer2.R4 = -1;
                    photoViewer2.L1(i10);
                    return;
                } else {
                    return;
                }
            case 15:
                ((PrivacyControlActivity) obj2).E0();
                ((SharedPreferences) obj).edit().putBoolean("privacyAlertShowed", true).commit();
                return;
            case 16:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                ?? tLMethod2 = new TLMethod();
                boolean[] zArr2 = privacySettingsActivity.d0;
                tLMethod2.credentials = zArr2[1];
                tLMethod2.info = zArr2[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(tLMethod2, new pa7(privacySettingsActivity, (vre) obj, (byte) 14));
                return;
            case 17:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj2).T2((bh2[]) obj);
                return;
            default:
                s8d s8dVar = (s8d) obj;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(s8dVar);
                ProfileActivity profileActivity = ((fw8) obj2).b;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.getContactsController().i(arrayList10, true);
                s8dVar.contact = false;
                profileActivity.w4(false, false);
                return;
        }
    }

    @Override
    public final void run(long j) {
        TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
        tL_inlineButtonTypeUserProfile.user_id = j;
        ((lm9) this.c).a((String) this.b, tL_inlineButtonTypeUserProfile);
    }

    @Override
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        er8 er8Var = (er8) this.c;
        String str = (String) this.b;
        er8Var.getClass();
        long j = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            j = ((vi7) arrayList.get(i3)).a;
            er8Var.q1.getSendMessagesHelper().q0(fba.d(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
        }
        jl3Var.finishFragment();
        x3h.h(j);
        return true;
    }

    @Override
    public final Object then(Task task) {
        k49 k49Var = (k49) this.c;
        String str = (String) this.b;
        synchronized (k49Var) {
            ((cu) k49Var.c).remove(str);
        }
        return task;
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final boolean w(jl3 jl3Var) {
        return false;
    }

    public ga8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void o(View view, float f, float f2) {
    }
}
