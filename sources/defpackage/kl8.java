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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_resetAuthorization;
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
public final class kl8 implements NativeLifecycleLock.NativeCallable, ct7, aq3, ur9, f82, we, baa, jsc, gwb, b06, mad, vs7, e31, OnSuccessListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public kl8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override
    public final boolean J() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(String str) {
        en8 en8Var = (en8) this.b;
        jn8 jn8Var = en8Var.x;
        jn8Var.getStoriesController().q(jn8Var.f1, str, new n18(en8Var, (TL_stories.StoryItem) this.c, (cb3) this.d, (byte) 4));
    }

    @Override
    public final java.lang.Object apply(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kl8.apply(java.lang.Object):java.lang.Object");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        ly9 ly9Var = (ly9) this.b;
        nn0 nn0Var = (nn0) this.c;
        a52 a52Var = (a52) this.d;
        if (messageMedia != null && messageMedia.geo != null) {
            py9 py9Var = ly9Var.T.U3;
            if (py9Var != null) {
                py9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) nn0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            py9 py9Var2 = ly9Var.T.U3;
            if (py9Var2 != null) {
                py9Var2.h();
            }
            a52Var.V(true);
            ly9Var.T.post(new qx9(ly9Var, nn0Var, (byte) 0));
        }
    }

    @Override
    public final void c(nad nadVar) {
        String M0;
        r7d r7dVar = (r7d) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        oad oadVar = (oad) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            cn.r(r7dVar.V0);
            r7dVar.U0 = false;
            if (r7dVar.z0.isTouchExplorationEnabled()) {
                if (voIPService.isFrontFaceCamera()) {
                    M0 = xo6.M0(2131754726, null);
                } else {
                    M0 = xo6.M0(2131754725, null);
                }
                nadVar.announceForAccessibility(M0);
            }
            oadVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override
    public final void mo15call() {
        h61 h61Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    h61Var = null;
                } else {
                    try {
                        h61Var = new h61(obj2);
                    } catch (u61 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(h61Var);
                return;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new h61(new FailureResponse((Exception) obj2)));
                    return;
                } catch (u61 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                    return;
                }
        }
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((nka) this.b).U0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, float f) {
        d2b d2bVar = (d2b) this.b;
        bo9 bo9Var = (bo9) this.c;
        int[] iArr = (int[]) this.d;
        d2bVar.d(canvas, rectF, f);
        d2bVar.g(canvas, rectF, f);
        if (d2bVar.h) {
            d2bVar.c(canvas, rectF, f);
        } else {
            d2bVar.f(canvas, rectF, f);
        }
        if (bo9Var != null && bo9Var.e0 && bo9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            bo9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((fh2) this.c, (NativeInstance) this.d);
    }

    @Override
    public final void onSuccess(Object obj) {
        h8c h8cVar;
        float f;
        rq2 rq2Var = (rq2) this.b;
        Integer num = (Integer) obj;
        tk4.b("wear-auth: /answer delivered to " + ((String) rq2Var.e));
        ((f81) this.c).setLoading(false);
        int i = ((int[]) this.d)[0];
        ArrayList arrayList = (ArrayList) rq2Var.d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Context context = LaunchActivity.O1;
            if (context == null) {
                context = a.b;
            }
            if (context != null) {
                org.telegram.ui.ActionBar.e T = LaunchActivity.T();
                if (T != null) {
                    h8cVar = T.getResourceProvider();
                } else {
                    h8cVar = null;
                }
                i01 i01Var = lkd.c;
                if (i01Var != null) {
                    i01Var.dismiss();
                    lkd.c = null;
                }
                i01 h = dg9.h(1, h8cVar, context, false);
                FrameLayout frameLayout = new FrameLayout(context);
                h.Q = frameLayout;
                LinearLayout j = dg9.j(context, 1);
                frameLayout.addView(j, mgf.e(-1, -1, 119));
                TextView b = lpf.b(context, 20.0f, l8c.d5, true, h8cVar);
                dg9.q(b, 17, null, 2131742290);
                j.addView(b, mgf.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    q24 f2 = u24.f((String) arrayList.get(i2));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageDrawable(f2);
                    j38.i(imageView);
                    int M = cn.M(80.0f);
                    int i3 = l8c.xi;
                    ShapeDrawable I = l8c.I(M, l8c.q1(0.15f, l8c.u0(i3, h8cVar)));
                    j9c K = n9c.K(0.15f, i3);
                    imageView.setBackground(I);
                    n9c.j(imageView, I, K, null, h8cVar);
                    if (i2 == 0) {
                        f = 0.0f;
                    } else {
                        f = 5.0f;
                    }
                    linearLayout.addView(imageView, mgf.k(f, 0.0f, 0.0f, 0.0f, 80, 80));
                }
                j.addView(linearLayout, mgf.t(-2, -2, 49, 32, 12, 32, 12));
                f81 g = xyb.g(24, h8cVar, context, true);
                g.setText(xo6.M0(2131742289, null));
                j.addView(g, mgf.t(-1, 48, 7, 12, 12, 12, 8));
                int i4 = l8c.U6;
                h.p0(i4);
                h.H(i4);
                lkd.c = h;
                h.show();
                g.setOnClickListener(new wf(g, i, h, (byte) 23));
            }
        }
    }

    @Override
    public final void p(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        d8d.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        int i;
        sbc sbcVar = (sbc) this.b;
        bj2 bj2Var = (bj2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        zz5 o = imageReceiver.o();
        if (z && o != null && (bitmap = o.c) != null) {
            Drawable drawable = bj2Var.b;
            if (drawable instanceof dv7) {
                dv7 dv7Var = (dv7) drawable;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
                if (wallPaperSettings != null && wallPaperSettings.intensity < 0) {
                    i = -100;
                } else {
                    i = 100;
                }
                dv7Var.v(i, sbc.f(bitmap));
                dv7Var.w(sbcVar.P);
                sbcVar.invalidate();
            }
        }
    }

    @Override
    public final boolean t(gq3 gq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, qkc qkcVar) {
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
                yx1 yx1Var = (yx1) obj;
                PhotoViewer photoViewer = ((ds8) obj3).b;
                if (arrayList.size() <= 1 && ((dt7) arrayList.get(0)).a != hwc.h(photoViewer.X).e() && charSequence == null) {
                    dt7 dt7Var = (dt7) arrayList.get(0);
                    long j3 = dt7Var.a;
                    Bundle m = ax2.m("scrollToTopOnResume", true);
                    if (km3.B(j3)) {
                        m.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (km3.D(j3)) {
                        m.putLong("user_id", j3);
                    } else {
                        m.putLong("chat_id", -j3);
                    }
                    yx1 yx1Var2 = new yx1(m);
                    if (dt7Var.b != 0) {
                        px4.a(yx1Var2, dt7Var);
                    }
                    if (((LaunchActivity) photoViewer.H).v0(yx1Var2, true, false)) {
                        yx1Var2.nc(arrayList2);
                    } else {
                        gq3Var.finishFragment();
                    }
                } else {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        long j4 = ((dt7) arrayList.get(i3)).a;
                        if (charSequence != null) {
                            j = j4;
                            eqa.B(photoViewer.X).q0(cqa.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j4;
                        }
                        eqa.B(photoViewer.X).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    gq3Var.finishFragment();
                    if (yx1Var != null) {
                        yx1Var.o6();
                        UndoView undoView = yx1Var.R3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((dt7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                            }
                        }
                    }
                }
                return true;
            case 3:
                k89 k89Var = (k89) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                gq3 gq3Var2 = (gq3) obj;
                long j5 = ((dt7) arrayList.get(0)).a;
                ProfileActivity profileActivity = k89Var.b;
                TLRPC.Chat N0 = pq7.v1(ProfileActivity.F0(profileActivity)).N0(Long.valueOf(-j5));
                if (N0 != null && (N0.creator || ((tL_chatAdminRights = N0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
                    profileActivity.getMessagesController().I(N0, user, new mv0(k89Var, j5, gq3Var2, (byte) 7));
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                    String M0 = xo6.M0(2131754456, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    if (N0 == null) {
                        str = "";
                    } else {
                        str = N0.title;
                    }
                    efVar.X = cn.W2(xo6.a0("AddMembersAlertNamesText", null, 2131754392, uwc.r(user), str));
                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                    alertDialog$Builder.j(xo6.M0(2131754456, null), new vq1(k89Var, j5, gq3Var, user, (byte) 8));
                    profileActivity.showDialog(efVar);
                }
                return true;
            default:
                meb mebVar = (meb) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                gq3 gq3Var3 = (gq3) obj;
                if (arrayList.isEmpty()) {
                    return false;
                }
                long j6 = ((dt7) arrayList.get(0)).a;
                Long l = (Long) oj2.e(mebVar.a).r.get(tL_starGiftUnique.slug);
                if (l != null) {
                    j2 = l.longValue();
                } else {
                    j2 = 0;
                }
                if (j2 != 0 && j2 != j6) {
                    el.k0(mebVar.getContext(), mebVar.K0, mebVar.a, tL_starGiftUnique, j2, new ti9(mebVar, j6, tL_starGiftUnique, gq3Var3, (byte) 4));
                    return true;
                }
                oj2.e(mebVar.a).q(j6, new s9c(null, tL_starGiftUnique.slug), null, true);
                gq3Var3.presentFragment(yx1.na(j6), true);
                return true;
        }
    }

    @Override
    public final boolean v(gq3 gq3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void y(ef efVar, int i) {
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
                j0a j0aVar = (j0a) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (j0aVar.a) {
                        case 0:
                            yz9 yz9Var = j0aVar.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            yz9Var.a(trim, tL_inlineButtonTypeUrl);
                            return;
                        default:
                            yz9 yz9Var2 = j0aVar.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            yz9Var2.a(trim, tL_inlineButtonTypeCopy);
                            return;
                    }
                }
                return;
            case 12:
                qta qtaVar = (qta) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TLMethod_account_resetAuthorization tLMethod_account_resetAuthorization = new TLMethod_account_resetAuthorization();
                tLMethod_account_resetAuthorization.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) qtaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_resetAuthorization, new al7(qtaVar, tL_authorization, (byte) 25));
                ((asa) obj3).d.dismiss();
                return;
            case 13:
                a2b a2bVar = (a2b) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((gpb) obj2).F(arrayList);
                d61.b0(a2bVar.k1).Q(2131624068, 36, xo6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                a2bVar.E(false);
                return;
            case 16:
                ((wtb) obj3).C0((utb) obj2, (Runnable) obj, true);
                return;
            case 17:
                f0 f0Var = (f0) obj3;
                if (l8c.i0(((g0) obj2).d, (j8c) obj, true)) {
                    l8c.s1(false, false);
                    k8c k8cVar = l8c.I;
                    if (f0Var.e.f == 1) {
                        z = true;
                    }
                    l8c.K1(k8cVar, z, -1, null);
                    return;
                }
                return;
            case 22:
                wgd wgdVar = (wgd) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                if (wgdVar.getParentLayout() != null && wgdVar.getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (org.telegram.ui.ActionBar.e) wgdVar.getParentLayout().getFragmentStack().get(wgdVar.getParentLayout().getFragmentStack().size() - 2);
                } else {
                    eVar = null;
                }
                ei8.a(cVar.a, new vb((byte) 7), null, null, null, new pr0(cVar, new scd(wgdVar, eVar, (byte) 2), (byte) 4), false, true, new da4((rb5) null, (be5) null));
                return;
            case 23:
                c cVar2 = (c) obj2;
                l31 h = efVar.h(i, true, true);
                h.d();
                tgd tgdVar = new tgd((wgd) obj3, h, (byte) 0);
                c.V("disable backup: getting phrase...");
                cVar2.H(false, true, false, new o(cVar2, tgdVar, (ve5) obj, (byte) 18));
                return;
            default:
                thd thdVar = (thd) obj3;
                r72 r72Var = (r72) obj2;
                jl2 jl2Var = (jl2) obj;
                thdVar.getClass();
                if (r72Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -thdVar.s0;
                    thdVar.s0 = i3;
                    cn.E3(i3, r72Var, null);
                    return;
                }
                String trim3 = r72Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim3)) {
                    str = trim3;
                }
                thdVar.k0 = str;
                thdVar.l0 = !jl2Var.b();
                boolean isEmpty = TextUtils.isEmpty(thdVar.k0);
                TextView textView = thdVar.T;
                if (isEmpty) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(thdVar.k0);
                    thdVar.T.setVisibility(0);
                }
                thdVar.M0();
                efVar.dismiss();
                thdVar.A0();
                return;
        }
    }

    public kl8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }

    @Override
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
