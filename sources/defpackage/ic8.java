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
import androidx.car.app.utils.e;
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
public final class ic8 implements NativeLifecycleLock.NativeCallable, kl7, vl3, hi9, j62, vd, yz9, rfc, ukb, bt5, uvc, dl7, o11, OnSuccessListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ic8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override
    public final boolean G() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(String str) {
        de8 de8Var = (de8) this.b;
        ie8 ie8Var = de8Var.x;
        ie8Var.getStoriesController().q(ie8Var.b1, str, new cg7(de8Var, (TL_stories.StoryItem) this.c, (g83) this.d, (byte) 5));
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        int i;
        ozb ozbVar = (ozb) this.b;
        mg2 mg2Var = (mg2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        zs5 p = imageReceiver.p();
        if (z && p != null && (bitmap = p.c) != null) {
            Drawable drawable = mg2Var.b;
            if (drawable instanceof kn7) {
                kn7 kn7Var = (kn7) drawable;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
                if (wallPaperSettings != null && wallPaperSettings.intensity < 0) {
                    i = -100;
                } else {
                    i = 100;
                }
                kn7Var.u(i, ozb.f(bitmap));
                kn7Var.v(ozbVar.M);
                ozbVar.invalidate();
            }
        }
    }

    @Override
    public final java.lang.Object apply(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic8.apply(java.lang.Object):java.lang.Object");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        so9 so9Var = (so9) this.b;
        vl0 vl0Var = (vl0) this.c;
        f32 f32Var = (f32) this.d;
        if (messageMedia != null && messageMedia.geo != null) {
            wo9 wo9Var = so9Var.Q.S3;
            if (wo9Var != null) {
                wo9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) vl0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            wo9 wo9Var2 = so9Var.Q.S3;
            if (wo9Var2 != null) {
                wo9Var2.h();
            }
            f32Var.W(true);
            so9Var.Q.post(new zn9(so9Var, vl0Var, (byte) 0));
        }
    }

    @Override
    public final void c(vvc vvcVar) {
        String M0;
        etc etcVar = (etc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        wvc wvcVar = (wvc) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            bm.r(etcVar.S0);
            etcVar.R0 = false;
            if (etcVar.w0.isTouchExplorationEnabled()) {
                if (voIPService.isFrontFaceCamera()) {
                    M0 = kh6.M0(2131754726, null);
                } else {
                    M0 = kh6.M0(2131754725, null);
                }
                vvcVar.announceForAccessibility(M0);
            }
            wvcVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override
    public final void mo10call() {
        q41 q41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    q41Var = null;
                } else {
                    try {
                        q41Var = new q41(obj2);
                    } catch (d51 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(q41Var);
                return;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new q41(new FailureResponse((Exception) obj2)));
                    return;
                } catch (d51 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                    return;
                }
        }
    }

    @Override
    public final void g(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        ptc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((aaa) this.b).T0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void l(Canvas canvas, RectF rectF, float f) {
        ora oraVar = (ora) this.b;
        oe9 oe9Var = (oe9) this.c;
        int[] iArr = (int[]) this.d;
        oraVar.c(canvas, rectF, f);
        oraVar.f(canvas, rectF, f);
        if (oraVar.h) {
            oraVar.b(canvas, rectF, f);
        } else {
            oraVar.e(canvas, rectF, f);
        }
        if (oe9Var != null && oe9Var.b0 && oe9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            oe9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void m(de deVar, int i) {
        int i2;
        org.telegram.ui.ActionBar.e eVar;
        byte b = this.a;
        String str = null;
        boolean z = false;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                rq9 rq9Var = (rq9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (rq9Var.a) {
                        case 0:
                            gq9 gq9Var = rq9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            gq9Var.a(trim, tL_inlineButtonTypeUrl);
                            return;
                        default:
                            gq9 gq9Var2 = rq9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            gq9Var2.a(trim, tL_inlineButtonTypeCopy);
                            return;
                    }
                }
                return;
            case 12:
                uia uiaVar = (uia) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) uiaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new qr7(uiaVar, tL_authorization, (byte) 23));
                ((eha) obj3).d.dismiss();
                return;
            case 13:
                kra kraVar = (kra) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((eeb) obj2).F(arrayList);
                m41.b0(kraVar.y1).Q(2131624053, 36, kh6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                kraVar.F(false);
                return;
            case 16:
                ((kib) obj3).B0((iib) obj2, (Runnable) obj, true);
                return;
            case 17:
                f0 f0Var = (f0) obj3;
                if (nwb.j0(((g0) obj2).d, (lwb) obj, true)) {
                    nwb.t1(false, false);
                    mwb mwbVar = nwb.I;
                    if (f0Var.e.f == 1) {
                        z = true;
                    }
                    nwb.K1(mwbVar, z, -1, null);
                    return;
                }
                return;
            case 22:
                c2d c2dVar = (c2d) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                if (c2dVar.getParentLayout() != null && c2dVar.getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (org.telegram.ui.ActionBar.e) c2dVar.getParentLayout().getFragmentStack().get(c2dVar.getParentLayout().getFragmentStack().size() - 2);
                } else {
                    eVar = null;
                }
                d98.a(cVar.a, new vb((byte) 7), null, null, null, new yp0(cVar, new jp9(c2dVar, eVar, (byte) 24), (byte) 4), false, true, new o54((ok4) null, (j75) null));
                return;
            case 23:
                c cVar2 = (c) obj2;
                u11 h = deVar.h(i, true, true);
                h.d();
                z1d z1dVar = new z1d((c2d) obj3, h, (byte) 0);
                c.S("disable backup: getting phrase...");
                cVar2.F(false, true, false, new p(cVar2, z1dVar, (e85) obj, (byte) 18));
                return;
            default:
                a3d a3dVar = (a3d) obj3;
                w52 w52Var = (w52) obj2;
                ri2 ri2Var = (ri2) obj;
                a3dVar.getClass();
                if (w52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -a3dVar.p0;
                    a3dVar.p0 = i3;
                    bm.D3(i3, w52Var, null);
                    return;
                }
                String trim3 = w52Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim3)) {
                    str = trim3;
                }
                a3dVar.h0 = str;
                a3dVar.i0 = !ri2Var.b();
                boolean isEmpty = TextUtils.isEmpty(a3dVar.h0);
                TextView textView = a3dVar.Q;
                if (isEmpty) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(a3dVar.h0);
                    a3dVar.Q.setVisibility(0);
                }
                a3dVar.E0();
                deVar.dismiss();
                a3dVar.s0();
                return;
        }
    }

    @Override
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((ue2) this.c, (NativeInstance) this.d);
    }

    @Override
    public final void onSuccess(Object obj) {
        iwb iwbVar;
        float f;
        ao2 ao2Var = (ao2) this.b;
        Integer num = (Integer) obj;
        mf4.b("wear-auth: /answer delivered to " + ((String) ao2Var.e));
        ((l61) this.c).setLoading(false);
        int i = ((int[]) this.d)[0];
        ArrayList arrayList = (ArrayList) ao2Var.d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = a.b;
            }
            if (context != null) {
                org.telegram.ui.ActionBar.e S = LaunchActivity.S();
                if (S != null) {
                    iwbVar = S.getResourceProvider();
                } else {
                    iwbVar = null;
                }
                vy0 vy0Var = s5d.c;
                if (vy0Var != null) {
                    vy0Var.dismiss();
                    s5d.c = null;
                }
                vy0 h = op9.h(1, iwbVar, context, false);
                FrameLayout frameLayout = new FrameLayout(context);
                h.N = frameLayout;
                LinearLayout j = op9.j(context, 1);
                frameLayout.addView(j, k1f.e(-1, -1, 119));
                TextView b = n9f.b(context, 20.0f, nwb.j5, true, iwbVar);
                op9.q(b, 17, null, 2131742438);
                j.addView(b, k1f.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    zx3 f2 = dy3.f((String) arrayList.get(i2));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageDrawable(f2);
                    dv7.i(imageView);
                    int M = bm.M(80.0f);
                    int i3 = nwb.Di;
                    ShapeDrawable K = nwb.K(M, nwb.r1(0.15f, nwb.w0(i3, iwbVar)));
                    hxb K2 = lxb.K(0.15f, i3);
                    imageView.setBackground(K);
                    lxb.j(imageView, K, K2, null, iwbVar);
                    if (i2 == 0) {
                        f = 0.0f;
                    } else {
                        f = 5.0f;
                    }
                    linearLayout.addView(imageView, k1f.k(f, 0.0f, 0.0f, 0.0f, 80, 80));
                }
                j.addView(linearLayout, k1f.t(-2, -2, 49, 32, 12, 32, 12));
                l61 i4 = kwb.i(24, iwbVar, context, true);
                i4.setText(kh6.M0(2131742437, null));
                j.addView(i4, k1f.t(-1, 48, 7, 12, 12, 12, 8));
                int i5 = nwb.a7;
                h.p0(i5);
                h.I(i5);
                s5d.c = h;
                h.show();
                i4.setOnClickListener(new ue(i4, i, h, (byte) 23));
            }
        }
    }

    @Override
    public final boolean r(bm3 bm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f8c f8cVar) {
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
                kw1 kw1Var = (kw1) obj;
                PhotoViewer photoViewer = ((bj8) obj3).b;
                if (arrayList.size() <= 1 && ((ll7) arrayList.get(0)).a != njc.h(photoViewer.U).e() && charSequence == null) {
                    ll7 ll7Var = (ll7) arrayList.get(0);
                    long j3 = ll7Var.a;
                    Bundle k = lu2.k("scrollToTopOnResume", true);
                    if (gi3.B(j3)) {
                        k.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (gi3.D(j3)) {
                        k.putLong("user_id", j3);
                    } else {
                        k.putLong("chat_id", -j3);
                    }
                    kw1 kw1Var2 = new kw1(k);
                    if (ll7Var.b != 0) {
                        bs4.a(kw1Var2, ll7Var);
                    }
                    if (((LaunchActivity) photoViewer.E).u0(kw1Var2, true, false)) {
                        kw1Var2.dc(arrayList2);
                    } else {
                        bm3Var.finishFragment();
                    }
                } else {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        long j4 = ((ll7) arrayList.get(i3)).a;
                        if (charSequence != null) {
                            j = j4;
                            qfa.B(photoViewer.U).q0(ofa.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j4;
                        }
                        qfa.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    bm3Var.finishFragment();
                    if (kw1Var != null) {
                        kw1Var.i6();
                        UndoView undoView = kw1Var.N3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((ll7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                            }
                        }
                    }
                }
                return true;
            case 3:
                iz8 iz8Var = (iz8) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                bm3 bm3Var2 = (bm3) obj;
                long j5 = ((ll7) arrayList.get(0)).a;
                ProfileActivity profileActivity = iz8Var.b;
                TLRPC.Chat M0 = xi7.s1(ProfileActivity.x0(profileActivity)).M0(Long.valueOf(-j5));
                if (M0 != null && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
                    profileActivity.getMessagesController().I(M0, user, new yt0(iz8Var, j5, bm3Var2, (byte) 7));
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M02 = kh6.M0(2131754456, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M02;
                    if (M0 == null) {
                        str = "";
                    } else {
                        str = M0.title;
                    }
                    deVar.U = bm.V2(kh6.a0("AddMembersAlertNamesText", null, 2131754392, bkc.r(user), str));
                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                    alertDialog$Builder.j(kh6.M0(2131754456, null), new kp1(iz8Var, j5, bm3Var, user, (byte) 8));
                    profileActivity.showDialog(deVar);
                }
                return true;
            default:
                h3b h3bVar = (h3b) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                bm3 bm3Var3 = (bm3) obj;
                if (arrayList.isEmpty()) {
                    return false;
                }
                long j6 = ((ll7) arrayList.get(0)).a;
                Long l = (Long) zg2.e(h3bVar.a).r.get(tL_starGiftUnique.slug);
                if (l != null) {
                    j2 = l.longValue();
                } else {
                    j2 = 0;
                }
                if (j2 != 0 && j2 != j6) {
                    dk.k0(h3bVar.getContext(), h3bVar.H0, h3bVar.a, tL_starGiftUnique, j2, new g99(h3bVar, j6, tL_starGiftUnique, bm3Var3, (byte) 5));
                    return true;
                }
                zg2.e(h3bVar.a).q(j6, new qxb(null, tL_starGiftUnique.slug), null, true);
                bm3Var3.presentFragment(kw1.ga(j6), true);
                return true;
        }
    }

    @Override
    public final boolean u(bm3 bm3Var) {
        byte b = this.a;
        return false;
    }

    public ic8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override
    public final void z0(int i, Drawable drawable) {
    }

    @Override
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
