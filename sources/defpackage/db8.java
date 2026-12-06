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
public final class db8 implements NativeLifecycleLock.NativeCallable, ek7, rl3, eh9, f62, td, dz9, xec, yjb, xr5, bvc, xj7, j11, OnSuccessListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public db8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(String str) {
        yc8 yc8Var = (yc8) this.b;
        dd8 dd8Var = yc8Var.x;
        dd8Var.getStoriesController().q(dd8Var.b1, str, new ds7(yc8Var, (TL_stories.StoryItem) this.c, (b83) this.d, (byte) 4));
    }

    @Override
    public final java.lang.Object apply(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db8.apply(java.lang.Object):java.lang.Object");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        yn9 yn9Var = (yn9) this.b;
        ql0 ql0Var = (ql0) this.c;
        b32 b32Var = (b32) this.d;
        if (messageMedia != null && messageMedia.geo != null) {
            co9 co9Var = yn9Var.Q.S3;
            if (co9Var != null) {
                co9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) ql0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            co9 co9Var2 = yn9Var.Q.S3;
            if (co9Var2 != null) {
                co9Var2.h();
            }
            b32Var.W(true);
            yn9Var.Q.post(new fn9(yn9Var, ql0Var, (byte) 0));
        }
    }

    @Override
    public final void c(cvc cvcVar) {
        String M0;
        msc mscVar = (msc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        dvc dvcVar = (dvc) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            ul.r(mscVar.S0);
            mscVar.R0 = false;
            if (mscVar.w0.isTouchExplorationEnabled()) {
                if (voIPService.isFrontFaceCamera()) {
                    M0 = fg6.M0(2131754726, null);
                } else {
                    M0 = fg6.M0(2131754725, null);
                }
                cvcVar.announceForAccessibility(M0);
            }
            dvcVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override
    public final void mo11call() {
        l41 l41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    l41Var = null;
                } else {
                    try {
                        l41Var = new l41(obj2);
                    } catch (y41 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(l41Var);
                return;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new l41(new FailureResponse((Exception) obj2)));
                    return;
                } catch (y41 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                    return;
                }
        }
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((f9a) this.b).T0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void i(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        xsc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override
    public final void l(Canvas canvas, RectF rectF, float f) {
        sqa sqaVar = (sqa) this.b;
        jd9 jd9Var = (jd9) this.c;
        int[] iArr = (int[]) this.d;
        sqaVar.c(canvas, rectF, f);
        sqaVar.f(canvas, rectF, f);
        if (sqaVar.h) {
            sqaVar.b(canvas, rectF, f);
        } else {
            sqaVar.e(canvas, rectF, f);
        }
        if (jd9Var != null && jd9Var.b0 && jd9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            jd9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((qe2) this.c, (NativeInstance) this.d);
    }

    @Override
    public final void onSuccess(Object obj) {
        nvb nvbVar;
        float f;
        vn2 vn2Var = (vn2) this.b;
        Integer num = (Integer) obj;
        if4.b("wear-auth: /answer delivered to " + ((String) vn2Var.e));
        ((g61) this.c).setLoading(false);
        int i = ((int[]) this.d)[0];
        ArrayList arrayList = (ArrayList) vn2Var.d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = a.b;
            }
            if (context != null) {
                org.telegram.ui.ActionBar.e S = LaunchActivity.S();
                if (S != null) {
                    nvbVar = S.getResourceProvider();
                } else {
                    nvbVar = null;
                }
                qy0 qy0Var = x4d.c;
                if (qy0Var != null) {
                    qy0Var.dismiss();
                    x4d.c = null;
                }
                qy0 h = to9.h(1, nvbVar, context, false);
                FrameLayout frameLayout = new FrameLayout(context);
                h.N = frameLayout;
                LinearLayout j = to9.j(context, 1);
                frameLayout.addView(j, n0f.e(-1, -1, 119));
                TextView b = s8f.b(context, 20.0f, svb.j5, true, nvbVar);
                to9.q(b, 17, null, 2131742447);
                j.addView(b, n0f.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ux3 f2 = yx3.f((String) arrayList.get(i2));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageDrawable(f2);
                    yt7.i(imageView);
                    int M = ul.M(80.0f);
                    int i3 = svb.Di;
                    ShapeDrawable K = svb.K(M, svb.r1(0.15f, svb.w0(i3, nvbVar)));
                    mwb K2 = qwb.K(0.15f, i3);
                    imageView.setBackground(K);
                    qwb.j(imageView, K, K2, null, nvbVar);
                    if (i2 == 0) {
                        f = 0.0f;
                    } else {
                        f = 5.0f;
                    }
                    linearLayout.addView(imageView, n0f.k(f, 0.0f, 0.0f, 0.0f, 80, 80));
                }
                j.addView(linearLayout, n0f.t(-2, -2, 49, 32, 12, 32, 12));
                g61 i4 = pvb.i(24, nvbVar, context, true);
                i4.setText(fg6.M0(2131742446, null));
                j.addView(i4, n0f.t(-1, 48, 7, 12, 12, 12, 8));
                int i5 = svb.a7;
                h.p0(i5);
                h.H(i5);
                x4d.c = h;
                h.show();
                i4.setOnClickListener(new oe(i4, i, h, (byte) 23));
            }
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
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
                wp9 wp9Var = (wp9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (wp9Var.a) {
                        case 0:
                            lp9 lp9Var = wp9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            lp9Var.a(trim, tL_inlineButtonTypeUrl);
                            return;
                        default:
                            lp9 lp9Var2 = wp9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            lp9Var2.a(trim, tL_inlineButtonTypeCopy);
                            return;
                    }
                }
                return;
            case 12:
                zha zhaVar = (zha) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) zhaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new iq7(zhaVar, tL_authorization, (byte) 23));
                ((jga) obj3).d.dismiss();
                return;
            case 13:
                oqa oqaVar = (oqa) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((idb) obj2).F(arrayList);
                h41.b0(oqaVar.y1).Q(2131624053, 36, fg6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                oqaVar.F(false);
                return;
            case 16:
                ((ohb) obj3).B0((mhb) obj2, (Runnable) obj, true);
                return;
            case 17:
                f0 f0Var = (f0) obj3;
                if (svb.j0(((g0) obj2).d, (qvb) obj, true)) {
                    svb.t1(false, false);
                    rvb rvbVar = svb.I;
                    if (f0Var.e.f == 1) {
                        z = true;
                    }
                    svb.K1(rvbVar, z, -1, null);
                    return;
                }
                return;
            case 22:
                j1d j1dVar = (j1d) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                if (j1dVar.getParentLayout() != null && j1dVar.getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (org.telegram.ui.ActionBar.e) j1dVar.getParentLayout().getFragmentStack().get(j1dVar.getParentLayout().getFragmentStack().size() - 2);
                } else {
                    eVar = null;
                }
                y78.a(cVar.a, new ub((byte) 7), null, null, null, new tp0(cVar, new iy9(j1dVar, eVar, (byte) 23), (byte) 4), false, true, new k54((sk4) null, (f65) null));
                return;
            case 23:
                c cVar2 = (c) obj2;
                p11 j = wdVar.j(i, true, true);
                j.d();
                g1d g1dVar = new g1d((j1d) obj3, j, (byte) 0);
                c.S("disable backup: getting phrase...");
                cVar2.F(false, true, false, new p(cVar2, g1dVar, (y65) obj, (byte) 18));
                return;
            default:
                e2d e2dVar = (e2d) obj3;
                s52 s52Var = (s52) obj2;
                ni2 ni2Var = (ni2) obj;
                e2dVar.getClass();
                if (s52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -e2dVar.p0;
                    e2dVar.p0 = i3;
                    ul.C3(i3, s52Var, null);
                    return;
                }
                String trim3 = s52Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim3)) {
                    str = trim3;
                }
                e2dVar.h0 = str;
                e2dVar.i0 = !ni2Var.b();
                boolean isEmpty = TextUtils.isEmpty(e2dVar.h0);
                TextView textView = e2dVar.Q;
                if (isEmpty) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(e2dVar.h0);
                    e2dVar.Q.setVisibility(0);
                }
                e2dVar.E0();
                wdVar.dismiss();
                e2dVar.s0();
                return;
        }
    }

    @Override
    public final boolean s(xl3 xl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l7c l7cVar) {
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
                gw1 gw1Var = (gw1) obj;
                PhotoViewer photoViewer = ((wh8) obj3).b;
                if (arrayList.size() <= 1 && ((fk7) arrayList.get(0)).a != uic.h(photoViewer.U).e() && charSequence == null) {
                    fk7 fk7Var = (fk7) arrayList.get(0);
                    long j3 = fk7Var.a;
                    Bundle k = gu2.k("scrollToTopOnResume", true);
                    if (ai3.B(j3)) {
                        k.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (ai3.D(j3)) {
                        k.putLong("user_id", j3);
                    } else {
                        k.putLong("chat_id", -j3);
                    }
                    gw1 gw1Var2 = new gw1(k);
                    if (fk7Var.b != 0) {
                        vr4.a(gw1Var2, fk7Var);
                    }
                    if (((LaunchActivity) photoViewer.E).u0(gw1Var2, true, false)) {
                        gw1Var2.dc(arrayList2);
                    } else {
                        xl3Var.finishFragment();
                    }
                } else {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        long j4 = ((fk7) arrayList.get(i3)).a;
                        if (charSequence != null) {
                            j = j4;
                            vea.B(photoViewer.U).q0(tea.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j4;
                        }
                        vea.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    xl3Var.finishFragment();
                    if (gw1Var != null) {
                        gw1Var.i6();
                        UndoView undoView = gw1Var.N3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((fk7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                            }
                        }
                    }
                }
                return true;
            case 3:
                cy8 cy8Var = (cy8) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                xl3 xl3Var2 = (xl3) obj;
                long j5 = ((fk7) arrayList.get(0)).a;
                ProfileActivity profileActivity = cy8Var.b;
                TLRPC.Chat M0 = qh7.s1(ProfileActivity.x0(profileActivity)).M0(Long.valueOf(-j5));
                if (M0 != null && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
                    profileActivity.getMessagesController().I(M0, user, new tt0(cy8Var, j5, xl3Var2, (byte) 7));
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M02 = fg6.M0(2131754456, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = M02;
                    if (M0 == null) {
                        str = "";
                    } else {
                        str = M0.title;
                    }
                    wdVar.U = ul.U2(fg6.a0("AddMembersAlertNamesText", null, 2131754392, ijc.r(user), str));
                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                    alertDialog$Builder.j(fg6.M0(2131754456, null), new fp1(cy8Var, j5, xl3Var, user, (byte) 8));
                    profileActivity.showDialog(wdVar);
                }
                return true;
            default:
                m2b m2bVar = (m2b) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                xl3 xl3Var3 = (xl3) obj;
                if (arrayList.isEmpty()) {
                    return false;
                }
                long j6 = ((fk7) arrayList.get(0)).a;
                Long l = (Long) vg2.e(m2bVar.a).r.get(tL_starGiftUnique.slug);
                if (l != null) {
                    j2 = l.longValue();
                } else {
                    j2 = 0;
                }
                if (j2 != 0 && j2 != j6) {
                    xj.k0(m2bVar.getContext(), m2bVar.H0, m2bVar.a, tL_starGiftUnique, j2, new b89(m2bVar, j6, tL_starGiftUnique, xl3Var3, (byte) 4));
                    return true;
                }
                vg2.e(m2bVar.a).q(j6, new vwb(null, tL_starGiftUnique.slug), null, true);
                xl3Var3.presentFragment(gw1.ga(j6), true);
                return true;
        }
    }

    @Override
    public final boolean u(xl3 xl3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        int i;
        uyb uybVar = (uyb) this.b;
        ig2 ig2Var = (ig2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        vr5 p = imageReceiver.p();
        if (z && p != null && (bitmap = p.c) != null) {
            Drawable drawable = ig2Var.b;
            if (drawable instanceof em7) {
                em7 em7Var = (em7) drawable;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
                if (wallPaperSettings != null && wallPaperSettings.intensity < 0) {
                    i = -100;
                } else {
                    i = 100;
                }
                em7Var.u(i, uyb.f(bitmap));
                em7Var.v(uybVar.M);
                uybVar.invalidate();
            }
        }
    }

    public db8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void D(int i, Drawable drawable) {
    }

    @Override
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
