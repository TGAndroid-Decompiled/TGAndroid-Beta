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
public final class n68 implements NativeLifecycleLock.NativeCallable, pg7, xj3, mc9, w42, ed, ku9, s9c, xeb, no5, vpc, jg7, g01, OnSuccessListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public n68(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override
    public final void A(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        e eVar = (e) this.c;
        pnc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override
    public final boolean E() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(String str) {
        h88 h88Var = (h88) this.b;
        m88 m88Var = h88Var.x;
        m88Var.getStoriesController().q(m88Var.l1, str, new uu7(h88Var, (TL_stories.StoryItem) this.c, (g63) this.d, (byte) 3));
    }

    @Override
    public final java.lang.Object apply(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n68.apply(java.lang.Object):java.lang.Object");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        gj9 gj9Var = (gj9) this.b;
        mk0 mk0Var = (mk0) this.c;
        s12 s12Var = (s12) this.d;
        if (messageMedia != null && messageMedia.geo != null) {
            kj9 kj9Var = gj9Var.Q.R3;
            if (kj9Var != null) {
                kj9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) mk0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            kj9 kj9Var2 = gj9Var.Q.R3;
            if (kj9Var2 != null) {
                kj9Var2.h();
            }
            s12Var.a(true);
            gj9Var.Q.post(new ni9(gj9Var, mk0Var, (byte) 0));
        }
    }

    @Override
    public final void c(wpc wpcVar) {
        String M0;
        enc encVar = (enc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        xpc xpcVar = (xpc) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            gl.r(encVar.S0);
            encVar.R0 = false;
            if (encVar.w0.isTouchExplorationEnabled()) {
                if (voIPService.isFrontFaceCamera()) {
                    M0 = sc6.M0(2131754726, null);
                } else {
                    M0 = sc6.M0(2131754725, null);
                }
                wpcVar.announceForAccessibility(M0);
            }
            xpcVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override
    public final void mo15call() {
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
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((m4a) this.b).Z0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void m(Canvas canvas, RectF rectF, float f) {
        vla vlaVar = (vla) this.b;
        s89 s89Var = (s89) this.c;
        int[] iArr = (int[]) this.d;
        vlaVar.c(canvas, rectF, f);
        vlaVar.f(canvas, rectF, f);
        if (vlaVar.h) {
            vlaVar.b(canvas, rectF, f);
        } else {
            vlaVar.e(canvas, rectF, f);
        }
        if (s89Var != null && s89Var.b0 && s89Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            s89Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((dd2) this.c, (NativeInstance) this.d);
    }

    @Override
    public final void onSuccess(Object obj) {
        kqb kqbVar;
        float f;
        jm2 jm2Var = (jm2) this.b;
        Integer num = (Integer) obj;
        yc4.b("wear-auth: /answer delivered to " + ((String) jm2Var.e));
        ((d51) this.c).setLoading(false);
        int i = ((int[]) this.d)[0];
        ArrayList arrayList = (ArrayList) jm2Var.d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = a.b;
            }
            if (context != null) {
                e S = LaunchActivity.S();
                if (S != null) {
                    kqbVar = S.getResourceProvider();
                } else {
                    kqbVar = null;
                }
                nx0 nx0Var = izc.c;
                if (nx0Var != null) {
                    nx0Var.dismiss();
                    izc.c = null;
                }
                nx0 h = ck9.h(1, kqbVar, context, false);
                FrameLayout frameLayout = new FrameLayout(context);
                h.O = frameLayout;
                LinearLayout j = ck9.j(context, 1);
                frameLayout.addView(j, que.e(-1, -1, 119));
                TextView b = y2f.b(context, 20.0f, pqb.j5, true, kqbVar);
                ck9.q(b, 17, null, 2131742570);
                j.addView(b, que.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    uv3 f2 = yv3.f((String) arrayList.get(i2));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageDrawable(f2);
                    ep7.i(imageView);
                    int M = gl.M(80.0f);
                    int i3 = pqb.Fi;
                    ShapeDrawable K = pqb.K(M, pqb.p1(0.15f, pqb.v0(i3, kqbVar)));
                    jrb K2 = nrb.K(0.15f, i3);
                    imageView.setBackground(K);
                    nrb.j(imageView, K, K2, null, kqbVar);
                    if (i2 == 0) {
                        f = 0.0f;
                    } else {
                        f = 5.0f;
                    }
                    linearLayout.addView(imageView, que.k(f, 0.0f, 0.0f, 0.0f, 80, 80));
                }
                j.addView(linearLayout, que.t(-2, -2, 49, 32, 12, 32, 12));
                d51 i4 = mqb.i(24, kqbVar, context, true);
                i4.setText(sc6.M0(2131742569, null));
                j.addView(i4, que.t(-1, 48, 7, 12, 12, 12, 8));
                int i5 = pqb.a7;
                h.t0(i5);
                h.L(i5);
                izc.c = h;
                h.show();
                i4.setOnClickListener(new zd(i4, i, h, (byte) 22));
            }
        }
    }

    @Override
    public final boolean q(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, k2c k2cVar) {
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
                PhotoViewer photoViewer = ((fd8) obj3).b;
                if (arrayList.size() <= 1 && ((qg7) arrayList.get(0)).a != pdc.h(photoViewer.U).e() && charSequence == null) {
                    qg7 qg7Var = (qg7) arrayList.get(0);
                    long j3 = qg7Var.a;
                    Bundle l = ks2.l("scrollToTopOnResume", true);
                    if (fg3.B(j3)) {
                        l.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (fg3.D(j3)) {
                        l.putLong("user_id", j3);
                    } else {
                        l.putLong("chat_id", -j3);
                    }
                    cv1 cv1Var2 = new cv1(l);
                    if (qg7Var.b != 0) {
                        pp4.a(cv1Var2, qg7Var);
                    }
                    if (((LaunchActivity) photoViewer.E).u0(cv1Var2, true, false)) {
                        cv1Var2.bc(arrayList2);
                    } else {
                        dk3Var.finishFragment();
                    }
                } else {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        long j4 = ((qg7) arrayList.get(i3)).a;
                        if (charSequence != null) {
                            j = j4;
                            eaa.B(photoViewer.U).q0(caa.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j4;
                        }
                        eaa.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    dk3Var.finishFragment();
                    if (cv1Var != null) {
                        cv1Var.h6();
                        UndoView undoView = cv1Var.N3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((qg7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                            }
                        }
                    }
                }
                return true;
            case 3:
                it8 it8Var = (it8) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                dk3 dk3Var2 = (dk3) obj;
                long j5 = ((qg7) arrayList.get(0)).a;
                ProfileActivity profileActivity = it8Var.b;
                TLRPC.Chat M0 = ce7.s1(ProfileActivity.r0(profileActivity)).M0(Long.valueOf(-j5));
                if (M0 != null && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
                    profileActivity.getMessagesController().I(M0, user, new ps0(it8Var, j5, dk3Var2, (byte) 7));
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M02 = sc6.M0(2131754456, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M02;
                    if (M0 == null) {
                        str = "";
                    } else {
                        str = M0.title;
                    }
                    hdVar.U = gl.T2(sc6.a0("AddMembersAlertNamesText", null, 2131754392, cec.r(user), str));
                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                    alertDialog$Builder.j(sc6.M0(2131754456, null), new ln1(it8Var, j5, dk3Var, user, (byte) 8));
                    profileActivity.showDialog(hdVar);
                }
                return true;
            default:
                kxa kxaVar = (kxa) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                dk3 dk3Var3 = (dk3) obj;
                if (arrayList.isEmpty()) {
                    return false;
                }
                long j6 = ((qg7) arrayList.get(0)).a;
                Long l2 = (Long) jf2.e(kxaVar.a).r.get(tL_starGiftUnique.slug);
                if (l2 != null) {
                    j2 = l2.longValue();
                } else {
                    j2 = 0;
                }
                if (j2 != 0 && j2 != j6) {
                    ij.k0(kxaVar.getContext(), kxaVar.J0, kxaVar.a, tL_starGiftUnique, j2, new h39(kxaVar, j6, tL_starGiftUnique, dk3Var3, (byte) 4));
                    return true;
                }
                jf2.e(kxaVar.a).q(j6, new srb(null, tL_starGiftUnique.slug), null, true);
                dk3Var3.presentFragment(cv1.ga(j6), true);
                return true;
        }
    }

    @Override
    public final boolean s(dk3 dk3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        int i;
        ptb ptbVar = (ptb) this.b;
        we2 we2Var = (we2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        lo5 p = imageReceiver.p();
        if (z && p != null && (bitmap = p.c) != null) {
            Drawable drawable = we2Var.b;
            if (drawable instanceof pi7) {
                pi7 pi7Var = (pi7) drawable;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
                if (wallPaperSettings != null && wallPaperSettings.intensity < 0) {
                    i = -100;
                } else {
                    i = 100;
                }
                pi7Var.r(i, ptb.f(bitmap));
                pi7Var.s(ptbVar.M);
                ptbVar.invalidate();
            }
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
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
                fl9 fl9Var = (fl9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (fl9Var.a) {
                        case 0:
                            uk9 uk9Var = fl9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            uk9Var.a(trim, tL_inlineButtonTypeUrl);
                            return;
                        default:
                            uk9 uk9Var2 = fl9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            uk9Var2.a(trim, tL_inlineButtonTypeCopy);
                            return;
                    }
                }
                return;
            case 12:
                hda hdaVar = (hda) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((e) hdaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new zm7(hdaVar, tL_authorization, (byte) 23));
                ((rba) obj3).d.dismiss();
                return;
            case 13:
                sla slaVar = (sla) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((f8b) obj2).F(arrayList);
                e31.b0(slaVar.y1).Q(2131624052, 36, sc6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                slaVar.E(false);
                return;
            case 16:
                ((ocb) obj3).H0((mcb) obj2, (Runnable) obj, true);
                return;
            case 17:
                f0 f0Var = (f0) obj3;
                if (pqb.j0(((g0) obj2).d, (nqb) obj, true)) {
                    pqb.r1(false, false);
                    oqb oqbVar = pqb.I;
                    if (f0Var.e.f == 1) {
                        z = true;
                    }
                    pqb.I1(oqbVar, z, -1, null);
                    return;
                }
                return;
            case 22:
                cwc cwcVar = (cwc) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                if (cwcVar.getParentLayout() != null && cwcVar.getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (e) cwcVar.getParentLayout().getFragmentStack().get(cwcVar.getParentLayout().getFragmentStack().size() - 2);
                } else {
                    eVar = null;
                }
                g38.a(cVar.a, new rb((byte) 7), null, null, null, new qo0(cVar, new tw9(cwcVar, eVar, (byte) 22), (byte) 4), false, true, new l34((lm4) null, (d35) null));
                return;
            case 23:
                c cVar2 = (c) obj2;
                m01 g = hdVar.g(i, true, true);
                g.d();
                zvc zvcVar = new zvc((cwc) obj3, g, (byte) 0);
                c.P("disable backup: getting phrase...");
                cVar2.E(false, true, false, new p(cVar2, zvcVar, (w35) obj, (byte) 18));
                return;
            default:
                zwc zwcVar = (zwc) obj3;
                k42 k42Var = (k42) obj2;
                bh2 bh2Var = (bh2) obj;
                zwcVar.getClass();
                if (k42Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -zwcVar.p0;
                    zwcVar.p0 = i3;
                    gl.B3(i3, k42Var, null);
                    return;
                }
                String trim3 = k42Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim3)) {
                    str = trim3;
                }
                zwcVar.h0 = str;
                zwcVar.i0 = !bh2Var.b();
                boolean isEmpty = TextUtils.isEmpty(zwcVar.h0);
                TextView textView = zwcVar.Q;
                if (isEmpty) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(zwcVar.h0);
                    zwcVar.Q.setVisibility(0);
                }
                zwcVar.D0();
                hdVar.dismiss();
                zwcVar.q0();
                return;
        }
    }

    public n68(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void z(int i, Drawable drawable) {
    }

    @Override
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
