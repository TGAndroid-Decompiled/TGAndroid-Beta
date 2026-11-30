package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.car.app.FailureResponse;
import androidx.car.app.IOnDoneCallback;
import com.google.android.gms.tasks.OnSuccessListener;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.f0;
import org.telegram.ui.g0;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.RtpSender;
public final class u78 implements NativeLifecycleLock.NativeCallable, sh7, ak3, td9, w42, fd, sv9, zac, egb, rp5, frc, mh7, g01, OnSuccessListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public u78(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override
    public final void A(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        e eVar = (e) this.c;
        yoc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override
    public final boolean E() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(String str) {
        o98 o98Var = (o98) this.b;
        t98 t98Var = o98Var.x;
        t98Var.getStoriesController().q(t98Var.r1, str, new jp7(o98Var, (TL_stories.StoryItem) this.c, (j63) this.d, (byte) 4));
    }

    @Override
    public final java.lang.Object apply(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u78.apply(java.lang.Object):java.lang.Object");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        nk9 nk9Var = (nk9) this.b;
        mk0 mk0Var = (mk0) this.c;
        s12 s12Var = (s12) this.d;
        if (messageMedia != null && messageMedia.geo != null) {
            rk9 rk9Var = nk9Var.Q.R3;
            if (rk9Var != null) {
                rk9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) mk0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            rk9 rk9Var2 = nk9Var.Q.R3;
            if (rk9Var2 != null) {
                rk9Var2.h();
            }
            s12Var.a(true);
            nk9Var.Q.post(new uj9(nk9Var, mk0Var, (byte) 0));
        }
    }

    @Override
    public final void c(grc grcVar) {
        String M0;
        noc nocVar = (noc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        hrc hrcVar = (hrc) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            hl.r(nocVar.S0);
            nocVar.R0 = false;
            if (nocVar.w0.isTouchExplorationEnabled()) {
                if (voIPService.isFrontFaceCamera()) {
                    M0 = xd6.M0(2131754726, null);
                } else {
                    M0 = xd6.M0(2131754725, null);
                }
                grcVar.announceForAccessibility(M0);
            }
            hrcVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override
    public final void mo25call() {
        i31 i31Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    i31Var = null;
                } else {
                    try {
                        i31Var = new i31(obj2);
                    } catch (v31 e) {
                        androidx.car.app.utils.e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(i31Var);
                return;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new i31(new FailureResponse((Exception) obj2)));
                    return;
                } catch (v31 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                    return;
                }
        }
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((u5a) this.b).Z0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void n(Canvas canvas, RectF rectF, float f) {
        cna cnaVar = (cna) this.b;
        y99 y99Var = (y99) this.c;
        int[] iArr = (int[]) this.d;
        cnaVar.c(canvas, rectF, f);
        cnaVar.f(canvas, rectF, f);
        if (cnaVar.h) {
            cnaVar.b(canvas, rectF, f);
        } else {
            cnaVar.e(canvas, rectF, f);
        }
        if (y99Var != null && y99Var.b0 && y99Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            y99Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((ed2) this.c, (NativeInstance) this.d);
    }

    @Override
    public final void onSuccess(Object obj) {
        trb trbVar;
        float f;
        km2 km2Var = (km2) this.b;
        Integer num = (Integer) obj;
        ed4.b("wear-auth: /answer delivered to " + ((String) km2Var.e));
        ((d51) this.c).setLoading(false);
        int i = ((int[]) this.d)[0];
        ArrayList arrayList = (ArrayList) km2Var.d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = a.b;
            }
            if (context != null) {
                e S = LaunchActivity.S();
                if (S != null) {
                    trbVar = S.getResourceProvider();
                } else {
                    trbVar = null;
                }
                nx0 nx0Var = y0d.c;
                if (nx0Var != null) {
                    nx0Var.dismiss();
                    y0d.c = null;
                }
                nx0 h = jl9.h(1, trbVar, context, false);
                FrameLayout frameLayout = new FrameLayout(context);
                h.O = frameLayout;
                LinearLayout i2 = jl9.i(context, 1);
                frameLayout.addView(i2, rwe.e(-1, -1, 119));
                TextView b = r4f.b(context, 20.0f, xrb.j5, true, trbVar);
                jl9.p(b, 17, null, 2131742497);
                i2.addView(b, rwe.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    xv3 f2 = bw3.f((String) arrayList.get(i3));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageDrawable(f2);
                    lq7.i(imageView);
                    int M = hl.M(80.0f);
                    int i4 = xrb.Fi;
                    ShapeDrawable K = xrb.K(M, xrb.p1(0.15f, xrb.v0(i4, trbVar)));
                    rsb K2 = vsb.K(0.15f, i4);
                    imageView.setBackground(K);
                    vsb.j(imageView, K, K2, null, trbVar);
                    if (i3 == 0) {
                        f = 0.0f;
                    } else {
                        f = 5.0f;
                    }
                    linearLayout.addView(imageView, rwe.k(f, 0.0f, 0.0f, 0.0f, 80, 80));
                }
                i2.addView(linearLayout, rwe.t(-2, -2, 49, 32, 12, 32, 12));
                d51 i5 = irb.i(24, trbVar, context, true);
                i5.setText(xd6.M0(2131742496, null));
                i2.addView(i5, rwe.t(-1, 48, 7, 12, 12, 12, 8));
                int i6 = xrb.a7;
                h.u0(i6);
                h.L(i6);
                y0d.c = h;
                h.show();
                i5.setOnClickListener(new ae(i5, i, h, (byte) 22));
            }
        }
    }

    @Override
    public final boolean q(gk3 gk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r3c r3cVar) {
        long j;
        String str;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j2;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList2 = (ArrayList) obj2;
                cv1 cv1Var = (cv1) obj;
                PhotoViewer photoViewer = ((ne8) obj3).b;
                if (arrayList.size() <= 1 && ((th7) arrayList.get(0)).a != wec.h(photoViewer.U).e() && charSequence == null) {
                    th7 th7Var = (th7) arrayList.get(0);
                    long j3 = th7Var.a;
                    Bundle l = ls2.l("scrollToTopOnResume", true);
                    if (ig3.B(j3)) {
                        l.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (ig3.D(j3)) {
                        l.putLong("user_id", j3);
                    } else {
                        l.putLong("chat_id", -j3);
                    }
                    cv1 cv1Var2 = new cv1(l);
                    if (th7Var.b != 0) {
                        up4.a(cv1Var2, th7Var);
                    }
                    if (((LaunchActivity) photoViewer.E).u0(cv1Var2, true, false)) {
                        cv1Var2.bc(arrayList2);
                    } else {
                        gk3Var.finishFragment();
                    }
                } else {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        long j4 = ((th7) arrayList.get(i3)).a;
                        if (charSequence != null) {
                            j = j4;
                            kba.B(photoViewer.U).q0(iba.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j4;
                        }
                        kba.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    gk3Var.finishFragment();
                    if (cv1Var != null) {
                        cv1Var.h6();
                        UndoView undoView = cv1Var.N3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((th7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                            }
                        }
                    }
                }
                return true;
            case 3:
                ru8 ru8Var = (ru8) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                gk3 gk3Var2 = (gk3) obj;
                long j5 = ((th7) arrayList.get(0)).a;
                ProfileActivity profileActivity = ru8Var.b;
                TLRPC.Chat M0 = ef7.s1(ProfileActivity.s0(profileActivity)).M0(Long.valueOf(-j5));
                if (M0 != null && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
                    profileActivity.getMessagesController().I(M0, user, new ps0(ru8Var, j5, gk3Var2, (byte) 7));
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M02 = xd6.M0(2131754456, null);
                    id idVar = alertDialog$Builder.a;
                    idVar.S = M02;
                    if (M0 == null) {
                        str = "";
                    } else {
                        str = M0.title;
                    }
                    idVar.U = hl.T2(xd6.a0("AddMembersAlertNamesText", null, 2131754392, jfc.r(user), str));
                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                    alertDialog$Builder.j(xd6.M0(2131754456, null), new ln1(ru8Var, j5, gk3Var, user, (byte) 8));
                    profileActivity.showDialog(idVar);
                }
                return true;
            default:
                sya syaVar = (sya) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                gk3 gk3Var3 = (gk3) obj;
                if (arrayList.isEmpty()) {
                    return false;
                }
                long j6 = ((th7) arrayList.get(0)).a;
                Long l2 = (Long) kf2.e(syaVar.a).r.get(tL_starGiftUnique.slug);
                if (l2 != null) {
                    j2 = l2.longValue();
                } else {
                    j2 = 0;
                }
                if (j2 != 0 && j2 != j6) {
                    jj.k0(syaVar.getContext(), syaVar.J0, syaVar.a, tL_starGiftUnique, j2, new n49(syaVar, j6, tL_starGiftUnique, gk3Var3, (byte) 4));
                    return true;
                }
                kf2.e(syaVar.a).q(j6, new atb(null, tL_starGiftUnique.slug), null, true);
                gk3Var3.presentFragment(cv1.fa(j6), true);
                return true;
        }
    }

    @Override
    public final boolean s(gk3 gk3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void u(id idVar, int i) {
        int i2;
        e eVar;
        byte b = this.a;
        String str = null;
        boolean z = false;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                mm9 mm9Var = (mm9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (mm9Var.a) {
                        case 0:
                            bm9 bm9Var = mm9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            bm9Var.a(trim, tL_inlineButtonTypeUrl);
                            return;
                        default:
                            bm9 bm9Var2 = mm9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            bm9Var2.a(trim, tL_inlineButtonTypeCopy);
                            return;
                    }
                }
                return;
            case 12:
                nea neaVar = (nea) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((e) neaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new bo7(neaVar, tL_authorization, (byte) 23));
                ((xca) obj3).d.dismiss();
                return;
            case 13:
                yma ymaVar = (yma) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((m9b) obj2).F(arrayList);
                e31.b0(ymaVar.y1).Q(2131624052, 36, xd6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                ymaVar.E(false);
                return;
            case 16:
                ((udb) obj3).H0((sdb) obj2, (Runnable) obj, true);
                return;
            case 17:
                f0 f0Var = (f0) obj3;
                if (xrb.j0(((g0) obj2).d, (vrb) obj, true)) {
                    xrb.r1(false, false);
                    wrb wrbVar = xrb.I;
                    if (f0Var.e.f == 1) {
                        z = true;
                    }
                    xrb.I1(wrbVar, z, -1, null);
                    return;
                }
                return;
            case 22:
                nxc nxcVar = (nxc) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                if (nxcVar.getParentLayout() != null && nxcVar.getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (e) nxcVar.getParentLayout().getFragmentStack().get(nxcVar.getParentLayout().getFragmentStack().size() - 2);
                } else {
                    eVar = null;
                }
                n48.a(cVar.a, new sb((byte) 7), null, null, null, new qo0(cVar, new wu9(nxcVar, eVar, (byte) 23), (byte) 4), false, true, new o34((qm4) null, (y35) null));
                return;
            case 23:
                c cVar2 = (c) obj2;
                m01 g = idVar.g(i, true, true);
                g.d();
                kxc kxcVar = new kxc((nxc) obj3, g, (byte) 0);
                c.S("disable backup: getting phrase...");
                cVar2.F(false, true, false, new p(cVar2, kxcVar, (r45) obj, (byte) 18));
                return;
            default:
                kyc kycVar = (kyc) obj3;
                k42 k42Var = (k42) obj2;
                ch2 ch2Var = (ch2) obj;
                kycVar.getClass();
                if (k42Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -kycVar.p0;
                    kycVar.p0 = i3;
                    hl.B3(i3, k42Var, null);
                    return;
                }
                String trim3 = k42Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim3)) {
                    str = trim3;
                }
                kycVar.h0 = str;
                kycVar.i0 = !ch2Var.b();
                boolean isEmpty = TextUtils.isEmpty(kycVar.h0);
                TextView textView = kycVar.Q;
                if (isEmpty) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(kycVar.h0);
                    kycVar.Q.setVisibility(0);
                }
                kycVar.D0();
                idVar.dismiss();
                kycVar.r0();
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        int i;
        xub xubVar = (xub) this.b;
        xe2 xe2Var = (xe2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        pp5 p = imageReceiver.p();
        if (z && p != null && (bitmap = p.c) != null) {
            Drawable drawable = xe2Var.b;
            if (drawable instanceof sj7) {
                sj7 sj7Var = (sj7) drawable;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
                if (wallPaperSettings != null && wallPaperSettings.intensity < 0) {
                    i = -100;
                } else {
                    i = 100;
                }
                sj7Var.r(i, xub.f(bitmap));
                sj7Var.s(xubVar.M);
                xubVar.invalidate();
            }
        }
    }

    public u78(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }

    @Override
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
