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
public final class jk8 implements NativeLifecycleLock.NativeCallable, os7, yp3, uq9, d82, we, b9a, arc, ivb, xz5, a9d, hs7, c31, OnSuccessListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public jk8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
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
        em8 em8Var = (em8) this.b;
        jm8 jm8Var = em8Var.x;
        jm8Var.getStoriesController().q(jm8Var.f1, str, new z08(em8Var, (TL_stories.StoryItem) this.c, (ab3) this.d, (byte) 4));
    }

    @Override
    public final java.lang.Object apply(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jk8.apply(java.lang.Object):java.lang.Object");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        kx9 kx9Var = (kx9) this.b;
        mn0 mn0Var = (mn0) this.c;
        y42 y42Var = (y42) this.d;
        if (messageMedia != null && messageMedia.geo != null) {
            ox9 ox9Var = kx9Var.T.U3;
            if (ox9Var != null) {
                ox9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) mn0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            ox9 ox9Var2 = kx9Var.T.U3;
            if (ox9Var2 != null) {
                ox9Var2.h();
            }
            y42Var.V(true);
            kx9Var.T.post(new qw9(kx9Var, mn0Var, (byte) 0));
        }
    }

    @Override
    public final void c(b9d b9dVar) {
        String M0;
        h6d h6dVar = (h6d) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        c9d c9dVar = (c9d) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            cn.r(h6dVar.V0);
            h6dVar.U0 = false;
            if (h6dVar.z0.isTouchExplorationEnabled()) {
                if (voIPService.isFrontFaceCamera()) {
                    M0 = uo6.M0(2131754726, null);
                } else {
                    M0 = uo6.M0(2131754725, null);
                }
                b9dVar.announceForAccessibility(M0);
            }
            c9dVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override
    public final void mo17call() {
        f61 f61Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    f61Var = null;
                } else {
                    try {
                        f61Var = new f61(obj2);
                    } catch (s61 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(f61Var);
                return;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new f61(new FailureResponse((Exception) obj2)));
                    return;
                } catch (s61 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                    return;
                }
        }
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((mja) this.b).U0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, float f) {
        d1b d1bVar = (d1b) this.b;
        bn9 bn9Var = (bn9) this.c;
        int[] iArr = (int[]) this.d;
        d1bVar.d(canvas, rectF, f);
        d1bVar.g(canvas, rectF, f);
        if (d1bVar.h) {
            d1bVar.c(canvas, rectF, f);
        } else {
            d1bVar.f(canvas, rectF, f);
        }
        if (bn9Var != null && bn9Var.e0 && bn9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            bn9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((dh2) this.c, (NativeInstance) this.d);
    }

    @Override
    public final void onSuccess(Object obj) {
        z6c z6cVar;
        float f;
        pq2 pq2Var = (pq2) this.b;
        Integer num = (Integer) obj;
        rk4.b("wear-auth: /answer delivered to " + ((String) pq2Var.e));
        ((d81) this.c).setLoading(false);
        int i = ((int[]) this.d)[0];
        ArrayList arrayList = (ArrayList) pq2Var.d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Context context = LaunchActivity.N1;
            if (context == null) {
                context = a.b;
            }
            if (context != null) {
                org.telegram.ui.ActionBar.e T = LaunchActivity.T();
                if (T != null) {
                    z6cVar = T.getResourceProvider();
                } else {
                    z6cVar = null;
                }
                h01 h01Var = cjd.c;
                if (h01Var != null) {
                    h01Var.dismiss();
                    cjd.c = null;
                }
                h01 h = hd9.h(1, z6cVar, context, false);
                FrameLayout frameLayout = new FrameLayout(context);
                h.Q = frameLayout;
                LinearLayout j = hd9.j(context, 1);
                frameLayout.addView(j, eff.e(-1, -1, 119));
                TextView b = eof.b(context, 20.0f, d7c.d5, true, z6cVar);
                hd9.p(b, 17, null, 2131742293);
                j.addView(b, eff.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    o24 f2 = s24.f((String) arrayList.get(i2));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageDrawable(f2);
                    v28.i(imageView);
                    int M = cn.M(80.0f);
                    int i3 = d7c.xi;
                    ShapeDrawable I = d7c.I(M, d7c.q1(0.15f, d7c.u0(i3, z6cVar)));
                    b8c K = f8c.K(0.15f, i3);
                    imageView.setBackground(I);
                    f8c.j(imageView, I, K, null, z6cVar);
                    if (i2 == 0) {
                        f = 0.0f;
                    } else {
                        f = 5.0f;
                    }
                    linearLayout.addView(imageView, eff.k(f, 0.0f, 0.0f, 0.0f, 80, 80));
                }
                j.addView(linearLayout, eff.t(-2, -2, 49, 32, 12, 32, 12));
                d81 g = bxb.g(24, z6cVar, context, true);
                g.setText(uo6.M0(2131742292, null));
                j.addView(g, eff.t(-1, 48, 7, 12, 12, 12, 8));
                int i4 = d7c.U6;
                h.p0(i4);
                h.H(i4);
                cjd.c = h;
                h.show();
                g.setOnClickListener(new wf(g, i, h, (byte) 23));
            }
        }
    }

    @Override
    public final void p(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        t6d.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        int i;
        jac jacVar = (jac) this.b;
        zi2 zi2Var = (zi2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        vz5 o = imageReceiver.o();
        if (z && o != null && (bitmap = o.c) != null) {
            Drawable drawable = zi2Var.b;
            if (drawable instanceof pu7) {
                pu7 pu7Var = (pu7) drawable;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
                if (wallPaperSettings != null && wallPaperSettings.intensity < 0) {
                    i = -100;
                } else {
                    i = 100;
                }
                pu7Var.v(i, jac.f(bitmap));
                pu7Var.w(jacVar.P);
                jacVar.invalidate();
            }
        }
    }

    @Override
    public final boolean t(eq3 eq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, gjc gjcVar) {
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
                wx1 wx1Var = (wx1) obj;
                PhotoViewer photoViewer = ((dr8) obj3).b;
                if (arrayList.size() <= 1 && ((ps7) arrayList.get(0)).a != yuc.h(photoViewer.X).e() && charSequence == null) {
                    ps7 ps7Var = (ps7) arrayList.get(0);
                    long j3 = ps7Var.a;
                    Bundle m = yw2.m("scrollToTopOnResume", true);
                    if (im3.B(j3)) {
                        m.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (im3.D(j3)) {
                        m.putLong("user_id", j3);
                    } else {
                        m.putLong("chat_id", -j3);
                    }
                    wx1 wx1Var2 = new wx1(m);
                    if (ps7Var.b != 0) {
                        nx4.a(wx1Var2, ps7Var);
                    }
                    if (((LaunchActivity) photoViewer.H).v0(wx1Var2, true, false)) {
                        wx1Var2.oc(arrayList2);
                    } else {
                        eq3Var.finishFragment();
                    }
                } else {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        long j4 = ((ps7) arrayList.get(i3)).a;
                        if (charSequence != null) {
                            j = j4;
                            epa.B(photoViewer.X).q0(cpa.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j4;
                        }
                        epa.B(photoViewer.X).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    eq3Var.finishFragment();
                    if (wx1Var != null) {
                        wx1Var.o6();
                        UndoView undoView = wx1Var.R3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((ps7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                            }
                        }
                    }
                }
                return true;
            case 3:
                n79 n79Var = (n79) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                eq3 eq3Var2 = (eq3) obj;
                long j5 = ((ps7) arrayList.get(0)).a;
                ProfileActivity profileActivity = n79Var.b;
                TLRPC.Chat O0 = cq7.w1(ProfileActivity.F0(profileActivity)).O0(Long.valueOf(-j5));
                if (O0 != null && (O0.creator || ((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
                    profileActivity.getMessagesController().I(O0, user, new lv0(n79Var, j5, eq3Var2, (byte) 7));
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                    String M0 = uo6.M0(2131754456, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    if (O0 == null) {
                        str = "";
                    } else {
                        str = O0.title;
                    }
                    efVar.X = cn.W2(uo6.a0("AddMembersAlertNamesText", null, 2131754392, lvc.r(user), str));
                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                    alertDialog$Builder.j(uo6.M0(2131754456, null), new tq1(n79Var, j5, eq3Var, user, (byte) 8));
                    profileActivity.showDialog(efVar);
                }
                return true;
            default:
                ndb ndbVar = (ndb) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                eq3 eq3Var3 = (eq3) obj;
                if (arrayList.isEmpty()) {
                    return false;
                }
                long j6 = ((ps7) arrayList.get(0)).a;
                Long l = (Long) mj2.e(ndbVar.a).r.get(tL_starGiftUnique.slug);
                if (l != null) {
                    j2 = l.longValue();
                } else {
                    j2 = 0;
                }
                if (j2 != 0 && j2 != j6) {
                    el.k0(ndbVar.getContext(), ndbVar.K0, ndbVar.a, tL_starGiftUnique, j2, new th9(ndbVar, j6, tL_starGiftUnique, eq3Var3, (byte) 4));
                    return true;
                }
                mj2.e(ndbVar.a).q(j6, new k8c(null, tL_starGiftUnique.slug), null, true);
                eq3Var3.presentFragment(wx1.oa(j6), true);
                return true;
        }
    }

    @Override
    public final boolean v(eq3 eq3Var) {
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
                iz9 iz9Var = (iz9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (iz9Var.a) {
                        case 0:
                            xy9 xy9Var = iz9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            xy9Var.a(trim, tL_inlineButtonTypeUrl);
                            return;
                        default:
                            xy9 xy9Var2 = iz9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            xy9Var2.a(trim, tL_inlineButtonTypeCopy);
                            return;
                    }
                }
                return;
            case 12:
                qsa qsaVar = (qsa) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TLMethod_account_resetAuthorization tLMethod_account_resetAuthorization = new TLMethod_account_resetAuthorization();
                tLMethod_account_resetAuthorization.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) qsaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_resetAuthorization, new ao7(qsaVar, tL_authorization, (byte) 24));
                ((ara) obj3).d.dismiss();
                return;
            case 13:
                a1b a1bVar = (a1b) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((hob) obj2).F(arrayList);
                b61.b0(a1bVar.k1).Q(2131624068, 36, uo6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                a1bVar.E(false);
                return;
            case 16:
                ((ysb) obj3).C0((wsb) obj2, (Runnable) obj, true);
                return;
            case 17:
                f0 f0Var = (f0) obj3;
                if (d7c.i0(((g0) obj2).d, (b7c) obj, true)) {
                    d7c.s1(false, false);
                    c7c c7cVar = d7c.I;
                    if (f0Var.e.f == 1) {
                        z = true;
                    }
                    d7c.K1(c7cVar, z, -1, null);
                    return;
                }
                return;
            case 22:
                pfd pfdVar = (pfd) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                if (pfdVar.getParentLayout() != null && pfdVar.getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (org.telegram.ui.ActionBar.e) pfdVar.getParentLayout().getFragmentStack().get(pfdVar.getParentLayout().getFragmentStack().size() - 2);
                } else {
                    eVar = null;
                }
                eh8.a(cVar.a, new vb((byte) 7), null, null, null, new or0(cVar, new gfd(pfdVar, eVar, (byte) 1), (byte) 4), false, true, new ba4((w85) null, (xd5) null));
                return;
            case 23:
                c cVar2 = (c) obj2;
                j31 h = efVar.h(i, true, true);
                h.d();
                mfd mfdVar = new mfd((pfd) obj3, h, (byte) 0);
                c.V("disable backup: getting phrase...");
                cVar2.H(false, true, false, new o(cVar2, mfdVar, (re5) obj, (byte) 18));
                return;
            default:
                kgd kgdVar = (kgd) obj3;
                p72 p72Var = (p72) obj2;
                hl2 hl2Var = (hl2) obj;
                kgdVar.getClass();
                if (p72Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -kgdVar.s0;
                    kgdVar.s0 = i3;
                    cn.E3(i3, p72Var, null);
                    return;
                }
                String trim3 = p72Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim3)) {
                    str = trim3;
                }
                kgdVar.k0 = str;
                kgdVar.l0 = !hl2Var.b();
                boolean isEmpty = TextUtils.isEmpty(kgdVar.k0);
                TextView textView = kgdVar.T;
                if (isEmpty) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(kgdVar.k0);
                    kgdVar.T.setVisibility(0);
                }
                kgdVar.M0();
                efVar.dismiss();
                kgdVar.A0();
                return;
        }
    }

    public jk8(Object obj, Object obj2, Object obj3, byte b) {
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
