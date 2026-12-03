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
public final class n98 implements NativeLifecycleLock.NativeCallable, mj7, ll3, nf9, a62, md, kx9, adc, bib, hr5, etc, fj7, d11, OnSuccessListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public n98(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        int i;
        wwb wwbVar = (wwb) this.b;
        dg2 dg2Var = (dg2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        fr5 p = imageReceiver.p();
        if (z && p != null && (bitmap = p.c) != null) {
            Drawable drawable = dg2Var.b;
            if (drawable instanceof ml7) {
                ml7 ml7Var = (ml7) drawable;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
                if (wallPaperSettings != null && wallPaperSettings.intensity < 0) {
                    i = -100;
                } else {
                    i = 100;
                }
                ml7Var.u(i, wwb.f(bitmap));
                ml7Var.v(wwbVar.M);
                wwbVar.invalidate();
            }
        }
    }

    @Override
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(String str) {
        hb8 hb8Var = (hb8) this.b;
        nb8 nb8Var = hb8Var.x;
        nb8Var.getStoriesController().q(nb8Var.v1, str, new br7(hb8Var, (TL_stories.StoryItem) this.c, (w73) this.d, (byte) 4));
    }

    @Override
    public final java.lang.Object apply(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n98.apply(java.lang.Object):java.lang.Object");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        gm9 gm9Var = (gm9) this.b;
        jl0 jl0Var = (jl0) this.c;
        w22 w22Var = (w22) this.d;
        if (messageMedia != null && messageMedia.geo != null) {
            km9 km9Var = gm9Var.Q.R3;
            if (km9Var != null) {
                km9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) jl0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            km9 km9Var2 = gm9Var.Q.R3;
            if (km9Var2 != null) {
                km9Var2.h();
            }
            w22Var.W(true);
            gm9Var.Q.post(new nl9(gm9Var, jl0Var, (byte) 0));
        }
    }

    @Override
    public final void c(ftc ftcVar) {
        String M0;
        pqc pqcVar = (pqc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        gtc gtcVar = (gtc) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            ol.r(pqcVar.S0);
            pqcVar.R0 = false;
            if (pqcVar.w0.isTouchExplorationEnabled()) {
                if (voIPService.isFrontFaceCamera()) {
                    M0 = of6.M0(2131754726, null);
                } else {
                    M0 = of6.M0(2131754725, null);
                }
                ftcVar.announceForAccessibility(M0);
            }
            gtcVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override
    public final void mo19call() {
        f41 f41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    f41Var = null;
                } else {
                    try {
                        f41Var = new f41(obj2);
                    } catch (s41 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(f41Var);
                return;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new f41(new FailureResponse((Exception) obj2)));
                    return;
                } catch (s41 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                    return;
                }
        }
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((m7a) this.b).T0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void i(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        arc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override
    public final void l(Canvas canvas, RectF rectF, float f) {
        xoa xoaVar = (xoa) this.b;
        sb9 sb9Var = (sb9) this.c;
        int[] iArr = (int[]) this.d;
        xoaVar.c(canvas, rectF, f);
        xoaVar.f(canvas, rectF, f);
        if (xoaVar.h) {
            xoaVar.b(canvas, rectF, f);
        } else {
            xoaVar.e(canvas, rectF, f);
        }
        if (sb9Var != null && sb9Var.b0 && sb9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            sb9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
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
                fo9 fo9Var = (fo9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (fo9Var.a) {
                        case 0:
                            un9 un9Var = fo9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            un9Var.a(trim, tL_inlineButtonTypeUrl);
                            return;
                        default:
                            un9 un9Var2 = fo9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            un9Var2.a(trim, tL_inlineButtonTypeCopy);
                            return;
                    }
                }
                return;
            case 12:
                gga ggaVar = (gga) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) ggaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new qp7(ggaVar, tL_authorization, (byte) 23));
                ((qea) obj3).d.dismiss();
                return;
            case 13:
                toa toaVar = (toa) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((jbb) obj2).F(arrayList);
                b41.b0(toaVar.y1).Q(2131624052, 36, of6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                toaVar.E(false);
                return;
            case 16:
                ((rfb) obj3).B0((pfb) obj2, (Runnable) obj, true);
                return;
            case 17:
                f0 f0Var = (f0) obj3;
                if (wtb.j0(((g0) obj2).d, (utb) obj, true)) {
                    wtb.r1(false, false);
                    vtb vtbVar = wtb.I;
                    if (f0Var.e.f == 1) {
                        z = true;
                    }
                    wtb.I1(vtbVar, z, -1, null);
                    return;
                }
                return;
            case 22:
                mzc mzcVar = (mzc) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                if (mzcVar.getParentLayout() != null && mzcVar.getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (org.telegram.ui.ActionBar.e) mzcVar.getParentLayout().getFragmentStack().get(mzcVar.getParentLayout().getFragmentStack().size() - 2);
                } else {
                    eVar = null;
                }
                h68.a(cVar.a, new sb((byte) 7), null, null, null, new np0(cVar, new ow9(mzcVar, eVar, (byte) 23), (byte) 4), false, true, new f54((ul4) null, (p55) null));
                return;
            case 23:
                c cVar2 = (c) obj2;
                j11 g = pdVar.g(i, true, true);
                g.d();
                jzc jzcVar = new jzc((mzc) obj3, g, (byte) 0);
                c.S("disable backup: getting phrase...");
                cVar2.F(false, true, false, new p(cVar2, jzcVar, (i65) obj, (byte) 18));
                return;
            default:
                j0d j0dVar = (j0d) obj3;
                n52 n52Var = (n52) obj2;
                ii2 ii2Var = (ii2) obj;
                j0dVar.getClass();
                if (n52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -j0dVar.p0;
                    j0dVar.p0 = i3;
                    ol.B3(i3, n52Var, null);
                    return;
                }
                String trim3 = n52Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim3)) {
                    str = trim3;
                }
                j0dVar.h0 = str;
                j0dVar.i0 = !ii2Var.b();
                boolean isEmpty = TextUtils.isEmpty(j0dVar.h0);
                TextView textView = j0dVar.Q;
                if (isEmpty) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(j0dVar.h0);
                    j0dVar.Q.setVisibility(0);
                }
                j0dVar.E0();
                pdVar.dismiss();
                j0dVar.s0();
                return;
        }
    }

    @Override
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((le2) this.c, (NativeInstance) this.d);
    }

    @Override
    public final void onSuccess(Object obj) {
        rtb rtbVar;
        float f;
        rn2 rn2Var = (rn2) this.b;
        Integer num = (Integer) obj;
        ue4.b("wear-auth: /answer delivered to " + ((String) rn2Var.e));
        ((a61) this.c).setLoading(false);
        int i = ((int[]) this.d)[0];
        ArrayList arrayList = (ArrayList) rn2Var.d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = a.b;
            }
            if (context != null) {
                org.telegram.ui.ActionBar.e S = LaunchActivity.S();
                if (S != null) {
                    rtbVar = S.getResourceProvider();
                } else {
                    rtbVar = null;
                }
                ky0 ky0Var = a3d.c;
                if (ky0Var != null) {
                    ky0Var.dismiss();
                    a3d.c = null;
                }
                ky0 h = cn9.h(1, rtbVar, context, false);
                FrameLayout frameLayout = new FrameLayout(context);
                h.N = frameLayout;
                LinearLayout j = cn9.j(context, 1);
                frameLayout.addView(j, sye.e(-1, -1, 119));
                TextView b = t6f.b(context, 20.0f, wtb.j5, true, rtbVar);
                cn9.q(b, 17, null, 2131742491);
                j.addView(b, sye.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ox3 f2 = sx3.f((String) arrayList.get(i2));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageDrawable(f2);
                    ds7.i(imageView);
                    int M = ol.M(80.0f);
                    int i3 = wtb.Fi;
                    ShapeDrawable K = wtb.K(M, wtb.p1(0.15f, wtb.v0(i3, rtbVar)));
                    qub K2 = uub.K(0.15f, i3);
                    imageView.setBackground(K);
                    uub.j(imageView, K, K2, null, rtbVar);
                    if (i2 == 0) {
                        f = 0.0f;
                    } else {
                        f = 5.0f;
                    }
                    linearLayout.addView(imageView, sye.k(f, 0.0f, 0.0f, 0.0f, 80, 80));
                }
                j.addView(linearLayout, sye.t(-2, -2, 49, 32, 12, 32, 12));
                a61 i4 = ttb.i(24, rtbVar, context, true);
                i4.setText(of6.M0(2131742490, null));
                j.addView(i4, sye.t(-1, 48, 7, 12, 12, 12, 8));
                int i5 = wtb.a7;
                h.p0(i5);
                h.I(i5);
                a3d.c = h;
                h.show();
                i4.setOnClickListener(new he(i4, i, h, (byte) 23));
            }
        }
    }

    @Override
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, q5c q5cVar) {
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
                bw1 bw1Var = (bw1) obj;
                PhotoViewer photoViewer = ((hg8) obj3).b;
                if (arrayList.size() <= 1 && ((nj7) arrayList.get(0)).a != xgc.h(photoViewer.U).e() && charSequence == null) {
                    nj7 nj7Var = (nj7) arrayList.get(0);
                    long j3 = nj7Var.a;
                    Bundle l = wt2.l("scrollToTopOnResume", true);
                    if (uh3.B(j3)) {
                        l.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (uh3.D(j3)) {
                        l.putLong("user_id", j3);
                    } else {
                        l.putLong("chat_id", -j3);
                    }
                    bw1 bw1Var2 = new bw1(l);
                    if (nj7Var.b != 0) {
                        jr4.a(bw1Var2, nj7Var);
                    }
                    if (((LaunchActivity) photoViewer.E).u0(bw1Var2, true, false)) {
                        bw1Var2.cc(arrayList2);
                    } else {
                        rl3Var.finishFragment();
                    }
                } else {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        long j4 = ((nj7) arrayList.get(i3)).a;
                        if (charSequence != null) {
                            j = j4;
                            cda.B(photoViewer.U).q0(ada.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j4;
                        }
                        cda.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    rl3Var.finishFragment();
                    if (bw1Var != null) {
                        bw1Var.i6();
                        UndoView undoView = bw1Var.N3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((nj7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                            }
                        }
                    }
                }
                return true;
            case 3:
                lw8 lw8Var = (lw8) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                rl3 rl3Var2 = (rl3) obj;
                long j5 = ((nj7) arrayList.get(0)).a;
                ProfileActivity profileActivity = lw8Var.b;
                TLRPC.Chat M0 = yg7.s1(ProfileActivity.t0(profileActivity)).M0(Long.valueOf(-j5));
                if (M0 != null && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
                    profileActivity.getMessagesController().I(M0, user, new nt0(lw8Var, j5, rl3Var2, (byte) 7));
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M02 = of6.M0(2131754456, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M02;
                    if (M0 == null) {
                        str = "";
                    } else {
                        str = M0.title;
                    }
                    pdVar.U = ol.T2(of6.a0("AddMembersAlertNamesText", null, 2131754392, lhc.r(user), str));
                    alertDialog$Builder.g(of6.M0(2131752562, null), null);
                    alertDialog$Builder.j(of6.M0(2131754456, null), new ko1(lw8Var, j5, rl3Var, user, (byte) 8));
                    profileActivity.showDialog(pdVar);
                }
                return true;
            default:
                p0b p0bVar = (p0b) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                rl3 rl3Var3 = (rl3) obj;
                if (arrayList.isEmpty()) {
                    return false;
                }
                long j6 = ((nj7) arrayList.get(0)).a;
                Long l2 = (Long) qg2.e(p0bVar.a).r.get(tL_starGiftUnique.slug);
                if (l2 != null) {
                    j2 = l2.longValue();
                } else {
                    j2 = 0;
                }
                if (j2 != 0 && j2 != j6) {
                    qj.k0(p0bVar.getContext(), p0bVar.H0, p0bVar.a, tL_starGiftUnique, j2, new i69(p0bVar, j6, tL_starGiftUnique, rl3Var3, (byte) 4));
                    return true;
                }
                qg2.e(p0bVar.a).q(j6, new zub(null, tL_starGiftUnique.slug), null, true);
                rl3Var3.presentFragment(bw1.ga(j6), true);
                return true;
        }
    }

    @Override
    public final boolean t(rl3 rl3Var) {
        byte b = this.a;
        return false;
    }

    public n98(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override
    public final void H(int i, Drawable drawable) {
    }

    @Override
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
