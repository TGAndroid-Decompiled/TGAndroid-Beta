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
public final class ed8 implements NativeLifecycleLock.NativeCallable, xl7, im3, dj9, g62, vd, y0a, jhc, imb, xt5, mxc, ql7, o11, OnSuccessListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ed8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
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
        ze8 ze8Var = (ze8) this.b;
        ef8 ef8Var = ze8Var.x;
        ef8Var.getStoriesController().q(ef8Var.c1, str, new xt7(ze8Var, (TL_stories.StoryItem) this.c, (s83) this.d, (byte) 4));
    }

    @Override
    public final java.lang.Object apply(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed8.apply(java.lang.Object):java.lang.Object");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        tp9 tp9Var = (tp9) this.b;
        wl0 wl0Var = (wl0) this.c;
        b32 b32Var = (b32) this.d;
        if (messageMedia != null && messageMedia.geo != null) {
            xp9 xp9Var = tp9Var.Q.S3;
            if (xp9Var != null) {
                xp9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) wl0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            xp9 xp9Var2 = tp9Var.Q.S3;
            if (xp9Var2 != null) {
                xp9Var2.h();
            }
            b32Var.W(true);
            tp9Var.Q.post(new zo9(tp9Var, wl0Var, (byte) 0));
        }
    }

    @Override
    public final void c(nxc nxcVar) {
        String M0;
        wuc wucVar = (wuc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        oxc oxcVar = (oxc) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            bm.r(wucVar.S0);
            wucVar.R0 = false;
            if (wucVar.w0.isTouchExplorationEnabled()) {
                if (voIPService.isFrontFaceCamera()) {
                    M0 = hi6.M0(2131754726, null);
                } else {
                    M0 = hi6.M0(2131754725, null);
                }
                nxcVar.announceForAccessibility(M0);
            }
            oxcVar.d(2, !voIPService.isFrontFaceCamera(), false);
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
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((aba) this.b).T0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void m(Canvas canvas, RectF rectF, float f) {
        tsa tsaVar = (tsa) this.b;
        kf9 kf9Var = (kf9) this.c;
        int[] iArr = (int[]) this.d;
        tsaVar.c(canvas, rectF, f);
        tsaVar.f(canvas, rectF, f);
        if (tsaVar.h) {
            tsaVar.b(canvas, rectF, f);
        } else {
            tsaVar.e(canvas, rectF, f);
        }
        if (kf9Var != null && kf9Var.b0 && kf9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            kf9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void n(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        hvc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override
    public final void o(de deVar, int i) {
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
                rr9 rr9Var = (rr9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (rr9Var.a) {
                        case 0:
                            gr9 gr9Var = rr9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            gr9Var.a(trim, tL_inlineButtonTypeUrl);
                            return;
                        default:
                            gr9 gr9Var2 = rr9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            gr9Var2.a(trim, tL_inlineButtonTypeCopy);
                            return;
                    }
                }
                return;
            case 12:
                aka akaVar = (aka) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) akaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new cs7(akaVar, tL_authorization, (byte) 22));
                ((jia) obj3).d.dismiss();
                return;
            case 13:
                qsa qsaVar = (qsa) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((ofb) obj2).F(arrayList);
                m41.b0(qsaVar.y1).Q(2131624053, 36, hi6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                qsaVar.F(false);
                return;
            case 16:
                ((yjb) obj3).B0((wjb) obj2, (Runnable) obj, true);
                return;
            case 17:
                f0 f0Var = (f0) obj3;
                if (cyb.h0(((g0) obj2).d, (ayb) obj, true)) {
                    cyb.r1(false, false);
                    byb bybVar = cyb.I;
                    if (f0Var.e.f == 1) {
                        z = true;
                    }
                    cyb.J1(bybVar, z, -1, null);
                    return;
                }
                return;
            case 22:
                x3d x3dVar = (x3d) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                if (x3dVar.getParentLayout() != null && x3dVar.getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (org.telegram.ui.ActionBar.e) x3dVar.getParentLayout().getFragmentStack().get(x3dVar.getParentLayout().getFragmentStack().size() - 2);
                } else {
                    eVar = null;
                }
                y98.a(cVar.a, new vb((byte) 7), null, null, null, new zp0(cVar, new to9(x3dVar, eVar, (byte) 26), (byte) 4), false, true, new c64((kl4) null, (b85) null));
                return;
            case 23:
                c cVar2 = (c) obj2;
                u11 h = deVar.h(i, true, true);
                h.d();
                u3d u3dVar = new u3d((x3d) obj3, h, (byte) 0);
                c.S("disable backup: getting phrase...");
                cVar2.F(false, true, false, new p(cVar2, u3dVar, (v85) obj, (byte) 18));
                return;
            default:
                t4d t4dVar = (t4d) obj3;
                s52 s52Var = (s52) obj2;
                dj2 dj2Var = (dj2) obj;
                t4dVar.getClass();
                if (s52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -t4dVar.p0;
                    t4dVar.p0 = i3;
                    bm.D3(i3, s52Var, null);
                    return;
                }
                String trim3 = s52Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim3)) {
                    str = trim3;
                }
                t4dVar.h0 = str;
                t4dVar.i0 = !dj2Var.b();
                boolean isEmpty = TextUtils.isEmpty(t4dVar.h0);
                TextView textView = t4dVar.Q;
                if (isEmpty) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(t4dVar.h0);
                    t4dVar.Q.setVisibility(0);
                }
                t4dVar.F0();
                deVar.dismiss();
                t4dVar.t0();
                return;
        }
    }

    @Override
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((ze2) this.c, (NativeInstance) this.d);
    }

    @Override
    public final void onSuccess(Object obj) {
        yxb yxbVar;
        float f;
        mo2 mo2Var = (mo2) this.b;
        Integer num = (Integer) obj;
        bg4.b("wear-auth: /answer delivered to " + ((String) mo2Var.e));
        ((o61) this.c).setLoading(false);
        int i = ((int[]) this.d)[0];
        ArrayList arrayList = (ArrayList) mo2Var.d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Context context = LaunchActivity.I1;
            if (context == null) {
                context = a.b;
            }
            if (context != null) {
                org.telegram.ui.ActionBar.e S = LaunchActivity.S();
                if (S != null) {
                    yxbVar = S.getResourceProvider();
                } else {
                    yxbVar = null;
                }
                vy0 vy0Var = m7d.c;
                if (vy0Var != null) {
                    vy0Var.dismiss();
                    m7d.c = null;
                }
                vy0 g = ps9.g(1, yxbVar, context, false);
                FrameLayout frameLayout = new FrameLayout(context);
                g.N = frameLayout;
                LinearLayout i2 = ps9.i(context, 1);
                frameLayout.addView(i2, h3f.e(-1, -1, 119));
                TextView b = kbf.b(context, 20.0f, cyb.d5, true, yxbVar);
                ps9.p(b, 17, null, 2131742404);
                i2.addView(b, h3f.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    my3 f2 = qy3.f((String) arrayList.get(i3));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageDrawable(f2);
                    rv7.i(imageView);
                    int M = bm.M(80.0f);
                    int i4 = cyb.xi;
                    ShapeDrawable H = cyb.H(M, cyb.p1(0.15f, cyb.u0(i4, yxbVar)));
                    azb K = ezb.K(0.15f, i4);
                    imageView.setBackground(H);
                    ezb.j(imageView, H, K, null, yxbVar);
                    if (i3 == 0) {
                        f = 0.0f;
                    } else {
                        f = 5.0f;
                    }
                    linearLayout.addView(imageView, h3f.k(f, 0.0f, 0.0f, 0.0f, 80, 80));
                }
                i2.addView(linearLayout, h3f.t(-2, -2, 49, 32, 12, 32, 12));
                o61 i5 = j4c.i(24, yxbVar, context, true);
                i5.setText(hi6.M0(2131742403, null));
                i2.addView(i5, h3f.t(-1, 48, 7, 12, 12, 12, 8));
                int i6 = cyb.U6;
                g.p0(i6);
                g.I(i6);
                m7d.c = g;
                g.show();
                i5.setOnClickListener(new ue(i5, i, g, (byte) 23));
            }
        }
    }

    @Override
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z9c z9cVar) {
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
                PhotoViewer photoViewer = ((wj8) obj3).b;
                if (arrayList.size() <= 1 && ((yl7) arrayList.get(0)).a != dlc.h(photoViewer.U).e() && charSequence == null) {
                    yl7 yl7Var = (yl7) arrayList.get(0);
                    long j3 = yl7Var.a;
                    Bundle j4 = zu2.j("scrollToTopOnResume", true);
                    if (si3.B(j3)) {
                        j4.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (si3.D(j3)) {
                        j4.putLong("user_id", j3);
                    } else {
                        j4.putLong("chat_id", -j3);
                    }
                    gw1 gw1Var2 = new gw1(j4);
                    if (yl7Var.b != 0) {
                        os4.a(gw1Var2, yl7Var);
                    }
                    if (((LaunchActivity) photoViewer.E).u0(gw1Var2, true, false)) {
                        gw1Var2.bc(arrayList2);
                    } else {
                        om3Var.finishFragment();
                    }
                } else {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        long j5 = ((yl7) arrayList.get(i3)).a;
                        if (charSequence != null) {
                            j = j5;
                            qga.B(photoViewer.U).q0(oga.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j5;
                        }
                        qga.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    om3Var.finishFragment();
                    if (gw1Var != null) {
                        gw1Var.h6();
                        UndoView undoView = gw1Var.N3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((yl7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                            }
                        }
                    }
                }
                return true;
            case 3:
                f09 f09Var = (f09) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                om3 om3Var2 = (om3) obj;
                long j6 = ((yl7) arrayList.get(0)).a;
                ProfileActivity profileActivity = f09Var.b;
                TLRPC.Chat M0 = lj7.s1(ProfileActivity.y0(profileActivity)).M0(Long.valueOf(-j6));
                if (M0 != null && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
                    profileActivity.getMessagesController().I(M0, user, new yt0(f09Var, j6, om3Var2, (byte) 7));
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M02 = hi6.M0(2131754456, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M02;
                    if (M0 == null) {
                        str = "";
                    } else {
                        str = M0.title;
                    }
                    deVar.U = bm.V2(hi6.a0("AddMembersAlertNamesText", null, 2131754392, rlc.r(user), str));
                    alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                    alertDialog$Builder.j(hi6.M0(2131754456, null), new fp1(f09Var, j6, om3Var, user, (byte) 8));
                    profileActivity.showDialog(deVar);
                }
                return true;
            default:
                s4b s4bVar = (s4b) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                om3 om3Var3 = (om3) obj;
                if (arrayList.isEmpty()) {
                    return false;
                }
                long j7 = ((yl7) arrayList.get(0)).a;
                Long l = (Long) hh2.e(s4bVar.a).r.get(tL_starGiftUnique.slug);
                if (l != null) {
                    j2 = l.longValue();
                } else {
                    j2 = 0;
                }
                if (j2 != 0 && j2 != j7) {
                    dk.k0(s4bVar.getContext(), s4bVar.H0, s4bVar.a, tL_starGiftUnique, j2, new ba9(s4bVar, j7, tL_starGiftUnique, om3Var3, (byte) 4));
                    return true;
                }
                hh2.e(s4bVar.a).q(j7, new jzb(null, tL_starGiftUnique.slug), null, true);
                om3Var3.presentFragment(gw1.da(j7), true);
                return true;
        }
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        int i;
        h1c h1cVar = (h1c) this.b;
        ug2 ug2Var = (ug2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        vt5 p = imageReceiver.p();
        if (z && p != null && (bitmap = p.c) != null) {
            Drawable drawable = ug2Var.b;
            if (drawable instanceof xn7) {
                xn7 xn7Var = (xn7) drawable;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
                if (wallPaperSettings != null && wallPaperSettings.intensity < 0) {
                    i = -100;
                } else {
                    i = 100;
                }
                xn7Var.v(i, h1c.f(bitmap));
                xn7Var.w(h1cVar.M);
                h1cVar.invalidate();
            }
        }
    }

    @Override
    public final boolean v(om3 om3Var) {
        byte b = this.a;
        return false;
    }

    public ed8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override
    public final void x(int i, Drawable drawable) {
    }

    @Override
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
