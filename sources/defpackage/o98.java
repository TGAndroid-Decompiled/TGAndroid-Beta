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
public final class o98 implements NativeLifecycleLock.NativeCallable, nj7, ll3, of9, a62, md, lx9, bdc, cib, ir5, ftc, gj7, d11, OnSuccessListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public o98(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        int i;
        xwb xwbVar = (xwb) this.b;
        dg2 dg2Var = (dg2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        gr5 p = imageReceiver.p();
        if (z && p != null && (bitmap = p.c) != null) {
            Drawable drawable = dg2Var.b;
            if (drawable instanceof nl7) {
                nl7 nl7Var = (nl7) drawable;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
                if (wallPaperSettings != null && wallPaperSettings.intensity < 0) {
                    i = -100;
                } else {
                    i = 100;
                }
                nl7Var.u(i, xwb.f(bitmap));
                nl7Var.v(xwbVar.M);
                xwbVar.invalidate();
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
        ib8 ib8Var = (ib8) this.b;
        ob8 ob8Var = ib8Var.x;
        ob8Var.getStoriesController().q(ob8Var.v1, str, new cr7(ib8Var, (TL_stories.StoryItem) this.c, (w73) this.d, (byte) 4));
    }

    @Override
    public final java.lang.Object apply(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o98.apply(java.lang.Object):java.lang.Object");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        hm9 hm9Var = (hm9) this.b;
        jl0 jl0Var = (jl0) this.c;
        w22 w22Var = (w22) this.d;
        if (messageMedia != null && messageMedia.geo != null) {
            lm9 lm9Var = hm9Var.Q.R3;
            if (lm9Var != null) {
                lm9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) jl0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            lm9 lm9Var2 = hm9Var.Q.R3;
            if (lm9Var2 != null) {
                lm9Var2.h();
            }
            w22Var.W(true);
            hm9Var.Q.post(new ol9(hm9Var, jl0Var, (byte) 0));
        }
    }

    @Override
    public final void c(gtc gtcVar) {
        String M0;
        qqc qqcVar = (qqc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        htc htcVar = (htc) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            ol.r(qqcVar.S0);
            qqcVar.R0 = false;
            if (qqcVar.w0.isTouchExplorationEnabled()) {
                if (voIPService.isFrontFaceCamera()) {
                    M0 = pf6.M0(2131754726, null);
                } else {
                    M0 = pf6.M0(2131754725, null);
                }
                gtcVar.announceForAccessibility(M0);
            }
            htcVar.d(2, !voIPService.isFrontFaceCamera(), false);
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
        ((n7a) this.b).T0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void i(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        brc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override
    public final void l(Canvas canvas, RectF rectF, float f) {
        yoa yoaVar = (yoa) this.b;
        tb9 tb9Var = (tb9) this.c;
        int[] iArr = (int[]) this.d;
        yoaVar.c(canvas, rectF, f);
        yoaVar.f(canvas, rectF, f);
        if (yoaVar.h) {
            yoaVar.b(canvas, rectF, f);
        } else {
            yoaVar.e(canvas, rectF, f);
        }
        if (tb9Var != null && tb9Var.b0 && tb9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            tb9Var.draw(canvas);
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
                go9 go9Var = (go9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (go9Var.a) {
                        case 0:
                            vn9 vn9Var = go9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            vn9Var.a(trim, tL_inlineButtonTypeUrl);
                            return;
                        default:
                            vn9 vn9Var2 = go9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            vn9Var2.a(trim, tL_inlineButtonTypeCopy);
                            return;
                    }
                }
                return;
            case 12:
                hga hgaVar = (hga) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) hgaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new rp7(hgaVar, tL_authorization, (byte) 23));
                ((rea) obj3).d.dismiss();
                return;
            case 13:
                uoa uoaVar = (uoa) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((kbb) obj2).F(arrayList);
                b41.b0(uoaVar.y1).Q(2131624052, 36, pf6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                uoaVar.E(false);
                return;
            case 16:
                ((sfb) obj3).B0((qfb) obj2, (Runnable) obj, true);
                return;
            case 17:
                f0 f0Var = (f0) obj3;
                if (xtb.j0(((g0) obj2).d, (vtb) obj, true)) {
                    xtb.r1(false, false);
                    wtb wtbVar = xtb.I;
                    if (f0Var.e.f == 1) {
                        z = true;
                    }
                    xtb.I1(wtbVar, z, -1, null);
                    return;
                }
                return;
            case 22:
                nzc nzcVar = (nzc) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                if (nzcVar.getParentLayout() != null && nzcVar.getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (org.telegram.ui.ActionBar.e) nzcVar.getParentLayout().getFragmentStack().get(nzcVar.getParentLayout().getFragmentStack().size() - 2);
                } else {
                    eVar = null;
                }
                i68.a(cVar.a, new sb((byte) 7), null, null, null, new np0(cVar, new pw9(nzcVar, eVar, (byte) 23), (byte) 4), false, true, new f54((vl4) null, (q55) null));
                return;
            case 23:
                c cVar2 = (c) obj2;
                j11 g = pdVar.g(i, true, true);
                g.d();
                kzc kzcVar = new kzc((nzc) obj3, g, (byte) 0);
                c.S("disable backup: getting phrase...");
                cVar2.F(false, true, false, new p(cVar2, kzcVar, (j65) obj, (byte) 18));
                return;
            default:
                k0d k0dVar = (k0d) obj3;
                n52 n52Var = (n52) obj2;
                ii2 ii2Var = (ii2) obj;
                k0dVar.getClass();
                if (n52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -k0dVar.p0;
                    k0dVar.p0 = i3;
                    ol.B3(i3, n52Var, null);
                    return;
                }
                String trim3 = n52Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim3)) {
                    str = trim3;
                }
                k0dVar.h0 = str;
                k0dVar.i0 = !ii2Var.b();
                boolean isEmpty = TextUtils.isEmpty(k0dVar.h0);
                TextView textView = k0dVar.Q;
                if (isEmpty) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(k0dVar.h0);
                    k0dVar.Q.setVisibility(0);
                }
                k0dVar.E0();
                pdVar.dismiss();
                k0dVar.s0();
                return;
        }
    }

    @Override
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((le2) this.c, (NativeInstance) this.d);
    }

    @Override
    public final void onSuccess(Object obj) {
        stb stbVar;
        float f;
        rn2 rn2Var = (rn2) this.b;
        Integer num = (Integer) obj;
        ve4.b("wear-auth: /answer delivered to " + ((String) rn2Var.e));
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
                    stbVar = S.getResourceProvider();
                } else {
                    stbVar = null;
                }
                ky0 ky0Var = b3d.c;
                if (ky0Var != null) {
                    ky0Var.dismiss();
                    b3d.c = null;
                }
                ky0 h = dn9.h(1, stbVar, context, false);
                FrameLayout frameLayout = new FrameLayout(context);
                h.N = frameLayout;
                LinearLayout j = dn9.j(context, 1);
                frameLayout.addView(j, tye.e(-1, -1, 119));
                TextView b = u6f.b(context, 20.0f, xtb.j5, true, stbVar);
                dn9.q(b, 17, null, 2131742491);
                j.addView(b, tye.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ox3 f2 = sx3.f((String) arrayList.get(i2));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageDrawable(f2);
                    es7.i(imageView);
                    int M = ol.M(80.0f);
                    int i3 = xtb.Fi;
                    ShapeDrawable K = xtb.K(M, xtb.p1(0.15f, xtb.v0(i3, stbVar)));
                    rub K2 = vub.K(0.15f, i3);
                    imageView.setBackground(K);
                    vub.j(imageView, K, K2, null, stbVar);
                    if (i2 == 0) {
                        f = 0.0f;
                    } else {
                        f = 5.0f;
                    }
                    linearLayout.addView(imageView, tye.k(f, 0.0f, 0.0f, 0.0f, 80, 80));
                }
                j.addView(linearLayout, tye.t(-2, -2, 49, 32, 12, 32, 12));
                a61 i4 = utb.i(24, stbVar, context, true);
                i4.setText(pf6.M0(2131742490, null));
                j.addView(i4, tye.t(-1, 48, 7, 12, 12, 12, 8));
                int i5 = xtb.a7;
                h.p0(i5);
                h.I(i5);
                b3d.c = h;
                h.show();
                i4.setOnClickListener(new he(i4, i, h, (byte) 23));
            }
        }
    }

    @Override
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r5c r5cVar) {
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
                PhotoViewer photoViewer = ((ig8) obj3).b;
                if (arrayList.size() <= 1 && ((oj7) arrayList.get(0)).a != ygc.h(photoViewer.U).e() && charSequence == null) {
                    oj7 oj7Var = (oj7) arrayList.get(0);
                    long j3 = oj7Var.a;
                    Bundle l = wt2.l("scrollToTopOnResume", true);
                    if (uh3.B(j3)) {
                        l.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (uh3.D(j3)) {
                        l.putLong("user_id", j3);
                    } else {
                        l.putLong("chat_id", -j3);
                    }
                    bw1 bw1Var2 = new bw1(l);
                    if (oj7Var.b != 0) {
                        kr4.a(bw1Var2, oj7Var);
                    }
                    if (((LaunchActivity) photoViewer.E).u0(bw1Var2, true, false)) {
                        bw1Var2.cc(arrayList2);
                    } else {
                        rl3Var.finishFragment();
                    }
                } else {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        long j4 = ((oj7) arrayList.get(i3)).a;
                        if (charSequence != null) {
                            j = j4;
                            dda.B(photoViewer.U).q0(bda.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j4;
                        }
                        dda.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    rl3Var.finishFragment();
                    if (bw1Var != null) {
                        bw1Var.i6();
                        UndoView undoView = bw1Var.N3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((oj7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                            }
                        }
                    }
                }
                return true;
            case 3:
                mw8 mw8Var = (mw8) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                rl3 rl3Var2 = (rl3) obj;
                long j5 = ((oj7) arrayList.get(0)).a;
                ProfileActivity profileActivity = mw8Var.b;
                TLRPC.Chat M0 = zg7.s1(ProfileActivity.t0(profileActivity)).M0(Long.valueOf(-j5));
                if (M0 != null && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
                    profileActivity.getMessagesController().I(M0, user, new nt0(mw8Var, j5, rl3Var2, (byte) 7));
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M02 = pf6.M0(2131754456, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M02;
                    if (M0 == null) {
                        str = "";
                    } else {
                        str = M0.title;
                    }
                    pdVar.U = ol.T2(pf6.a0("AddMembersAlertNamesText", null, 2131754392, mhc.r(user), str));
                    alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                    alertDialog$Builder.j(pf6.M0(2131754456, null), new ko1(mw8Var, j5, rl3Var, user, (byte) 8));
                    profileActivity.showDialog(pdVar);
                }
                return true;
            default:
                q0b q0bVar = (q0b) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                rl3 rl3Var3 = (rl3) obj;
                if (arrayList.isEmpty()) {
                    return false;
                }
                long j6 = ((oj7) arrayList.get(0)).a;
                Long l2 = (Long) qg2.e(q0bVar.a).r.get(tL_starGiftUnique.slug);
                if (l2 != null) {
                    j2 = l2.longValue();
                } else {
                    j2 = 0;
                }
                if (j2 != 0 && j2 != j6) {
                    qj.k0(q0bVar.getContext(), q0bVar.H0, q0bVar.a, tL_starGiftUnique, j2, new j69(q0bVar, j6, tL_starGiftUnique, rl3Var3, (byte) 4));
                    return true;
                }
                qg2.e(q0bVar.a).q(j6, new avb(null, tL_starGiftUnique.slug), null, true);
                rl3Var3.presentFragment(bw1.ga(j6), true);
                return true;
        }
    }

    @Override
    public final boolean t(rl3 rl3Var) {
        byte b = this.a;
        return false;
    }

    public o98(Object obj, Object obj2, Object obj3, byte b) {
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
