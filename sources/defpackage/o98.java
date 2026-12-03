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
public final class o98 implements NativeLifecycleLock.NativeCallable, nj7, ml3, of9, b62, nd, lx9, bdc, cib, jr5, ftc, gj7, e11, OnSuccessListener {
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
        wwb wwbVar = (wwb) this.b;
        eg2 eg2Var = (eg2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        hr5 p = imageReceiver.p();
        if (z && p != null && (bitmap = p.c) != null) {
            Drawable drawable = eg2Var.b;
            if (drawable instanceof nl7) {
                nl7 nl7Var = (nl7) drawable;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
                if (wallPaperSettings != null && wallPaperSettings.intensity < 0) {
                    i = -100;
                } else {
                    i = 100;
                }
                nl7Var.u(i, wwb.f(bitmap));
                nl7Var.v(wwbVar.M);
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
        ib8 ib8Var = (ib8) this.b;
        ob8 ob8Var = ib8Var.x;
        ob8Var.getStoriesController().q(ob8Var.v1, str, new cr7(ib8Var, (TL_stories.StoryItem) this.c, (x73) this.d, (byte) 4));
    }

    @Override
    public final java.lang.Object apply(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o98.apply(java.lang.Object):java.lang.Object");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        hm9 hm9Var = (hm9) this.b;
        kl0 kl0Var = (kl0) this.c;
        x22 x22Var = (x22) this.d;
        if (messageMedia != null && messageMedia.geo != null) {
            lm9 lm9Var = hm9Var.Q.R3;
            if (lm9Var != null) {
                lm9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) kl0Var.b;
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
            x22Var.W(true);
            hm9Var.Q.post(new ol9(hm9Var, kl0Var, (byte) 0));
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
            pl.r(qqcVar.S0);
            qqcVar.R0 = false;
            if (qqcVar.w0.isTouchExplorationEnabled()) {
                if (voIPService.isFrontFaceCamera()) {
                    M0 = qf6.M0(2131754726, null);
                } else {
                    M0 = qf6.M0(2131754725, null);
                }
                gtcVar.announceForAccessibility(M0);
            }
            htcVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override
    public final void mo19call() {
        g41 g41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    g41Var = null;
                } else {
                    try {
                        g41Var = new g41(obj2);
                    } catch (t41 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(g41Var);
                return;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new g41(new FailureResponse((Exception) obj2)));
                    return;
                } catch (t41 e2) {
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
    public final void n(qd qdVar, int i) {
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
                c41.b0(uoaVar.y1).Q(2131624052, 36, qf6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                uoaVar.F(false);
                return;
            case 16:
                ((sfb) obj3).B0((qfb) obj2, (Runnable) obj, true);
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
                i68.a(cVar.a, new sb((byte) 7), null, null, null, new op0(cVar, new pw9(nzcVar, eVar, (byte) 23), (byte) 4), false, true, new g54((vl4) null, (r55) null));
                return;
            case 23:
                c cVar2 = (c) obj2;
                k11 g = qdVar.g(i, true, true);
                g.d();
                kzc kzcVar = new kzc((nzc) obj3, g, (byte) 0);
                c.S("disable backup: getting phrase...");
                cVar2.F(false, true, false, new p(cVar2, kzcVar, (k65) obj, (byte) 18));
                return;
            default:
                k0d k0dVar = (k0d) obj3;
                o52 o52Var = (o52) obj2;
                ji2 ji2Var = (ji2) obj;
                k0dVar.getClass();
                if (o52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -k0dVar.p0;
                    k0dVar.p0 = i3;
                    pl.C3(i3, o52Var, null);
                    return;
                }
                String trim3 = o52Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim3)) {
                    str = trim3;
                }
                k0dVar.h0 = str;
                k0dVar.i0 = !ji2Var.b();
                boolean isEmpty = TextUtils.isEmpty(k0dVar.h0);
                TextView textView = k0dVar.Q;
                if (isEmpty) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(k0dVar.h0);
                    k0dVar.Q.setVisibility(0);
                }
                k0dVar.E0();
                qdVar.dismiss();
                k0dVar.s0();
                return;
        }
    }

    @Override
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((me2) this.c, (NativeInstance) this.d);
    }

    @Override
    public final void onSuccess(Object obj) {
        stb stbVar;
        float f;
        sn2 sn2Var = (sn2) this.b;
        Integer num = (Integer) obj;
        ve4.b("wear-auth: /answer delivered to " + ((String) sn2Var.e));
        ((b61) this.c).setLoading(false);
        int i = ((int[]) this.d)[0];
        ArrayList arrayList = (ArrayList) sn2Var.d;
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
                ly0 ly0Var = b3d.c;
                if (ly0Var != null) {
                    ly0Var.dismiss();
                    b3d.c = null;
                }
                ly0 g = ep9.g(1, stbVar, context, false);
                FrameLayout frameLayout = new FrameLayout(context);
                g.N = frameLayout;
                LinearLayout i2 = ep9.i(context, 1);
                frameLayout.addView(i2, sye.e(-1, -1, 119));
                TextView b = t6f.b(context, 20.0f, wtb.j5, true, stbVar);
                ep9.p(b, 17, null, 2131742489);
                i2.addView(b, sye.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    px3 f2 = tx3.f((String) arrayList.get(i3));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageDrawable(f2);
                    es7.i(imageView);
                    int M = pl.M(80.0f);
                    int i4 = wtb.Fi;
                    ShapeDrawable K = wtb.K(M, wtb.p1(0.15f, wtb.v0(i4, stbVar)));
                    qub K2 = uub.K(0.15f, i4);
                    imageView.setBackground(K);
                    uub.j(imageView, K, K2, null, stbVar);
                    if (i3 == 0) {
                        f = 0.0f;
                    } else {
                        f = 5.0f;
                    }
                    linearLayout.addView(imageView, sye.k(f, 0.0f, 0.0f, 0.0f, 80, 80));
                }
                i2.addView(linearLayout, sye.t(-2, -2, 49, 32, 12, 32, 12));
                b61 i5 = zzb.i(24, stbVar, context, true);
                i5.setText(qf6.M0(2131742488, null));
                i2.addView(i5, sye.t(-1, 48, 7, 12, 12, 12, 8));
                int i6 = wtb.a7;
                g.p0(i6);
                g.I(i6);
                b3d.c = g;
                g.show();
                i5.setOnClickListener(new ie(i5, i, g, (byte) 23));
            }
        }
    }

    @Override
    public final boolean r(sl3 sl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r5c r5cVar) {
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
                cw1 cw1Var = (cw1) obj;
                PhotoViewer photoViewer = ((ig8) obj3).b;
                if (arrayList.size() <= 1 && ((oj7) arrayList.get(0)).a != ygc.h(photoViewer.U).e() && charSequence == null) {
                    oj7 oj7Var = (oj7) arrayList.get(0);
                    long j3 = oj7Var.a;
                    Bundle k = zt2.k("scrollToTopOnResume", true);
                    if (vh3.B(j3)) {
                        k.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (vh3.D(j3)) {
                        k.putLong("user_id", j3);
                    } else {
                        k.putLong("chat_id", -j3);
                    }
                    cw1 cw1Var2 = new cw1(k);
                    if (oj7Var.b != 0) {
                        lr4.a(cw1Var2, oj7Var);
                    }
                    if (((LaunchActivity) photoViewer.E).u0(cw1Var2, true, false)) {
                        cw1Var2.bc(arrayList2);
                    } else {
                        sl3Var.finishFragment();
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
                    sl3Var.finishFragment();
                    if (cw1Var != null) {
                        cw1Var.i6();
                        UndoView undoView = cw1Var.N3;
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
                sl3 sl3Var2 = (sl3) obj;
                long j5 = ((oj7) arrayList.get(0)).a;
                ProfileActivity profileActivity = mw8Var.b;
                TLRPC.Chat M0 = ah7.s1(ProfileActivity.t0(profileActivity)).M0(Long.valueOf(-j5));
                if (M0 != null && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
                    profileActivity.getMessagesController().I(M0, user, new ot0(mw8Var, j5, sl3Var2, (byte) 7));
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M02 = qf6.M0(2131754456, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M02;
                    if (M0 == null) {
                        str = "";
                    } else {
                        str = M0.title;
                    }
                    qdVar.U = pl.U2(qf6.a0("AddMembersAlertNamesText", null, 2131754392, mhc.r(user), str));
                    alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                    alertDialog$Builder.j(qf6.M0(2131754456, null), new qo1(mw8Var, j5, sl3Var, user, (byte) 8));
                    profileActivity.showDialog(qdVar);
                }
                return true;
            default:
                q0b q0bVar = (q0b) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                sl3 sl3Var3 = (sl3) obj;
                if (arrayList.isEmpty()) {
                    return false;
                }
                long j6 = ((oj7) arrayList.get(0)).a;
                Long l = (Long) rg2.e(q0bVar.a).r.get(tL_starGiftUnique.slug);
                if (l != null) {
                    j2 = l.longValue();
                } else {
                    j2 = 0;
                }
                if (j2 != 0 && j2 != j6) {
                    rj.k0(q0bVar.getContext(), q0bVar.H0, q0bVar.a, tL_starGiftUnique, j2, new j69(q0bVar, j6, tL_starGiftUnique, sl3Var3, (byte) 4));
                    return true;
                }
                rg2.e(q0bVar.a).q(j6, new zub(null, tL_starGiftUnique.slug), null, true);
                sl3Var3.presentFragment(cw1.ga(j6), true);
                return true;
        }
    }

    @Override
    public final boolean t(sl3 sl3Var) {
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
