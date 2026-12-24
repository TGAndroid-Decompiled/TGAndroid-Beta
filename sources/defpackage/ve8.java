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
public final class ve8 implements NativeLifecycleLock.NativeCallable, cn7, im3, bl9, a62, vd, u2a, bkc, lob, ku5, y0d, vm7, l11, OnSuccessListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ve8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override
    public final boolean H() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(String str) {
        qg8 qg8Var = (qg8) this.b;
        vg8 vg8Var = qg8Var.x;
        vg8Var.getStoriesController().q(vg8Var.c1, str, new dv7(qg8Var, (TL_stories.StoryItem) this.c, (n83) this.d, (byte) 4));
    }

    @Override
    public final java.lang.Object apply(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ve8.apply(java.lang.Object):java.lang.Object");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        sr9 sr9Var = (sr9) this.b;
        vl0 vl0Var = (vl0) this.c;
        u22 u22Var = (u22) this.d;
        if (messageMedia != null && messageMedia.geo != null) {
            wr9 wr9Var = sr9Var.Q.R3;
            if (wr9Var != null) {
                wr9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) vl0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            wr9 wr9Var2 = sr9Var.Q.R3;
            if (wr9Var2 != null) {
                wr9Var2.h();
            }
            u22Var.V(true);
            sr9Var.Q.post(new xq9(sr9Var, vl0Var, (byte) 0));
        }
    }

    @Override
    public final void c(z0d z0dVar) {
        String M0;
        hyc hycVar = (hyc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        a1d a1dVar = (a1d) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            bm.r(hycVar.S0);
            hycVar.R0 = false;
            if (hycVar.w0.isTouchExplorationEnabled()) {
                if (voIPService.isFrontFaceCamera()) {
                    M0 = wi6.M0(2131754726, null);
                } else {
                    M0 = wi6.M0(2131754725, null);
                }
                z0dVar.announceForAccessibility(M0);
            }
            a1dVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override
    public final void mo23call() {
        n41 n41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    n41Var = null;
                } else {
                    try {
                        n41Var = new n41(obj2);
                    } catch (a51 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(n41Var);
                return;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new n41(new FailureResponse((Exception) obj2)));
                    return;
                } catch (a51 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                    return;
                }
        }
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((yca) this.b).U0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void m(Canvas canvas, RectF rectF, float f) {
        nua nuaVar = (nua) this.b;
        ih9 ih9Var = (ih9) this.c;
        int[] iArr = (int[]) this.d;
        nuaVar.d(canvas, rectF, f);
        nuaVar.g(canvas, rectF, f);
        if (nuaVar.h) {
            nuaVar.c(canvas, rectF, f);
        } else {
            nuaVar.f(canvas, rectF, f);
        }
        if (ih9Var != null && ih9Var.b0 && ih9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            ih9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((ze2) this.c, (NativeInstance) this.d);
    }

    @Override
    public final void onSuccess(Object obj) {
        k0c k0cVar;
        float f;
        ko2 ko2Var = (ko2) this.b;
        Integer num = (Integer) obj;
        zf4.b("wear-auth: /answer delivered to " + ((String) ko2Var.e));
        ((l61) this.c).setLoading(false);
        int i = ((int[]) this.d)[0];
        ArrayList arrayList = (ArrayList) ko2Var.d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Context context = LaunchActivity.L1;
            if (context == null) {
                context = a.b;
            }
            if (context != null) {
                org.telegram.ui.ActionBar.e T = LaunchActivity.T();
                if (T != null) {
                    k0cVar = T.getResourceProvider();
                } else {
                    k0cVar = null;
                }
                ry0 ry0Var = xad.c;
                if (ry0Var != null) {
                    ry0Var.dismiss();
                    xad.c = null;
                }
                ry0 g = nu9.g(1, k0cVar, context, false);
                FrameLayout frameLayout = new FrameLayout(context);
                g.N = frameLayout;
                LinearLayout i2 = nu9.i(context, 1);
                frameLayout.addView(i2, n6f.e(-1, -1, 119));
                TextView b = sef.b(context, 20.0f, p0c.d5, true, k0cVar);
                nu9.q(b, 17, null, 2131742321);
                i2.addView(b, n6f.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    oy3 f2 = sy3.f((String) arrayList.get(i3));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageDrawable(f2);
                    xw7.i(imageView);
                    int M = bm.M(80.0f);
                    int i4 = p0c.xi;
                    ShapeDrawable I = p0c.I(M, p0c.p1(0.15f, p0c.u0(i4, k0cVar)));
                    n1c K = r1c.K(0.15f, i4);
                    imageView.setBackground(I);
                    r1c.j(imageView, I, K, null, k0cVar);
                    if (i3 == 0) {
                        f = 0.0f;
                    } else {
                        f = 5.0f;
                    }
                    linearLayout.addView(imageView, n6f.k(f, 0.0f, 0.0f, 0.0f, 80, 80));
                }
                i2.addView(linearLayout, n6f.t(-2, -2, 49, 32, 12, 32, 12));
                l61 i5 = m0c.i(24, k0cVar, context, true);
                i5.setText(wi6.M0(2131742320, null));
                i2.addView(i5, n6f.t(-1, 48, 7, 12, 12, 12, 8));
                int i6 = p0c.U6;
                g.q0(i6);
                g.H(i6);
                xad.c = g;
                g.show();
                i5.setOnClickListener(new ue(i5, i, g, (byte) 23));
            }
        }
    }

    @Override
    public final void p(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        syc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, scc sccVar) {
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
                zv1 zv1Var = (zv1) obj;
                PhotoViewer photoViewer = ((pl8) obj3).b;
                if (arrayList.size() <= 1 && ((dn7) arrayList.get(0)).a != znc.h(photoViewer.U).e() && charSequence == null) {
                    dn7 dn7Var = (dn7) arrayList.get(0);
                    long j3 = dn7Var.a;
                    Bundle j4 = xu2.j("scrollToTopOnResume", true);
                    if (qi3.B(j3)) {
                        j4.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (qi3.D(j3)) {
                        j4.putLong("user_id", j3);
                    } else {
                        j4.putLong("chat_id", -j3);
                    }
                    zv1 zv1Var2 = new zv1(j4);
                    if (dn7Var.b != 0) {
                        ps4.a(zv1Var2, dn7Var);
                    }
                    if (((LaunchActivity) photoViewer.E).v0(zv1Var2, true, false)) {
                        zv1Var2.ec(arrayList2);
                    } else {
                        om3Var.finishFragment();
                    }
                } else {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        long j5 = ((dn7) arrayList.get(i3)).a;
                        if (charSequence != null) {
                            j = j5;
                            pia.B(photoViewer.U).q0(nia.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j5;
                        }
                        pia.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    om3Var.finishFragment();
                    if (zv1Var != null) {
                        zv1Var.h6();
                        UndoView undoView = zv1Var.O3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((dn7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                            }
                        }
                    }
                }
                return true;
            case 3:
                t19 t19Var = (t19) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                om3 om3Var2 = (om3) obj;
                long j6 = ((dn7) arrayList.get(0)).a;
                ProfileActivity profileActivity = t19Var.b;
                TLRPC.Chat M0 = pk7.u1(ProfileActivity.y0(profileActivity)).M0(Long.valueOf(-j6));
                if (M0 != null && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
                    profileActivity.getMessagesController().I(M0, user, new ut0(t19Var, j6, om3Var2, (byte) 7));
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M02 = wi6.M0(2131754456, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M02;
                    if (M0 == null) {
                        str = "";
                    } else {
                        str = M0.title;
                    }
                    deVar.U = bm.W2(wi6.a0("AddMembersAlertNamesText", null, 2131754392, moc.r(user), str));
                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                    alertDialog$Builder.j(wi6.M0(2131754456, null), new cp1(t19Var, j6, om3Var, user, (byte) 8));
                    profileActivity.showDialog(deVar);
                }
                return true;
            default:
                o6b o6bVar = (o6b) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                om3 om3Var3 = (om3) obj;
                if (arrayList.isEmpty()) {
                    return false;
                }
                long j7 = ((dn7) arrayList.get(0)).a;
                Long l = (Long) hh2.e(o6bVar.a).r.get(tL_starGiftUnique.slug);
                if (l != null) {
                    j2 = l.longValue();
                } else {
                    j2 = 0;
                }
                if (j2 != 0 && j2 != j7) {
                    dk.k0(o6bVar.getContext(), o6bVar.H0, o6bVar.a, tL_starGiftUnique, j2, new zb9(o6bVar, j7, tL_starGiftUnique, om3Var3, (byte) 4));
                    return true;
                }
                hh2.e(o6bVar.a).q(j7, new w1c(null, tL_starGiftUnique.slug), null, true);
                om3Var3.presentFragment(zv1.fa(j7), true);
                return true;
        }
    }

    @Override
    public final boolean t(om3 om3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void u(de deVar, int i) {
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
                pt9 pt9Var = (pt9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (pt9Var.a) {
                        case 0:
                            et9 et9Var = pt9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            et9Var.a(trim, tL_inlineButtonTypeUrl);
                            return;
                        default:
                            et9 et9Var2 = pt9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            et9Var2.a(trim, tL_inlineButtonTypeCopy);
                            return;
                    }
                }
                return;
            case 12:
                ama amaVar = (ama) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TLMethod_account_resetAuthorization tLMethod_account_resetAuthorization = new TLMethod_account_resetAuthorization();
                tLMethod_account_resetAuthorization.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) amaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_resetAuthorization, new ze7(amaVar, tL_authorization, (byte) 25));
                ((ika) obj3).d.dismiss();
                return;
            case 13:
                kua kuaVar = (kua) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((lhb) obj2).F(arrayList);
                j41.b0(kuaVar.h1).Q(2131624054, 36, wi6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                kuaVar.E(false);
                return;
            case 16:
                ((bmb) obj3).C0((zlb) obj2, (Runnable) obj, true);
                return;
            case 17:
                f0 f0Var = (f0) obj3;
                if (p0c.i0(((g0) obj2).d, (n0c) obj, true)) {
                    p0c.r1(false, false);
                    o0c o0cVar = p0c.I;
                    if (f0Var.e.f == 1) {
                        z = true;
                    }
                    p0c.J1(o0cVar, z, -1, null);
                    return;
                }
                return;
            case 22:
                h7d h7dVar = (h7d) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                if (h7dVar.getParentLayout() != null && h7dVar.getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (org.telegram.ui.ActionBar.e) h7dVar.getParentLayout().getFragmentStack().get(h7dVar.getParentLayout().getFragmentStack().size() - 2);
                } else {
                    eVar = null;
                }
                qb8.a(cVar.a, new vb((byte) 7), null, null, null, new xp0(cVar, new a7d(h7dVar, eVar, (byte) 1), (byte) 4), false, true, new b64((mn4) null, (m85) null));
                return;
            case 23:
                c cVar2 = (c) obj2;
                r11 h = deVar.h(i, true, true);
                h.d();
                e7d e7dVar = new e7d((h7d) obj3, h, (byte) 0);
                c.V("disable backup: getting phrase...");
                cVar2.H(false, true, false, new p(cVar2, e7dVar, (g95) obj, (byte) 18));
                return;
            default:
                e8d e8dVar = (e8d) obj3;
                m52 m52Var = (m52) obj2;
                dj2 dj2Var = (dj2) obj;
                e8dVar.getClass();
                if (m52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -e8dVar.p0;
                    e8dVar.p0 = i3;
                    bm.E3(i3, m52Var, null);
                    return;
                }
                String trim3 = m52Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim3)) {
                    str = trim3;
                }
                e8dVar.h0 = str;
                e8dVar.i0 = !dj2Var.b();
                boolean isEmpty = TextUtils.isEmpty(e8dVar.h0);
                TextView textView = e8dVar.Q;
                if (isEmpty) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(e8dVar.h0);
                    e8dVar.Q.setVisibility(0);
                }
                e8dVar.F0();
                deVar.dismiss();
                e8dVar.t0();
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        int i;
        v3c v3cVar = (v3c) this.b;
        ug2 ug2Var = (ug2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        iu5 o = imageReceiver.o();
        if (z && o != null && (bitmap = o.c) != null) {
            Drawable drawable = ug2Var.b;
            if (drawable instanceof cp7) {
                cp7 cp7Var = (cp7) drawable;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
                if (wallPaperSettings != null && wallPaperSettings.intensity < 0) {
                    i = -100;
                } else {
                    i = 100;
                }
                cp7Var.v(i, v3c.f(bitmap));
                cp7Var.w(v3cVar.M);
                v3cVar.invalidate();
            }
        }
    }

    public ve8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void o(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }

    @Override
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
