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
public final class u88 implements NativeLifecycleLock.NativeCallable, si7, sk3, ue9, n52, ed, rw9, bcc, fhb, nq5, fsc, mi7, r01, OnSuccessListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public u88(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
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
        oa8 oa8Var = (oa8) this.b;
        ua8 ua8Var = oa8Var.x;
        ua8Var.getStoriesController().q(ua8Var.r1, str, new iq7(oa8Var, (TL_stories.StoryItem) this.c, (d73) this.d, (byte) 4));
    }

    @Override
    public final java.lang.Object apply(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u88.apply(java.lang.Object):java.lang.Object");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        nl9 nl9Var = (nl9) this.b;
        xk0 xk0Var = (xk0) this.c;
        j22 j22Var = (j22) this.d;
        if (messageMedia != null && messageMedia.geo != null) {
            rl9 rl9Var = nl9Var.Q.R3;
            if (rl9Var != null) {
                rl9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) xk0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            rl9 rl9Var2 = nl9Var.Q.R3;
            if (rl9Var2 != null) {
                rl9Var2.h();
            }
            j22Var.W(true);
            nl9Var.Q.post(new uk9(nl9Var, xk0Var, (byte) 0));
        }
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        int i;
        zvb zvbVar = (zvb) this.b;
        qf2 qf2Var = (qf2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        lq5 p = imageReceiver.p();
        if (z && p != null && (bitmap = p.c) != null) {
            Drawable drawable = qf2Var.b;
            if (drawable instanceof sk7) {
                sk7 sk7Var = (sk7) drawable;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
                if (wallPaperSettings != null && wallPaperSettings.intensity < 0) {
                    i = -100;
                } else {
                    i = 100;
                }
                sk7Var.r(i, zvb.f(bitmap));
                sk7Var.s(zvbVar.M);
                zvbVar.invalidate();
            }
        }
    }

    @Override
    public final void c(gsc gscVar) {
        String M0;
        ppc ppcVar = (ppc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        hsc hscVar = (hsc) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            gl.r(ppcVar.S0);
            ppcVar.R0 = false;
            if (ppcVar.w0.isTouchExplorationEnabled()) {
                if (voIPService.isFrontFaceCamera()) {
                    M0 = ue6.M0(2131754726, null);
                } else {
                    M0 = ue6.M0(2131754725, null);
                }
                gscVar.announceForAccessibility(M0);
            }
            hscVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override
    public final void mo25call() {
        t31 t31Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    t31Var = null;
                } else {
                    try {
                        t31Var = new t31(obj2);
                    } catch (g41 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(t31Var);
                return;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new t31(new FailureResponse((Exception) obj2)));
                    return;
                } catch (g41 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                    return;
                }
        }
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((t6a) this.b).T0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void i(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        aqc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override
    public final void l(Canvas canvas, RectF rectF, float f) {
        foa foaVar = (foa) this.b;
        xa9 xa9Var = (xa9) this.c;
        int[] iArr = (int[]) this.d;
        foaVar.c(canvas, rectF, f);
        foaVar.f(canvas, rectF, f);
        if (foaVar.h) {
            foaVar.b(canvas, rectF, f);
        } else {
            foaVar.e(canvas, rectF, f);
        }
        if (xa9Var != null && xa9Var.b0 && xa9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            xa9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((yd2) this.c, (NativeInstance) this.d);
    }

    @Override
    public final void onSuccess(Object obj) {
        vsb vsbVar;
        float f;
        dn2 dn2Var = (dn2) this.b;
        Integer num = (Integer) obj;
        zd4.b("wear-auth: /answer delivered to " + ((String) dn2Var.e));
        ((o51) this.c).setLoading(false);
        int i = ((int[]) this.d)[0];
        ArrayList arrayList = (ArrayList) dn2Var.d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = a.b;
            }
            if (context != null) {
                org.telegram.ui.ActionBar.e S = LaunchActivity.S();
                if (S != null) {
                    vsbVar = S.getResourceProvider();
                } else {
                    vsbVar = null;
                }
                yx0 yx0Var = y1d.c;
                if (yx0Var != null) {
                    yx0Var.dismiss();
                    y1d.c = null;
                }
                yx0 h = jm9.h(1, vsbVar, context, false);
                FrameLayout frameLayout = new FrameLayout(context);
                h.N = frameLayout;
                LinearLayout i2 = jm9.i(context, 1);
                frameLayout.addView(i2, rxe.e(-1, -1, 119));
                TextView b = r5f.b(context, 20.0f, zsb.j5, true, vsbVar);
                jm9.p(b, 17, null, 2131742497);
                i2.addView(b, rxe.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    uw3 f2 = yw3.f((String) arrayList.get(i3));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageDrawable(f2);
                    kr7.i(imageView);
                    int M = gl.M(80.0f);
                    int i4 = zsb.Fi;
                    ShapeDrawable K = zsb.K(M, zsb.p1(0.15f, zsb.v0(i4, vsbVar)));
                    ttb K2 = xtb.K(0.15f, i4);
                    imageView.setBackground(K);
                    xtb.j(imageView, K, K2, null, vsbVar);
                    if (i3 == 0) {
                        f = 0.0f;
                    } else {
                        f = 5.0f;
                    }
                    linearLayout.addView(imageView, rxe.k(f, 0.0f, 0.0f, 0.0f, 80, 80));
                }
                i2.addView(linearLayout, rxe.t(-2, -2, 49, 32, 12, 32, 12));
                o51 i5 = ksb.i(24, vsbVar, context, true);
                i5.setText(ue6.M0(2131742496, null));
                i2.addView(i5, rxe.t(-1, 48, 7, 12, 12, 12, 8));
                int i6 = zsb.a7;
                h.p0(i6);
                h.I(i6);
                y1d.c = h;
                h.show();
                i5.setOnClickListener(new zd(i5, i, h, (byte) 23));
            }
        }
    }

    @Override
    public final boolean q(yk3 yk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, t4c t4cVar) {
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
                ov1 ov1Var = (ov1) obj;
                PhotoViewer photoViewer = ((of8) obj3).b;
                if (arrayList.size() <= 1 && ((ti7) arrayList.get(0)).a != yfc.h(photoViewer.U).e() && charSequence == null) {
                    ti7 ti7Var = (ti7) arrayList.get(0);
                    long j3 = ti7Var.a;
                    Bundle l = et2.l("scrollToTopOnResume", true);
                    if (bh3.B(j3)) {
                        l.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (bh3.D(j3)) {
                        l.putLong("user_id", j3);
                    } else {
                        l.putLong("chat_id", -j3);
                    }
                    ov1 ov1Var2 = new ov1(l);
                    if (ti7Var.b != 0) {
                        qq4.a(ov1Var2, ti7Var);
                    }
                    if (((LaunchActivity) photoViewer.E).u0(ov1Var2, true, false)) {
                        ov1Var2.ac(arrayList2);
                    } else {
                        yk3Var.finishFragment();
                    }
                } else {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        long j4 = ((ti7) arrayList.get(i3)).a;
                        if (charSequence != null) {
                            j = j4;
                            kca.B(photoViewer.U).q0(ica.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j4;
                        }
                        kca.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    yk3Var.finishFragment();
                    if (ov1Var != null) {
                        ov1Var.h6();
                        UndoView undoView = ov1Var.N3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((ti7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                            }
                        }
                    }
                }
                return true;
            case 3:
                rv8 rv8Var = (rv8) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                yk3 yk3Var2 = (yk3) obj;
                long j5 = ((ti7) arrayList.get(0)).a;
                ProfileActivity profileActivity = rv8Var.b;
                TLRPC.Chat M0 = fg7.s1(ProfileActivity.s0(profileActivity)).M0(Long.valueOf(-j5));
                if (M0 != null && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
                    profileActivity.getMessagesController().I(M0, user, new bt0(rv8Var, j5, yk3Var2, (byte) 7));
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M02 = ue6.M0(2131754456, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M02;
                    if (M0 == null) {
                        str = "";
                    } else {
                        str = M0.title;
                    }
                    hdVar.U = gl.T2(ue6.a0("AddMembersAlertNamesText", null, 2131754392, lgc.r(user), str));
                    alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                    alertDialog$Builder.j(ue6.M0(2131754456, null), new xn1(rv8Var, j5, yk3Var, user, (byte) 8));
                    profileActivity.showDialog(hdVar);
                }
                return true;
            default:
                tza tzaVar = (tza) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                yk3 yk3Var3 = (yk3) obj;
                if (arrayList.isEmpty()) {
                    return false;
                }
                long j6 = ((ti7) arrayList.get(0)).a;
                Long l2 = (Long) dg2.e(tzaVar.a).r.get(tL_starGiftUnique.slug);
                if (l2 != null) {
                    j2 = l2.longValue();
                } else {
                    j2 = 0;
                }
                if (j2 != 0 && j2 != j6) {
                    ij.k0(tzaVar.getContext(), tzaVar.H0, tzaVar.a, tL_starGiftUnique, j2, new m59(tzaVar, j6, tL_starGiftUnique, yk3Var3, (byte) 4));
                    return true;
                }
                dg2.e(tzaVar.a).q(j6, new cub(null, tL_starGiftUnique.slug), null, true);
                yk3Var3.presentFragment(ov1.fa(j6), true);
                return true;
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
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
                mn9 mn9Var = (mn9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (mn9Var.a) {
                        case 0:
                            bn9 bn9Var = mn9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            bn9Var.a(trim, tL_inlineButtonTypeUrl);
                            return;
                        default:
                            bn9 bn9Var2 = mn9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            bn9Var2.a(trim, tL_inlineButtonTypeCopy);
                            return;
                    }
                }
                return;
            case 12:
                ofa ofaVar = (ofa) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) ofaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new ap7(ofaVar, tL_authorization, (byte) 23));
                ((yda) obj3).d.dismiss();
                return;
            case 13:
                coa coaVar = (coa) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((nab) obj2).F(arrayList);
                p31.b0(coaVar.y1).Q(2131624052, 36, ue6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                coaVar.E(false);
                return;
            case 16:
                ((veb) obj3).B0((teb) obj2, (Runnable) obj, true);
                return;
            case 17:
                f0 f0Var = (f0) obj3;
                if (zsb.j0(((g0) obj2).d, (xsb) obj, true)) {
                    zsb.r1(false, false);
                    ysb ysbVar = zsb.I;
                    if (f0Var.e.f == 1) {
                        z = true;
                    }
                    zsb.I1(ysbVar, z, -1, null);
                    return;
                }
                return;
            case 22:
                oyc oycVar = (oyc) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                if (oycVar.getParentLayout() != null && oycVar.getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (org.telegram.ui.ActionBar.e) oycVar.getParentLayout().getFragmentStack().get(oycVar.getParentLayout().getFragmentStack().size() - 2);
                } else {
                    eVar = null;
                }
                o58.a(cVar.a, new rb((byte) 7), null, null, null, new bp0(cVar, new vv9(oycVar, eVar, (byte) 23), (byte) 4), false, true, new k44((lj4) null, (v45) null));
                return;
            case 23:
                c cVar2 = (c) obj2;
                x01 g = hdVar.g(i, true, true);
                g.d();
                lyc lycVar = new lyc((oyc) obj3, g, (byte) 0);
                c.S("disable backup: getting phrase...");
                cVar2.F(false, true, false, new p(cVar2, lycVar, (o55) obj, (byte) 18));
                return;
            default:
                kzc kzcVar = (kzc) obj3;
                a52 a52Var = (a52) obj2;
                vh2 vh2Var = (vh2) obj;
                kzcVar.getClass();
                if (a52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -kzcVar.p0;
                    kzcVar.p0 = i3;
                    gl.B3(i3, a52Var, null);
                    return;
                }
                String trim3 = a52Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim3)) {
                    str = trim3;
                }
                kzcVar.h0 = str;
                kzcVar.i0 = !vh2Var.b();
                boolean isEmpty = TextUtils.isEmpty(kzcVar.h0);
                TextView textView = kzcVar.Q;
                if (isEmpty) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(kzcVar.h0);
                    kzcVar.Q.setVisibility(0);
                }
                kzcVar.D0();
                hdVar.dismiss();
                kzcVar.r0();
                return;
        }
    }

    @Override
    public final boolean s(yk3 yk3Var) {
        byte b = this.a;
        return false;
    }

    public u88(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void B0(int i, Drawable drawable) {
    }

    @Override
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
